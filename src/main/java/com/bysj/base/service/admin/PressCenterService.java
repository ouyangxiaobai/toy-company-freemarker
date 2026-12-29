package com.bysj.base.service.admin;

import com.bysj.base.bean.PageBean;
import com.bysj.base.dao.admin.PressCenterDao;
import com.bysj.base.entity.admin.PressCenter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;


/**
 *
 * 新闻中心数据处理层
 */
@Service
public class PressCenterService {


    @Autowired
    PressCenterDao pressCenterDao;

    /**
     * 根据新闻id查询
     * @param id
     * @return
     */
    public PressCenter find(Long id){
        return pressCenterDao.find(id);
    }

    /**
     * 按照新闻标题查找新闻
     * @param headline
     * @return
     */
    public PressCenter findByHeadline(String headline){
        return pressCenterDao.findByHeadline(headline);
    }

    /**
     * 新闻添加/编辑操作
     * @param pressCenter
     * @return
     */
    public PressCenter save(PressCenter pressCenter){
        return pressCenterDao.save(pressCenter);
    }
    /**
     * 分页查询新闻列表
     * @param press
     * @param pageBean
     * @return
     */
    public PageBean<PressCenter> findList(PressCenter press, PageBean<PressCenter> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("headline", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("isShow");
        Example<PressCenter> example = Example.of(press, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<PressCenter> findAll = pressCenterDao.findAll(example,pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }
    /**
     * 判断新闻标题是否存在，添加和编辑均可判断
     * @param headline
     * @param id
     * @return
     */
    public boolean isExistHeadLine(String headline,Long id){
        PressCenter pressCenter = pressCenterDao.findByHeadline(headline);
        if(pressCenter != null){
            //表示新闻标题存在，接下来判断是否是编辑新闻的本身
            if(pressCenter.getId().longValue() != id.longValue()){
                return true;
            }
        }
        return false;
    }

    /**
     * 按照新闻id删除
     * @param id
     */
    public void delete(Long id){
        pressCenterDao.deleteById(id);
    }

    /**
     * 返回新闻总数
     * @return
     */
    public long total(){
        return pressCenterDao.count();
    }


    /**
     * 根据是否展示查询新闻
     * @param show
     * @return
     */
    public List<PressCenter> findTop3OrderBy(Boolean show){
        return pressCenterDao.findTop3ByIsShowOrderByUpdateTimeDesc(show);
    }

    /**
     * 查询所有的新闻
     * @return
     */
    public List<PressCenter> findIndexAll(){
        return pressCenterDao.findAll();
    }

    /**
     * 上一篇新闻
     * @param currentTime
     * @return
     */
    public PressCenter findTop1ByCreateTimeLessThan(Date currentTime){
        return  pressCenterDao.findTop1ByCreateTimeLessThan(currentTime);
    }

    /**
     * 下一篇
     * @param currentTime
     * @return
     */
    public PressCenter findTop1ByCreateTimeGreaterThan(Date currentTime){
        return pressCenterDao.findTop1ByCreateTimeGreaterThan(currentTime);
    }
}
