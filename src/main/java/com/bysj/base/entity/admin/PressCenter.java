package com.bysj.base.entity.admin;

import com.bysj.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

@Entity
@Table(name="bysj_press_center")
@EntityListeners(AuditingEntityListener.class)
public class PressCenter extends BaseEntity {

    @ValidateEntity(required=true,errorRequiredMsg = "请填写标题",minLength = 10,maxLength = 30,errorMinLengthMsg = "标题长度至少为10",errorMaxLengthMsg = "标题长度不能超过30")
    @Column(name="headline",nullable=false)
    private String headline;//新闻标题

    @ValidateEntity(required=true)
    @Column(name="content",nullable=false)
    private String content;//新闻内容

    @ValidateEntity(required=true,errorRequiredMsg = "请填写作者")
    @Column(name="author",nullable=false)
    private String author;//新闻作者

    @Column(name="picture")
    private String picture;//新闻图片

    @Column(name="is_show")
    private Boolean isShow;//是否展示

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Boolean getShow() {
        return isShow;
    }

    public void setShow(Boolean show) {
        isShow = show;
    }
}
