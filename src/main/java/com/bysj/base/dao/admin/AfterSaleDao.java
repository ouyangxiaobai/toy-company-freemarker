package com.bysj.base.dao.admin;


import com.bysj.base.entity.admin.AfterSale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * 售后服务dao层
 */
@Repository
public interface AfterSaleDao extends JpaRepository<AfterSale, Long> {


    @Query("select af from AfterSale af where id= :id")
    public AfterSale find(Long id);

}
