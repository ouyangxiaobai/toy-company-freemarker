package com.bysj.base.entity.admin;

public enum ProductType {

    ADULT(1l,"成人分类"),CHILD(2l,"儿童分类");

    private Long code;
    private String name;

    ProductType(Long code, String name) {
        this.code = code;
        this.name = name;
    }

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
