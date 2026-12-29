package com.bysj.base.service.admin;

import com.bysj.base.bean.PageBean;
import com.bysj.base.dao.admin.ReplyDao;
import com.bysj.base.entity.admin.Reply;
import com.bysj.base.entity.admin.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author zhong
 * @date 2020-11-04
 */
@Service
public class ReplyService {

    @Autowired
    ReplyDao replyDao;

    /**
     * 根据id查询一条回复记录
     * @param id
     * @return
     */
    public Reply find(Long id)
    {
        return replyDao.find(id);
    }

    /**
     * 根据回复内容查询一个回复记录
     * @param content
     * @return
     */
    public Reply findByContent(String content)
    {
        return replyDao.findByContent(content);
    }

    /**
     * 查询所有回复记录
     * @return
     */
    public List<Reply> findAll()
    {
        return replyDao.findAll();
    }

    /**
     * 报错一条回复
     * @param reply
     * @return
     */
    public Reply save(Reply reply)
    {
        return replyDao.save(reply);
    }

    /**
     * 删除一条回复
     * @param id
     */
    public void delete(Long id)
    {
        replyDao.deleteById(id);
    }

    /**
     * 查询所有回复记录分页显示模糊查询content内容
     * @param reply
     * @param pageBean
     * @return
     */
    public PageBean<Reply> findList(Reply reply, PageBean<Reply> pageBean)
    {
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("content", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<Reply> example = Example.of(reply, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<Reply> findAll = replyDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }


    /**
     * 根据留言id查询
     */
    public List<Reply> findByLeaveWordId(Long id)
    {
        return replyDao.findByLeaveWordId(id);
    }
}
