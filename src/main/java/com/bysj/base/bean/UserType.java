package com.bysj.base.bean;

public enum UserType {
    USER(9l,"普通用户"),ADMIN(1l,"管理员");
    private Long code;

    private String name;

    UserType(Long code,String name){
        this.code=code;
        this.name=name;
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
