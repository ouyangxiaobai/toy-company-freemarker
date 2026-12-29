package com.bysj.base.service.admin;

import com.bysj.base.dao.admin.AfterSaleDao;
import com.bysj.base.entity.admin.AfterSale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 售后服务service层
 */
@Service
@Transactional
public class AfterSaleService {
    @Autowired
    AfterSaleDao afterSaleDao;


    /**
     * 添加 修改
     * @param afterSale
     * @return
     */
    public AfterSale save(AfterSale afterSale){
        return afterSaleDao.save(afterSale);
    }

    /**
     * 删除
     * @param id
     */
    public void deleteById(Long id){
        afterSaleDao.deleteById(id);
    }

    /**
     * 查询所有
     * @return
     */
    public List<AfterSale>findAll(){
        return afterSaleDao.findAll();
    }

    public AfterSale findById(Long id){
        return afterSaleDao.find(id);
    }

}
