package com.bysj.base.bean;

public enum ShowType {
    SHOW(true,"是"),IS_SHOW(false,"否");
    private Boolean code;

    private String name;

    ShowType(Boolean code, String name){
        this.code=code;
        this.name=name;
    }

    public Boolean getCode() {
        return code;
    }

    public void setCode(Boolean code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
