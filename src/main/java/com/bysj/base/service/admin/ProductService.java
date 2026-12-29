package com.bysj.base.service.admin;

import com.bysj.base.bean.PageBean;
import com.bysj.base.dao.admin.ProductDao;
import com.bysj.base.entity.admin.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 产品管理service
 */
@Service
public class ProductService {

    @Autowired
    private ProductDao productDao;

    /**
     * 根据产品id查询
     * @param id
     * @return
     */
    public Product find(Long id) {
        return productDao.find(id);
    }

    /**
     * 按照产品名查找产品
     * @param name
     * @return
     */
    public Product findByName(String name) {
        return productDao.findByName(name);
    }

    /**
     * 产品添加/编辑操作
     *
     * @param product
     * @return
     */
    public Product save(Product product) {
        return productDao.save(product);
    }

    /**
     * 分页查询产品列表
     * @param product
     * @param pageBean
     * @return
     */
    public PageBean<Product> findList(Product product, PageBean<Product> pageBean) {
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<Product> example = Example.of(product, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page<Product> findAll = productDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 判断产品名是否存在，添加和编辑均可判断
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name, Long id) {
        Product product = productDao.findByName(name);
        if (product != null) {
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if (product.getId().longValue() != id.longValue()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断产品编号是否存在，添加和编辑均可判断
     * @param num
     * @param id
     * @return
     */
    public boolean isExistNum(String num, Long id) {
        Product product = productDao.findByNum(num);
        if (product != null) {
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if (product.getId().longValue() != id.longValue()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 根据产品id进行删除
     * @param id
     */
    public void delete(Long id) {
        productDao.deleteById(id);
    }

    /**
     * 返回产品总数
     * @return
     */
    public long total() {
        return productDao.count();
    }


    /**
     * 查询出需要展示在页面的前三条数据
     * @param state
     * @return
     */
    public List<Product> findTop3ByState(Long state){
        return productDao.findTop3ByStateOrderByUpdateTimeDesc(state);
    }

    /**
     * 查询出点击量最高的5个产品
     * @return
     */
    public List<Product> findTop5ByOrderByHitsDesc(){
        return productDao.findTop5ByOrderByHitsDesc();
    }
}
