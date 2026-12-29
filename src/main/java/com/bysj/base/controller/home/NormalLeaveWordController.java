package com.bysj.base.controller.home;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.Result;
import com.bysj.base.constant.SessionConstant;
import com.bysj.base.entity.admin.LeaveWord;
import com.bysj.base.entity.admin.Reply;
import com.bysj.base.entity.admin.User;
import com.bysj.base.entity.home.Account;
import com.bysj.base.service.admin.LeaveWordService;
import com.bysj.base.service.admin.ReplyService;
import com.bysj.base.util.SessionUtil;
import com.bysj.base.util.ValidateEntityUtil;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 普通用户
 * 1.发送消息
 * 2.显示自己的消息
 * @author zhong
 * @date 2020-11-05
 */
@Controller
@RequestMapping("/home/leave_word")
public class NormalLeaveWordController {

    @Autowired
    LeaveWordService leaveWordService;

    @Autowired
    ReplyService replyService;

    /**
     * 用户的留言显示
     * @param model
     * @param leaveWord
     * @param pageBean
     * @return
     */
//    @RequestMapping(value = "/list",method = RequestMethod.GET)
//    public String myLeaveWord(Model model, LeaveWord leaveWord, PageBean<LeaveWord> pageBean)
//    {
//        User user = SessionUtil.getLoginedUser();
//        leaveWord.setUser(user);
//        model.addAttribute("title","我的消息");
//        model.addAttribute("pageBean",leaveWordService.findListNormal(leaveWord, pageBean));
//        model.addAttribute("content",leaveWord.getContent());
//
//        return "admin/leave_word/normal_list";
//    }

    /**
     * 用户的留言添加页面
     * @param model
     * @return
     */
//    @RequestMapping(value = "/add", method = RequestMethod.GET)
//    public String add(Model model)
//    {
//        //添加一条留言
//        return "admin/leave_word/add";
//    }

    /**
     * 留言的添加
     * @param leaveWord
     * @return
     */
    @RequestMapping(value = "/add2",method = RequestMethod.POST)
    @ResponseBody
    public Result<Object> add(LeaveWord leaveWord)
    {
        if(leaveWord == null)
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
        }

        if(leaveWord.getContent() != null && leaveWord.getContent().trim().length() == 0)
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
        }

        Account account = SessionUtil.getLoginAccount();
        if(account == null)
        {
            return Result.error(CodeMsg.USER_SESSION_EXPIRED);
        }

        CodeMsg codeMsg = ValidateEntityUtil.validate(leaveWord);
        if(codeMsg.getCode() != CodeMsg.SUCCESS.getCode())
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
        }

        leaveWord.setAccount(account);
        leaveWord.setStatus(LeaveWord.NO_REPLY);

        if(leaveWordService.save(leaveWord) == null)
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
        }

        return Result.success(leaveWord);
    }

    /**
     * 普通用户的删除
     */
    @RequestMapping(value = "/delete2",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> delete(Model model, @RequestParam("id")Long id)
    {
        Account account = (Account) SessionUtil.getLoginAccount();
        if(account == null)
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_DELETE_ERROR);
        }

        LeaveWord leaveWord = leaveWordService.find(id);
        leaveWord.setDel(LeaveWord.DELETE);

        if(account.getId() != leaveWord.getAccount().getId())
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_DELETE_ERROR);

        if(leaveWordService.save(leaveWord) == null)
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_DELETE_ERROR);
        }

        return Result.success(true);
    }

    @RequestMapping(value = "/about",method = RequestMethod.GET)
    public String about(Model model,LeaveWord leaveWord, PageBean<LeaveWord> pageBean)
    {
        pageBean.setPageSize(4);

        model.addAttribute("title","我的消息");

        pageBean = leaveWordService.findListNormal(leaveWord, pageBean);
        List<LeaveWord> leaveWords = pageBean.getContent();
        List<Item> items = new ArrayList<>();
        for (LeaveWord leaveWord1 : leaveWords)
        {
            List<Reply> replies = replyService.findByLeaveWordId(leaveWord1.getId());
            Item it = new Item();
            it.leaveWord = leaveWord1;
            it.replies = replies;
            items.add(it);
        }


        PageBean<Item> pageBean1 = new PageBean<Item>();
        pageBean1.setContent(items);
        pageBean1.setTotal(pageBean.getTotal());
        pageBean1.setTotalPage(pageBean.getTotalPage());
        pageBean1.setCurrentPage(pageBean.getCurrentPage());
        pageBean1.setPageSize(pageBean.getPageSize());
        pageBean1.setCurrentShowPage(pageBean.getCurrentShowPage());

        model.addAttribute("pageBean",pageBean1);
        model.addAttribute("content",leaveWord.getContent());
        model.addAttribute("loginUser",SessionUtil.getLoginAccount());

        return "home/leave_word/about";
    }


    @ResponseBody
    @RequestMapping(value = "/list",method=RequestMethod.GET)
    public Result<JSONObject> getList(LeaveWord leaveWord, PageBean<LeaveWord> pageBean)
    {
        pageBean.setPageSize(4);
        pageBean = leaveWordService.findListNormal(leaveWord, pageBean);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Account account = SessionUtil.getLoginAccount();
        
        JSONObject jresp = new JSONObject();
        List<Map> rows = new ArrayList<>();

        for (LeaveWord leaveWord1 : pageBean.getContent())
        {
            Map row = new HashMap<String, Object>();
            row.put( "id" ,leaveWord1.getId());
            String image = leaveWord1.getAccount().getHeadPic();
            image = image == null || image.equals("") ?
                    "/admin/images/default-head.jpg" :
                    "/photo/view?filename=" + image;
            row.put("img",image);
            row.put("name", leaveWord1.getAccount().getUsername());
            row.put("data", sdf.format(leaveWord1.getCreateTime()));
            row.put("content", leaveWord1.getContent());


            List<Reply> data = replyService.findByLeaveWordId(leaveWord1.getId());
            List<Map> replies = new ArrayList<>();
            for (Reply reply : data)
            {
                Map item = new HashMap<String, Object>();
                image = reply.getUser().getHeadPic();

                image = image == null || image.equals("") ?
                        "/admin/images/default-head.jpg" :
                        "/photo/view?filename=" + image;
                item.put("img",image);
                item.put("name", reply.getUser().getUsername());
                item.put("data", sdf.format(reply.getCreateTime()));
                item.put("content", reply.getContent());
                replies.add(item);
            }

            row.put("replys", replies);

            if(account != null && account.getId() == leaveWord1.getAccount().getId()) {
                System.out.println(account.getId() + "," + leaveWord1.getAccount().getId());
                row.put("isDel", true);
            }else
                row.put("isDel", false);

            rows.add(row);
        }

        jresp.put("content", JSON.toJSON(rows));

        JSONObject page = new JSONObject();
        page.put("total",pageBean.getTotal());
        page.put("totalPage",pageBean.getTotalPage());
        page.put("currentPage",pageBean.getCurrentPage());
        page.put("currentShowPage",pageBean.getCurrentShowPage());
        page.put("pageSize",pageBean.getPageSize());
        jresp.put("page", page);

        return Result.success(jresp);
    }

    public class Item
    {
        public LeaveWord leaveWord;
        public List<Reply> replies;

        public LeaveWord getLeaveWord() {
            return leaveWord;
        }

        public void setLeaveWord(LeaveWord leaveWord) {
            this.leaveWord = leaveWord;
        }

        public List<Reply> getReplies() {
            return replies;
        }

        public void setReplies(List<Reply> replies) {
            this.replies = replies;
        }
    }


}
