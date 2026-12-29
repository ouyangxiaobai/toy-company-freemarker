package com.bysj.base.dao.admin;

import com.bysj.base.entity.admin.LeaveWord;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
 * @author zhong
 * @date 2020-11-04
 */

@Repository
public interface LeaveWordDao extends JpaRepository<LeaveWord, Long> {

    /**
     * 根据id查询一个留言
     * @param id
     * @return
     */
    @Query("select lw from LeaveWord  lw where lw.id = :id")
    LeaveWord find(@Param("id") Long id);

    /**
     * 根据留言内容查询留言信息
     * @param content
     * @return
     */
    LeaveWord findByContent(String content);

    /**
     * 根据留言用户查询留言信息
     * @param id
     * @return
     */
    @Query("select lw from LeaveWord lw where lw.account = :id")
    List<LeaveWord> findByUserId(@Param("id") Long id);

}
