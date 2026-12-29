package com.bysj.base.controller.home;

import com.bysj.base.config.SiteConfig;
import com.bysj.base.service.admin.AfterSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.UnsupportedEncodingException;

@Controller
@RequestMapping("/home/after_sale")
public class AfterSaleController {

    @Autowired
    AfterSaleService afterSaleService;

    @Autowired
    SiteConfig siteConfig;

    @RequestMapping(value="/index",method = RequestMethod.GET)
    public String list(Model model)
    {

        String content  = null;
        try {
            content = new String(siteConfig.getAfterSale().getBytes("ISO-8859-1"),"UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        model.addAttribute("content", content);
        return "home/after_sale/index";
    }
}
