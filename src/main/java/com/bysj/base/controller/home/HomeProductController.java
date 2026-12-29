package com.bysj.base.controller.home;

import com.bysj.base.bean.PageBean;
import com.bysj.base.entity.admin.Product;
import com.bysj.base.service.admin.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author wangzihan
 * @date : 2020/11/6 14:42
 */

@RequestMapping("/home/product")
@Controller
public class HomeProductController {

    @Autowired
    private ProductService productService;


    /**
     * 前台产品中心页面
     * @param model
     * @param product
     * @param pageBean
     * @return
     */
    @RequestMapping(value = "/product",method = RequestMethod.GET)
    public String list(Model model, Product product, PageBean<Product> pageBean) {
        model.addAttribute("title", "产品列表");
        pageBean.setPageSize(9);
        model.addAttribute("pageBean", productService.findList(product, pageBean));
        return "home/product/product";
    }

    /**
     * 跳转到产品详情页
     * @param model
     * @param id
     * @return
     */
    @RequestMapping(value = "/detail")
    public String detailList(Model model, @RequestParam(name = "id", required = true) Long id){
        Product product = productService.find(id);
        model.addAttribute("product",product);
        product.setHits(product.getHits()+1);
        productService.save(product);
        return "home/product/detail";
    }

}
