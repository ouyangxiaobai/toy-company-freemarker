package com.bysj.base.entity.admin;


import com.bysj.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 后台公司实体类
 * @author Administrator
 *
 */

@Entity
@Table(name="bysj_company")
@EntityListeners(AuditingEntityListener.class)
public class Company extends BaseEntity {

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=50,errorRequiredMsg="标题不能为空!",errorMinLengthMsg="标题长度需大于1!",errorMaxLengthMsg="标题长度不能大于50!")
    @Column(name="caption")
    private String caption;//大标题

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=50,errorRequiredMsg="小标题不能为空!",errorMinLengthMsg="小标题长度需大于1!",errorMaxLengthMsg="小标题长度不能大于50!")
    @Column(name="secondary_title")
    public String secondaryTitle; //二级标题


    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=50,errorRequiredMsg="标题不能为空!",errorMinLengthMsg="标题长度需大于1!",errorMaxLengthMsg="标题长度不能大于50!")
    @Column(name="content_title")
    public String contentTitle; //内容标题

    @ValidateEntity(required = true,minLength = 100,errorRequiredMsg = "内容不能为空",errorMinLengthMsg = "内容必须大于100")
    @Column(name="content",nullable = false)
    private String content;//内容

    @ValidateEntity(required=false)
    @Column(name="pic",nullable = false)
    private String pic;//内容图片

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public String getSecondaryTitle() {
        return secondaryTitle;
    }

    public void setSecondaryTitle(String secondaryTitle) {
        this.secondaryTitle = secondaryTitle;
    }

    public String getContentTitle() {
        return contentTitle;
    }

    public void setContentTitle(String contentTitle) {
        this.contentTitle = contentTitle;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

}
