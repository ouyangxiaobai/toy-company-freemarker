package com.bysj.base.controller.home;

import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.Result;
import com.bysj.base.entity.home.Account;
import com.bysj.base.service.common.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/home/user")
public class NormalUserController {

    @Autowired
    AccountService accountService;

    @RequestMapping(value = "edit",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Account account, String password2)
    {
        if(account == null)
        {
            return Result.error(CodeMsg.HOME_USER_EDIT_ERROR);
        }

        if(account.getPassword() == null || password2 == null)
        {
            return Result.error(CodeMsg.HOME_USER_EDIT_ERROR);
        }

        if(!account.getPassword().equals(password2))
        {
            return Result.error(CodeMsg.HOME_USER_EDIT_PASSWORD_ERROR);
        }

        if(account.getPassword().trim().length() < 4)
        {
            return Result.error(CodeMsg.HOME_USER_EDIT_ERROR);
        }

        Account findByPhone = accountService.findMobile(account.getMobile());
        if(findByPhone == null)
        {
            return Result.error(CodeMsg.HOME_USER_EDIT_PHONE_ERROR);
        }

        if(findByPhone.getPassword().equals(password2))
        {
            return Result.success(true);
        }

        findByPhone.setPassword(password2);
        if(accountService.save(findByPhone) == null)
        {
            return Result.error(CodeMsg.HOME_USER_EDIT_ERROR);
        }

        return Result.success(true);
    }
}
