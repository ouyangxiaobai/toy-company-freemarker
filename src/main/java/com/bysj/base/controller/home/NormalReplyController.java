package com.bysj.base.controller.home;

import com.bysj.base.bean.PageBean;
import com.bysj.base.entity.admin.LeaveWord;
import com.bysj.base.entity.admin.Reply;
import com.bysj.base.entity.admin.User;
import com.bysj.base.entity.home.Account;
import com.bysj.base.service.admin.LeaveWordService;
import com.bysj.base.service.admin.ReplyService;
import com.bysj.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 普通用户
 * 1.显示管理员的回复
 * @author zhong
 * @date 2020-11-05
 */
@Controller
@RequestMapping("/home/reply")
public class NormalReplyController {

    @Autowired
    ReplyService replyService;

    @Autowired
    LeaveWordService leaveWordService;


    /**
     * 普通用户查询自己的回复
     * @param model
     * @param id
     * @param reply
     * @param pageBean
     * @return
     */
    @RequestMapping(value = "/list",method = RequestMethod.GET)
    public String list(Model model, @RequestParam("leaveWordId") Long id, Reply reply, PageBean<Reply> pageBean)
    {
//        Account account = ;
//        LeaveWord leaveWord = leaveWordService.find(id);
//        leaveWord.setUser(user);
//
//        reply.setLeaveWord(leaveWord);
//
//        model.addAttribute("title","回复查看");
//        pageBean  = replyService.findList(reply,pageBean);
//
//        model.addAttribute("pageBean", pageBean);
//        model.addAttribute("content",reply.getContent());
//        model.addAttribute("leaveWordId", id);

        return "admin/reply/normal_list";
    }


}
