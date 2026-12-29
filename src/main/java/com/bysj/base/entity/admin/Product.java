package com.bysj.base.entity.admin;


import com.bysj.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 *
 * 产品展示管理实体类
 *
 */
@Entity
@Table(name="bysj_product")
@EntityListeners(AuditingEntityListener.class)
public class Product extends BaseEntity {


    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=50,errorMinLengthMsg="产品名称长度需大于1!",errorMaxLengthMsg="产品名称长度不能大于50!")
    @Column(name = "name",nullable = false,length = 20)
    private String name;//产品名称

    @ValidateEntity(required = true)
    @Column(name = "pic",nullable = false)
    private String pic;  //产品图片

    @ValidateEntity(required = true)
    @Column(name = "introduce",nullable = false)
    private String introduce;  //产品介绍

    @Column(name = "address")
    private String address; //生产地址

    @Column(name = "type",length = 20)
    private Long type; //产品分类

    @ValidateEntity(required = true)
    @Column(name = "state",nullable = false)
    private Long state;   //状态，是否展示在首页

    @Column(name = "hits")
    private Long hits;  //点击量

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=15,errorMinLengthMsg="产品编号长度需大于1!",errorMaxLengthMsg="产品编号长度不能大于15!")
    @Column(name = "num",nullable = false)
    private String num;  //产品编号

    @ValidateEntity(required = true)
    @Column(name = "brand",nullable = false)
    private String brand;  //产品品牌

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Long getHits() {
        return hits;
    }

    public void setHits(Long hits) {
        this.hits = hits;
    }

    public Long getState() {
        return state;
    }

    public void setState(Long state) {
        this.state = state;
    }

    public Long getType() {
        return type;
    }

    public void setType(Long type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public String getIntroduce() {
        return introduce;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", pic='" + pic + '\'' +
                ", introduce='" + introduce + '\'' +
                ", address='" + address + '\'' +
                ", type=" + type +
                ", state=" + state +
                '}';
    }
}
