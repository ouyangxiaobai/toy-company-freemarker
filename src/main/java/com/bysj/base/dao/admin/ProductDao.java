package com.bysj.base.dao.admin;

import com.bysj.base.entity.admin.Product;
import com.bysj.base.entity.admin.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

/**
 * 产品管理处理层
 *
 */
@Repository
public interface ProductDao extends JpaRepository<Product,Long> {

    /**
     * 按照产品名查找产品信息
     * @param name
     * @return
     */
    public Product findByName(String name);

    /**
     * 按照产品编号查找产品信息
     * @param num
     * @return
     */
    public Product findByNum(String num);


    /**
     * 根据产品id查询
     * @param id
     * @return
     */
    @Query("select p from Product p where id = :id")
    public Product find(@Param("id")Long id);

    public List<Product> findTop3ByStateOrderByUpdateTimeDesc(@Param("state") Long state);

    //点击量排行前五的产品
    public List<Product> findTop5ByOrderByHitsDesc();
}
