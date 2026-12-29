package com.bysj.base.controller.home;


import com.bysj.base.annotion.ValidateEntity;
import com.bysj.base.bean.*;
import com.bysj.base.constant.SessionConstant;
import com.bysj.base.entity.admin.*;
import com.bysj.base.entity.home.Account;
import com.bysj.base.listener.SessionListener;
import com.bysj.base.service.admin.*;
import com.bysj.base.service.common.AccountService;
import com.bysj.base.util.SessionUtil;
import com.bysj.base.util.StringUtil;
import com.bysj.base.util.ValidateEntityUtil;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.apache.bcel.classfile.Code;
import org.hibernate.Session;
import org.hibernate.service.spi.SessionFactoryServiceContributor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import sun.misc.Request;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 前台首页
 *
 * @author Administrator
 */
@RequestMapping("/home/index")
@Controller
public class IndexController {


    @Autowired
    private OperaterLogService operaterLogService;

    @Autowired
    private AccountService accountService;



    @Autowired
    private PressCenterService pressCenterService;

    @Autowired
    private ProductService productService;

    @Autowired
    private CompanyService companyService;



    private Logger log = LoggerFactory.getLogger(IndexController.class);

    /**
     * 前台首页
     *
     * @param model
     * @return
     */
    @RequestMapping(value = "/index", method = RequestMethod.GET)
    public String index(Model model) {
        List<Product> productList = productService.findTop3ByState((long) 1);
        List<Product> productsViewList = productService.findTop5ByOrderByHitsDesc();
        List<PressCenter> newsList = pressCenterService.findTop3OrderBy(ShowType.SHOW.getCode());
        List<Company> companyIntroduceList = companyService.findAll();
        Company company = companyIntroduceList.get(0);
        for (PressCenter pre : newsList) {
            String trim = pre.getContent().trim();
            pre.setContent(trim);
        }
        model.addAttribute("productList", productList);
        model.addAttribute("newsList", newsList);
        model.addAttribute("productsViewList", productsViewList);
        model.addAttribute("companyIntroduce", company);
        return "home/index/index";
    }


    /**
     * 前台登录
     *
     * @param model
     * @return
     */
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login(Model model) {
        return "home/index/login";
    }

