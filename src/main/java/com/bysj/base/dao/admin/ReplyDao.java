package com.bysj.base.dao.admin;

import com.bysj.base.entity.admin.Reply;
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
public interface ReplyDao extends JpaRepository<Reply, Long> {

    /**
     * 根据id查询一个回复内容
     * @param id
     * @return
     */
    @Query("select r from Reply r where r.id = :id")
    Reply find(@Param("id") Long id);

    /**
     * 根据回复内容查询回复信息
     * @param content
     * @return
     */
    Reply findByContent(String content);

    /**
     * 根据留言id查询
     */

    List<Reply> findByLeaveWordId(Long id);
}
