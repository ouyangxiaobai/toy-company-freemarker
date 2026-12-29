package com.bysj.base.dao.admin;

import com.bysj.base.entity.admin.Company;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 公司数据库处理层
 */
@Repository
public interface CompanyDao extends JpaRepository<Company,Long> {

    /**
     * 按照标题查找相关信息
     * @param title
     * @return
     */
    Company findCompanyByCaption(String title);

    /**
     * 根据公司信息的id查询
     * @param id
     * @return
     */
    @Query("select c from Company c where id = :id")
    Company find(@Param("id")Long id);


}
