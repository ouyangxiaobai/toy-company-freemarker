package com.bysj.base.service.admin;

import com.bysj.base.bean.PageBean;
import com.bysj.base.dao.admin.CompanyDao;
import com.bysj.base.entity.admin.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公司管理Service
 */
@Service
public class CompanyService {

    @Autowired
    private CompanyDao companyDao;

    /**
     * 查询公司所有信息
     * @return
     */
    public List<Company> find(){
        return companyDao.findAll();
    }

    /**
     * 根据公司信息id查询
     * @param id
     * @return
     */
    public Company find(Long id){
        return companyDao.find(id);
    }

    /**
     * 按照标题查找信息
     * @param caption
     * @return
     */
    public Company findByCaption(String caption){
        return companyDao.findCompanyByCaption(caption);
    }

    /**
     * 用户添加/编辑操作
     * @param company
     * @return
     */
    public Company save(Company company){
        return companyDao.save(company);
    }

    /**
     * 分页查询用户列表
     * @param company
     * @param pageBean
     * @return
     */
    public PageBean<Company> findList(Company company, PageBean<Company> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("caption", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<Company> example = Example.of(company, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<Company> findAll = companyDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }


    /**
     * 按照公司信息id删除
     * @param id
     */
    public void delete(Long id){
        companyDao.deleteById(id);
    }

    /**
     * 返回公司西信息总数
     * @return
     */
    public long total(){
        return companyDao.count();
    }


    public List<Company> findAll()
    {
        return companyDao.findAll();
    }



}
