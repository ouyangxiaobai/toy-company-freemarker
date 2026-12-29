package com.bysj.base.entity.admin;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;
import java.util.List;


/**
 * 售后实体类
 */
@Entity
@Table(name = "bysj_after_sale")
@EntityListeners(AuditingEntityListener.class)
public class AfterSale extends BaseEntity {

    @Column(name ="headline",nullable = false,length = 18)
    private String headline;//售后大标题

    @Column(name = "subhead",nullable = false,length = 18)
    private String subhead;//售后小标题

    @Column(name = "content",nullable = false,length = 255)
    private String content;//售后内容

    @Override
    public String toString() {
        return "afterSale{" +
                "headline='" + headline + '\'' +
                ", subhead='" + subhead + '\'' +
                ", content='" + content + '\'' +
                '}';
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public String getSubhead() {
        return subhead;
    }

    public void setSubhead(String subhead) {
        this.subhead = subhead;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
