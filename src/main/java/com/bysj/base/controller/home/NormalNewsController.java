package com.bysj.base.controller.home;


import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.ShowType;
import com.bysj.base.entity.admin.PressCenter;
import com.bysj.base.entity.admin.Product;
import com.bysj.base.service.admin.PressCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;
import java.util.List;

@RequestMapping("/home/news")
@Controller
public class NormalNewsController {


    @Autowired
    private PressCenterService pressCenterService;


    /**
     * 新闻中心
     * @param model
     * @return
     */
    @RequestMapping(value="/list",method=RequestMethod.GET)
    public String pageList(Model model, PageBean<PressCenter> pageBean,PressCenter pressCenter){
        model.addAttribute("pageBean",pressCenterService.findList(pressCenter, pageBean));
        for(PressCenter pre:pageBean.getContent()){
            String trim = pre.getContent().trim();
            pre.setContent(trim);
        }
        return "home/news/news";
    }

    /**
     * 新闻详情
     * @param model
     * @return
     */
    @RequestMapping(value="/details",method=RequestMethod.GET)
    public String details(Model model, @RequestParam("id")Long id){
        PressCenter news = pressCenterService.find(id);

        Date currentTime = news.getCreateTime();
        PressCenter prevNews = pressCenterService.findTop1ByCreateTimeLessThan(currentTime);
        PressCenter nextNews = pressCenterService.findTop1ByCreateTimeGreaterThan(currentTime);
        model.addAttribute("news",news);
        model.addAttribute("prevNews",prevNews);
        model.addAttribute("nextNews",nextNews);
        return "home/news/detail";
    }


}
