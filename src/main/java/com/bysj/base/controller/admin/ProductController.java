package com.bysj.base.controller.admin;


import com.alibaba.fastjson.JSONObject;
import com.bysj.base.bean.CodeMsg;
import com.bysj.base.bean.PageBean;
import com.bysj.base.bean.Result;
import com.bysj.base.controller.common.UploadController;
import com.bysj.base.entity.admin.Product;
import com.bysj.base.entity.admin.ProductType;
import com.bysj.base.service.admin.OperaterLogService;
import com.bysj.base.service.admin.ProductService;
import com.bysj.base.util.StringUtil;
import com.bysj.base.util.ValidateEntityUtil;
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
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;


/**
 * 后台产品管理控制器
 */
@RequestMapping("/admin/product")
@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private OperaterLogService operaterLogService;

    @Value("${bysj.upload.photo.sufix}")
    private String uploadPhotoSufix;

    @Value("${bysj.upload.photo.maxsize}")
    private long uploadPhotoMaxSize;

    @Value("${bysj.upload.photo.path}")
    private String uploadPhotoPath;//文件保存位置

    private Logger log = LoggerFactory.getLogger(UploadController.class);

    /**
     * 产品列表页面
     * @param model
     * @param product
     * @param pageBean
     * @return
     */
    @RequestMapping(value = "/list")
    public String list(Model model, Product product, PageBean<Product> pageBean) {
        model.addAttribute("title", "产品列表");
        model.addAttribute("name", product.getName());
        ProductType[] values = ProductType.values();
        model.addAttribute("values",values);
        model.addAttribute("pageBean", productService.findList(product, pageBean));
        return "admin/product/list";
    }

    /**
     * 新增产品页面
     *
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String add(Model model) {
        ProductType[] values = ProductType.values();
        model.addAttribute("values",values);
        return "admin/product/add";
    }


    /**
     * 产品添加表单提交处理
     * @param product
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Product product) {
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(product);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        //判断产品编号是否存在
        if (productService.isExistNum(product.getNum(), 0l)) {
            return Result.error(CodeMsg.ADMIN_PRODUCTNUM_EXIST);
        }
        //判断产品名是否存在
        if (productService.isExistName(product.getName(), 0l)) {
            return Result.error(CodeMsg.ADMIN_PRODUCTNAME_EXIST);
        }
        product.setHits(0l);
        //到这说明一切符合条件，进行数据库新增
        if (productService.save(product) == null) {
            return Result.error(CodeMsg.ADMIN_PRODUCT_ADD_ERROR);
        }
        operaterLogService.add("添加产品，产品名：" + product.getName());
        return Result.success(true);
    }

    /**
     * 产品编辑页面
     * @param model
     * @return
     */
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String edit(Model model, @RequestParam(name = "id", required = true) Long id) {
        ProductType[] values = ProductType.values();
        model.addAttribute("values",values);
        model.addAttribute("product", productService.find(id));
        return "admin/product/edit";
    }

    /**
     * 编辑产品信息表单提交处理
     * @param product
     * @return
     */
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Product product) {
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(product);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        if (product.getId() == null || product.getId().longValue() <= 0) {
            return Result.error(CodeMsg.ADMIN_PRODUCT_NO_EXIST);
        }
        //判断产品编号是否存在
        if (productService.isExistNum(product.getNum(), product.getId())) {
            return Result.error(CodeMsg.ADMIN_PRODUCTNUM_EXIST);
        }
        //判断产品名是否存在
        if (productService.isExistName(product.getName(), product.getId())) {
            return Result.error(CodeMsg.ADMIN_PRODUCTNAME_EXIST);
        }
        //到这说明一切符合条件，进行数据库保存
        Product findById = productService.find(product.getId());
        //讲提交的用户信息指定字段复制到已存在的user对象中,该方法会覆盖新字段内容
        BeanUtils.copyProperties(product, findById, "id", "createTime", "updateTime");
        if (productService.save(findById) == null) {
            return Result.error(CodeMsg.ADMIN_PRODUCT_EDIT_ERROR);
        }
        operaterLogService.add("编辑产品，产品名：" + product.getName());
        return Result.success(true);
    }


    /**
     * 删除产品信息
     * @param id
     * @return
     */
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> delete(@RequestParam(name = "id", required = true) Long id) {
        try {
            productService.delete(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.ADMIN_PRODUCT_DELETE_ERROR);
        }
        operaterLogService.add("添加产品，产品ID：" + id);
        return Result.success(true);
    }



    /**
     * 富文本kindedit的图片上传
     * @param request
     * @param response
     * @param imgFile
     * @throws IOException
     */
    @ResponseBody
    @RequestMapping(value = "/uploadFile", method = RequestMethod.POST)
    public void uploadFile(HttpServletRequest request, HttpServletResponse response, @RequestParam("imgFile") MultipartFile imgFile) throws IOException {

        PrintWriter out = response.getWriter();

        //判断文件类型是否是图片
        String originalFilename = imgFile.getOriginalFilename();
        //获取文件后缀
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."), originalFilename.length());
        if (!uploadPhotoSufix.contains(suffix.toLowerCase())) {
            out.write("图片格式不正确！");
        }
        if (imgFile.getSize() / 1024 > uploadPhotoMaxSize) {
            CodeMsg codeMsg = CodeMsg.UPLOAD_PHOTO_ERROR;
            codeMsg.setMsg("图片大小不能超过" + (uploadPhotoMaxSize / 1024) + "M");
            out.write(String.valueOf(codeMsg));
        }
        //准备保存文件
        File filePath = new File(uploadPhotoPath);
        if (!filePath.exists()) {
            //若不存在文件夹，则创建一个文件夹
            filePath.mkdir();
        }
        filePath = new File(uploadPhotoPath + "/" + StringUtil.getFormatterDate(new Date(), "yyyyMMdd"));
        //判断当天日期的文件夹是否存在，若不存在，则创建
        if (!filePath.exists()) {
            //若不存在文件夹，则创建一个文件夹
            filePath.mkdir();
        }
        String filename = StringUtil.getFormatterDate(new Date(), "yyyyMMdd") + "/" + System.currentTimeMillis() + suffix;
        try {
            imgFile.transferTo(new File(uploadPhotoPath + "/" + filename));
        } catch (IllegalStateException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        log.info("图片上传成功，保存位置：" + uploadPhotoPath + filename);

        response.setContentType("application/json; charset=UTF-8");
        JSONObject obj = new JSONObject();
        obj.put("error", 0);
        obj.put("url", "/photo/view?filename=" +  "/" + filename);
        out.println(obj.toJSONString());

    }


}






