package com.bysj.base.entity.admin;

import com.bysj.base.annotion.ValidateEntity;
import com.bysj.base.entity.home.Account;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * @author zhong
 * @date 2020-11-04
 */
@Entity
@Table(name="bysj_leave_word")
@EntityListeners(AuditingEntityListener.class)
public class LeaveWord extends BaseEntity {

    public static int NO_REPLY = 0; //未回复
    public static int REPLY = 1; //回复了

    public static int NO_DELETE = 0;
    public static int DELETE = 1;

    //留言用户
    @ManyToOne
    @JoinColumn(name = "account_id")
    @ValidateEntity(required = false)
    public Account account;

    //留言内容
    @Column(name = "content",nullable = false)
    @ValidateEntity(required = true,errorRequiredMsg = "留言不能为空")
    public String content;

    //管理员是否回复
    @Column(name="status")
    @ValidateEntity(required = false)
    public Integer status = NO_REPLY;

    //留言是否显示
    //这个主要针对普通用户的删除
    //普通用户删除管理员哪里还是会显示
    @Column(name = "del")
    public Integer del = NO_DELETE;


    public Integer getDel() {
        return del;
    }

    public void setDel(Integer del) {
        this.del = del;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
