package com.bysj.base.entity.admin;

import com.bysj.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 回复类
 * @author zhong
 * @date 2020-11-04
 */
@Entity
@Table(name="bysj_reply")
@EntityListeners(AuditingEntityListener.class)
public class Reply extends BaseEntity {

    //回复的管理员
    @ManyToOne
    @JoinColumn(name = "user_id")
    public User user;

    //回复的帖子
    @ManyToOne
    @JoinColumn(name = "leave_word_id")
    public LeaveWord leaveWord;

    //回复内容
    @Column(name = "content")
    @ValidateEntity(required = true, errorRequiredMsg = "回复内容不能为空")
    public String content;


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LeaveWord getLeaveWord() {
        return leaveWord;
    }

    public void setLeaveWord(LeaveWord leaveWord) {
        this.leaveWord = leaveWord;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
