package com.bysj.base.controller.admin;

import com.bysj.base.annotion.ValidateEntity;
import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.Result;
import com.bysj.base.entity.admin.Company;
import com.bysj.base.service.admin.CompanyService;
import com.bysj.base.service.admin.OperaterLogService;
import com.bysj.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 公司后台管理控制层
 */
@RequestMapping("/admin/company")
@Controller
public class CompanyController {
    
    @Autowired
    private CompanyService companyService;
    @Autowired
    private OperaterLogService operaterLogService;


    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public String list(Model model, Company company, PageBean<Company> pageBean)
    {
        model.addAttribute("title","公司介绍");
        model.addAttribute("pageBean",companyService.findList(company, pageBean));
        model.addAttribute("title_news", company.getCaption());

        return "admin/company/list";
    }

    @RequestMapping(value = "/delete",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> delete(@RequestParam("id")Long id)
    {
        try
        {
            companyService.delete(id);
        }catch (Exception e)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_DELETE_ERROR);
        }

        return Result.success(true);
    }

    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String add(Model model)
    {
        model.addAttribute("title","添加公司介绍");

        return "admin/company/add";
    }

    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Company company)
    {
        if(company == null)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_ADD_ERROR);
        }

        if(company.getContent() != null && company.getContent().length() <= 100)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_ADD_ERROR);
        }

        CodeMsg codeMsg = ValidateEntityUtil.validate(company);
        if(codeMsg.getCode() != CodeMsg.SUCCESS.getCode())
        {
            return Result.error(codeMsg);
        }

        if(company.getContent() != null && company.getContent().trim().length() == 0)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_ADD_ERROR);
        }

        if(companyService.save(company) == null)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_ADD_ERROR);
        }

        operaterLogService.add("添加公司介绍成功:" + company.getCaption());
        return Result.success(true);
    }


    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String edit(Model model, @RequestParam("id")Long id)
    {
        Company company = companyService.find(id);
        model.addAttribute("title","公司信息编辑");
        model.addAttribute("company",company);

        return "admin/company/edit";
    }

    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Company company)
    {

        if(company == null)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_EDIT_ERROR);
        }

        if(company.getContent() != null && company.getContent().length() <= 100)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_EDIT_ERROR);
        }

        if(company != null && company.getId() == null)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_EDIT_ERROR);
        }

        CodeMsg codeMsg = ValidateEntityUtil.validate(company);
        if(codeMsg.getCode() != CodeMsg.SUCCESS.getCode())
        {
            return Result.error(codeMsg);
        }

        if(company.getContent() != null && company.getContent().trim().length() == 0)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_EDIT_ERROR);
        }

        Company findById = companyService.find(company.getId());
        //讲提交的用户信息指定字段复制到已存在的user对象中,该方法会覆盖新字段内容
        BeanUtils.copyProperties(company, findById, "id","createTime","updateTime");
        if(companyService.save(findById) == null)
        {
            return Result.error(CodeMsg.ADMIN_COMPANY_EDIT_ERROR);
        }
        return Result.success(true);
    }
}
