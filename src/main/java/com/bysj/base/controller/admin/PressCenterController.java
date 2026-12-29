package com.bysj.base.controller.admin;

import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.Result;
import com.bysj.base.entity.admin.PressCenter;
import com.bysj.base.service.admin.PressCenterService;
import com.bysj.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 后台新闻中心管理控制器
 * @author Administrator
 */
@Controller
@RequestMapping("/admin/press")
public class PressCenterController {

    @Autowired
    private PressCenterService pressCenterService;

    /**
     * 新闻列表页面
     * @param model
     * @param press
     * @param pageBean
     * @return
     */
    @RequestMapping(value="/list")
    public String list(Model model,PressCenter press,PageBean<PressCenter> pageBean){
        model.addAttribute("title", "新闻列表");
        model.addAttribute("headline", press.getHeadline());
        PageBean<PressCenter> bean = pressCenterService.findList(press, pageBean);
        List<PressCenter> content = bean.getContent();
        for(PressCenter pre:content){
            String trim = pre.getContent().trim();
            pre.setContent(trim);
        }
        model.addAttribute("pageBean",bean);
        return "admin/press/list";
    }

    /**
     * 添加新闻
     * @param model
     * @return
     */
    @RequestMapping(value="/add",method=RequestMethod.GET)
    public String add(Model model){
        model.addAttribute("title","添加新闻");
        return "admin/press/add";
    }

    /**
     * 新闻添加表单提交处理
     * @param press
     * @return
     */
    @RequestMapping(value="/add",method=RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(PressCenter press){
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(press);
        if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        //验证新闻内容长度
        if(press.getContent().length()<=25){
            return Result.error(CodeMsg.ADMIN_PRESSCENTER_CONTENT_ERROR);
        }
        if(press.getHeadline().length()<=10){
            return Result.error(CodeMsg.ADMIN_PRESSCENTER_TITLE_ERROR);
        }
        //到这说明一切符合条件，进行数据库新增
        if(pressCenterService.save(press)==null){
            return Result.error(CodeMsg.ADMIN_PRESSCENTER_ADD_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 新闻编辑页面
     * @param model
     * @return
     */
    @RequestMapping(value="/edit",method=RequestMethod.GET)
    public String edit(Model model,@RequestParam(name="id",required=true)Long id){
        model.addAttribute("press", pressCenterService.find(id));
        return "admin/press/edit";
    }

    /**
     * 编辑新闻信息表单提交处理
     * @param press
     * @return
     */
    @RequestMapping(value="/edit",method=RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(PressCenter press){
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(press);
        if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        if(press.getId() == null || press.getId().longValue() <= 0){
            return Result.error(CodeMsg.ADMIN_PRESSCENTER_NO_EXIST);
        }
        //到这说明一切符合条件，进行数据库保存
        PressCenter findById = pressCenterService.find(press.getId());
        //讲提交的新闻信息指定字段复制到已存在的press对象中,该方法会覆盖新字段内容
        BeanUtils.copyProperties(press, findById, "id","createTime","updateTime");
        if(pressCenterService.save(findById) == null) {
            return Result.error(CodeMsg.ADMIN_PRESSCENTER_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 删除新闻
     * @param id
     * @return
     */
    @RequestMapping(value="/delete",method=RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> delete(@RequestParam(name="id",required=true)Long id){
        try {
            pressCenterService.delete(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.ADMIN_PRESSCENTER_DELETE_ERROR);
        }
        return Result.success(true);
    }

}