    /**
     * 登录表单操作
     *
     * @param account
     * @param model
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public Result<Boolean> login(Account account, @RequestParam("code") String code, Model model) {

        //手机号验证
        String phone = "^(13[0-9]|14[5|7]|15[0|1|2|3|4|5|6|7|8|9]|18[0|1|2|3|5|6|7|8|9])\\d{8}$";
        Pattern r = Pattern.compile(phone);
        Matcher m = r.matcher(account.getMobile());
        if (!m.matches()) {
            return Result.error(CodeMsg.HOME_REGISTER_MOBILE_ERROR);
        }
        //验证码验证
        Object attribute = SessionUtil.get(SessionConstant.ACCOUNT_LOGIN_CODE);
        if (attribute == null) {
            return Result.error(CodeMsg.SESSION_EXPIRED);
        }
        if (!code.equalsIgnoreCase(attribute.toString())) {
            return Result.error(CodeMsg.CPACHA_ERROR);
        }
        //根据手机号搜索
        Account findAccount = accountService.findMobile(account.getMobile());
        if (findAccount == null) {
            return Result.error(CodeMsg.HOME_LOGIN_MOBILE_ERROR);
        }
        //密码验证
        if (!account.getPassword().equals(findAccount.getPassword())) {
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }
        //判断是否被冻结了
        if(findAccount.getStatus()==Account.ADMIN_USER_STATUS_UNABLE){
            return Result.error(CodeMsg.ADMIN_USER_UNABLE);
        }
        //表示都通过了
        //把用户放到session中
        SessionUtil.set(SessionConstant.SESSION_ACCOUNT_LOGIN_KEY, findAccount);

        //验证码清空
        SessionUtil.set(SessionConstant.ACCOUNT_LOGIN_CODE, null);
        return Result.success(true);
    }


    /**
     * 注册表单操作
     *
     * @param account
     * @param model
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public Result<Boolean> register(Account account, @RequestParam("code") String code, @RequestParam("rpassword") String rpassword, Model model) {
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(account);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        //手机号验证
        String phone = "^(13[0-9]|14[5|7]|15[0|1|2|3|4|5|6|7|8|9]|18[0|1|2|3|5|6|7|8|9])\\d{8}$";
        Pattern r = Pattern.compile(phone);
        Matcher m = r.matcher(account.getMobile());
        if (!m.matches()) {
            return Result.error(CodeMsg.HOME_REGISTER_MOBILE_ERROR);
        }
        //邮箱验证
        String pattern = "^\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*$";
        Pattern emailReg = Pattern.compile(pattern);
        Matcher email = emailReg.matcher(account.getEmail());
        if (!email.matches()) {
            return Result.error(CodeMsg.HOME_REGISTER_EMAIL_ERROR);
        }
        //密码验证
        if (!account.getPassword().equals(rpassword)) {
            return Result.error(CodeMsg.HOME_REGISTER_PASSWORD_ERROR);
        }
        //验证码验证
        Object attribute = SessionUtil.get(SessionConstant.ACCOUNT_REGISTER_CODE);
        if (attribute == null) {
            return Result.error(CodeMsg.SESSION_EXPIRED);
        }
        if (!code.equalsIgnoreCase(attribute.toString())) {
            return Result.error(CodeMsg.CPACHA_ERROR);
        }
        //表示都通过了
        //如果该手机号已经注册让他去登录
        Account findAccount = accountService.findMobile(account.getMobile());
        if (findAccount != null) {
            return Result.error(CodeMsg.HOME_REGISTER_MOBILE_EMPTY_ERROR);
        }
        Account accountSave = accountService.save(account);
        if (accountSave == null) {
            return Result.error(CodeMsg.HOME_REGISTER_ERROR);
        }
        //验证码清空
        SessionUtil.set(SessionConstant.ACCOUNT_REGISTER_CODE, null);
        return Result.success(true);
    }

    /**
     * 前台注册
     *
     * @param model
     * @return
     */
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String register(Model model) {
        return "home/index/register";
    }

    /**
     * 退出登录
     *
     * @param model
     * @return
     */
    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public String logout(Model model) {
        SessionUtil.set(SessionConstant.SESSION_ACCOUNT_LOGIN_KEY, null);
        return "redirect:index";
    }


    /**
     * 个人中心
     *
     * @param model
     * @return
     */
    @RequestMapping(value = "/personal", method = RequestMethod.GET)
    public String personal(Model model) {
        Account loginAccount = SessionUtil.getLoginAccount();
        model.addAttribute("loginAccount", loginAccount);
        return "home/index/personal_center";
    }


    /**
     * 个人中心保存操作
     * @param account
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "editPersonal", method = RequestMethod.POST)
    public Result<Boolean> editPersonal(Account account) {
        Account loginAccount = SessionUtil.getLoginAccount();
        if(loginAccount==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_ISEMP_ERROR);
        }
        if(StringUtils.isEmpty(account.getPassword())){
            return Result.error(CodeMsg.HOME_PASSWORD_ISEMP_ERROR);
        }
        BeanUtils.copyProperties(account, loginAccount, "id","createTime","updateTime","mobile","status");
        Account save = accountService.save(loginAccount);
        //判断是否成功
        if(save==null){
            return Result.error(CodeMsg.HOME_UPDATE_ACCOUNT_ERROR);
        }
        //一切顺利 重新放到session
        SessionUtil.set(SessionConstant.SESSION_ACCOUNT_LOGIN_KEY,loginAccount);
        return Result.success(true);
    }
}
