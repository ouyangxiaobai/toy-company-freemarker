package com.bysj.base.service.admin;

import com.bysj.base.bean.PageBean;
import com.bysj.base.dao.admin.LeaveWordDao;
import com.bysj.base.entity.admin.LeaveWord;
import com.bysj.base.entity.admin.Reply;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveWordService {

    @Autowired
    LeaveWordDao leaveWordDao;

    /**
     * 根据ID查找一条留言
     * @param id
     * @return
     */
    public LeaveWord find(Long id)
    {
        return leaveWordDao.find(id);
    }

    /**
     * 根据内容查询一条留言
     * @param content
     * @return
     */
    public LeaveWord findByContent(String content)
    {
        return leaveWordDao.findByContent(content);
    }

    /**
     * 查询所有留言
     * @return
     */
    public List<LeaveWord> findAll()
    {
        return leaveWordDao.findAll();
    }

    /**
     * 保存一条留言
     * @param leaveWord
     * @return
     */
    public LeaveWord save(LeaveWord leaveWord)
    {
        return leaveWordDao.save(leaveWord);
    }

    /**
     * 删除一条留言信息
     * @param id
     */
    public void delete(Long id)
    {
        leaveWordDao.deleteById(id);
    }

    /**
     * 查询所有留言根据内容分页
     * @param leaveWord
     * @param pageBean
     * @return
     */
    public PageBean<LeaveWord> findList(LeaveWord leaveWord, PageBean<LeaveWord> pageBean)
    {
        ExampleMatcher withMatcher = ExampleMatcher
                .matching()
                .withMatcher("content", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("status","del");

       // Sort sort = new Sort(Sort.Direction.ASC,"del");
	    Sort sort = Sort.by(Sort.Direction.ASC, "del");

        Example<LeaveWord> example = Example.of(leaveWord, withMatcher);

        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(), sort);
        Page<LeaveWord> findAll = leaveWordDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 普通用户查询自己的留言分页
     * @param leaveWord
     * @param pageBean
     * @return
     */
    public PageBean<LeaveWord> findListNormal(LeaveWord leaveWord, PageBean<LeaveWord> pageBean)
    {
        ExampleMatcher withMatcher = ExampleMatcher
                .matching()
                .withMatcher("content", ExampleMatcher.GenericPropertyMatchers.contains())
                .withIgnorePaths("status");

      //  Sort sort = new Sort(Sort.Direction.DESC,"id");
	    Sort sort = Sort.by(Sort.Direction.DESC, "id");
	    Example<LeaveWord> example = Example.of(leaveWord, withMatcher);

        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(), sort);
        Page<LeaveWord> findAll = leaveWordDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 根据留言用户查询留言信息
     * @param id
     * @return
     */
    public List<LeaveWord> findByUserId(Long id)
    {
        return leaveWordDao.findByUserId(id);
    }
}
