package com.bysj.base.dao.admin;

import com.bysj.base.entity.admin.PressCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface PressCenterDao extends JpaRepository<PressCenter, Long> {
    /**
     * 按照新闻标题查找新闻
     * @param headline
     * @return
     */
    public PressCenter findByHeadline(String headline);

    /**
     * 根据新闻id查询
     * @param id
     * @return
     */
    @Query("select p from PressCenter p where id=:id")
    public PressCenter find(@Param("id")Long id);

    /**
     * 根据是否展示查询新闻
     * @param show
     * @return
     */
    List<PressCenter>findTop3ByIsShowOrderByUpdateTimeDesc(@Param("show")Boolean show);

    /**
     * 上一篇
     * @param currentTime
     * @return
     */
    PressCenter findTop1ByCreateTimeLessThan(@Param("currentTime")Date currentTime);

    /**
     * 下一篇
     * @param currentTime
     * @return
     */
    PressCenter findTop1ByCreateTimeGreaterThan(@Param("currentTime")Date currentTime);
}
