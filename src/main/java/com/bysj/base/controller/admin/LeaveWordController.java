package com.bysj.base.controller.admin;

import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.Result;
import com.bysj.base.entity.admin.LeaveWord;
import com.bysj.base.entity.admin.User;
import com.bysj.base.service.admin.LeaveWordService;
import com.bysj.base.service.admin.OperaterLogService;
import com.bysj.base.util.SessionUtil;
import com.bysj.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 管理员的留言页面
 * @author zhong
 * @date 2020-11-05
 */
@Controller
@RequestMapping("/admin/leave_word")
public class LeaveWordController {

    @Autowired
    LeaveWordService leaveWordService;

    @Autowired
    OperaterLogService operaterLogService;

    /**
     * 管理员的留言显示
     * @param model
     * @param leaveWord
     * @param pageBean
     * @return
     */
    @RequestMapping(value = "/list",method = RequestMethod.GET)
    public String list(Model model, LeaveWord leaveWord, PageBean<LeaveWord> pageBean)
    {
        model.addAttribute("title","留言管理");
        model.addAttribute("pageBean", leaveWordService.findList(leaveWord, pageBean));
        model.addAttribute("content",leaveWord.getContent());
        return "admin/leave_word/list";
    }


    /**
     * 管理员对留言的删除
     * @param id
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public Result<Boolean> delete(@RequestParam("id")Long id)
    {
        try
        {
            leaveWordService.delete(id);
        }catch (Exception e)
        {
            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_DELETE_ERROR);
        }

        operaterLogService.add("删除留言成功id" + id);
        return Result.success(true);
    }

    /**
     * 用户的留言添加页面
     * @param model
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String add(Model model)
    {
        //添加一条留言
        return "admin/leave_word/add";
    }


    /**
     * 留言的添加
     * @param leaveWord
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(LeaveWord leaveWord)
    {
//        if(leaveWord == null)
//        {
//            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
//        }
//
//        if(leaveWord.getContent() != null && leaveWord.getContent().trim().length() == 0)
//        {
//            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
//        }
//
//        User user = SessionUtil.getLoginedUser();
//        if(user == null)
//        {
//            return Result.error(CodeMsg.USER_SESSION_EXPIRED);
//        }
//
//        CodeMsg codeMsg = ValidateEntityUtil.validate(leaveWord);
//        if(codeMsg.getCode() != CodeMsg.SUCCESS.getCode())
//        {
//            return Result.error(codeMsg);
//        }
//
//        leaveWord.setUser(user);
//        leaveWord.setStatus(LeaveWord.NO_REPLY);
//
//        if(leaveWordService.save(leaveWord) == null)
//        {
//            return Result.error(CodeMsg.ADMIN_LEAVE_WORD_ADD_ERROR);
//        }

        return Result.success(true);
    }

}
