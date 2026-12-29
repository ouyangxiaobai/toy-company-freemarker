package com.bysj.base.controller.admin;

import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.Result;
import com.bysj.base.entity.admin.LeaveWord;
import com.bysj.base.entity.admin.Reply;
import com.bysj.base.entity.admin.User;
import com.bysj.base.service.admin.LeaveWordService;
import com.bysj.base.service.admin.OperaterLogService;
import com.bysj.base.service.admin.ReplyService;
import com.bysj.base.util.SessionUtil;
import com.bysj.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author zhong
 * @date 2020-11-05
 */
@Controller
@RequestMapping("/admin/reply")
public class ReplayController {

    @Autowired
    ReplyService replyService;

    @Autowired
    OperaterLogService operaterLogService;

    @Autowired
    LeaveWordService leaveWordService;

    /**
     * 管理员的回复页面
     * @param model
     * @param id
     * @return
     */
    @RequestMapping(value="/add",method = RequestMethod.GET)
    public String add(Model model, @RequestParam("id") Long id)
    {
        //找到留言
        LeaveWord leaveWord = leaveWordService.find(id);
        model.addAttribute("leaveWord",leaveWord);

        return "admin/reply/add";
    }

    /**
     * 管理员的回复添加rest方法
     * @param reply
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Reply reply)
    {
        if(reply == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        if(reply.getContent() != null && reply.getContent().trim().length() == 0)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        if(reply.leaveWord != null && reply.leaveWord.getId() == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        CodeMsg codeMsg = ValidateEntityUtil.validate(reply);
        if(codeMsg.getCode() != CodeMsg.SUCCESS.getCode())
        {
            return Result.error(codeMsg);
        }

        User user = SessionUtil.getLoginedUser();
        if(user == null)
        {
            return Result.error(CodeMsg.USER_SESSION_EXPIRED);
        }
        reply.setUser(user);

        LeaveWord leaveWord = leaveWordService.find(reply.getLeaveWord().getId());
        if(leaveWord == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        leaveWord.status = LeaveWord.REPLY;

        if(leaveWordService.save(leaveWord) == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        reply.setLeaveWord(leaveWord);
        if(replyService.save(reply) == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        operaterLogService.add("添加了一条回复" + reply.getContent());
        return Result.success(true);
    }

    /**
     * 回复页面的显示
     * @param model
     * @param reply
     * @param pageBean
     * @return
     */
    @RequestMapping(value = "/list",method = RequestMethod.GET)
    public String list(Model model, Reply reply, PageBean<Reply> pageBean)
    {
        model.addAttribute("title","回复管理");
        pageBean = replyService.findList(reply, pageBean);
        model.addAttribute("pageBean", pageBean);
        model.addAttribute("content",reply.getContent());

        return "admin/reply/list";
    }

    /**
     * 回复的消息撤回
     * @param id
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public Result<Boolean> delete(@RequestParam("id")Long id)
    {
        Reply reply = replyService.find(id);
        if(reply == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_DELETE_ERROR);
        }

        try
        {
            replyService.delete(reply.getId());
        }catch (Exception e)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_DELETE_ERROR);
        }

        operaterLogService.add("管理员删除了一条回复" + reply.getContent());

        LeaveWord leaveWord = reply.getLeaveWord();
        if(leaveWord == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_DELETE_ERROR);
        }

        Long leaveWordId = leaveWord.getId();
        List<Reply> replies = replyService.findByLeaveWordId(leaveWordId);
        if(replies.size() == 0)
        {
            LeaveWord findById = leaveWordService.find(leaveWordId);
            findById.status = 0;
            if(leaveWordService.save(findById) == null)
            {
                return  Result.error(CodeMsg.ADMIN_REPLY_DELETE_ERROR);
            }
        }

        return Result.success(true);
    }

    /**
     * 回复的编辑页面
     * @param model
     * @param id
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.GET)
    public String edit(Model model,@RequestParam("id") Long id)
    {
        Reply reply = replyService.find(id);

        model.addAttribute("title","回复编辑");
        model.addAttribute("reply", reply);

        return "admin/reply/edit";
    }

    /**
     * 回复页面的Rest提交
     * @param reply
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    public Result<Boolean> edit(Reply reply)
    {
        if(reply == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_EDIT_ERROR);
        }

        if(reply.getLeaveWord() != null && reply.getLeaveWord().getId() == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_EDIT_ERROR);
        }

        if(reply.getContent() != null && reply.getContent().trim().length() == 0)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        User user = SessionUtil.getLoginedUser();
        if(user == null)
        {
            return Result.error(CodeMsg.USER_SESSION_EXPIRED);
        }
        reply.setUser(user);

        LeaveWord leaveWord = leaveWordService.find(reply.getLeaveWord().getId());
        if(leaveWord == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }
        reply.setLeaveWord(leaveWord);

        Reply findById = replyService.find(reply.getId());
        findById.setUser(user);
        findById.setLeaveWord(leaveWord);
        findById.setContent(reply.getContent());

        if(replyService.save(findById) == null)
        {
            return Result.error(CodeMsg.ADMIN_REPLY_ADD_ERROR);
        }

        operaterLogService.add("编辑了一条回复:" + reply.getContent());
        return Result.success(true);
    }
}
