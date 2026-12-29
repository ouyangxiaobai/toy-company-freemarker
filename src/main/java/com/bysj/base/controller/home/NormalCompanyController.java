package com.bysj.base.controller.home;


import com.bysj.base.entity.admin.Company;
import com.bysj.base.service.admin.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

/**
 * 公司介绍
 * @author zhong
 * @date 2020-11-06
 */
@Controller
@RequestMapping("/home/company")
public class NormalCompanyController {

    @Autowired
    CompanyService companyService;

    /**
     *公司介绍详情
     * @param model
     * @return
     */
    @RequestMapping(value = "/list",method = RequestMethod.GET)
    public String list(Model model)
    {
        List<Company> companiesProfileList =  companyService.findAll();
        model.addAttribute("companiesProfileList",companiesProfileList);
        return "home/company/profile";
    }

}
