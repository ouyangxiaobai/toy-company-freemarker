<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <link rel="stylesheet" href="/home/css/basic.css">
    <link rel="stylesheet" href="/home/css/login.css">
    <#include  "../common/common.ftl"/>
    <script type="text/javascript" src="/home/js/jQuery.js"></script>
    <script type="text/javascript" src="/home/js/basic.js"></script>

    <title>玩具官网</title>
</head>
<body>
<div class="pagewrap">
    <div class="website-modify"></div>
    <div class="main">
        <div class="login-head">
            <div class="login-head-con clearfix">
                <div class="fl-left">
                    <h3><a href="/home/index/index">玩具官网</a></h3>
                </div>
                <div class="fl-right">
                    <div class="phone-title">
                        <i class="ico ico-phone"></i>
                        咨询电话
                        <div class="phone-num">00000000000</div>
                    </div>
                </div>
            </div>
        </div>
        <div class="login-page jtgl-login">
            <div class="login-block">
                <span class="jtgl-bg"></span>
                <div class="login-pop">
                    <h3 class="platform-name">用户注册</h3>
                    <div class="login-body clearfix">
                        <div class="login-info">
                            <div class="form-list">
                                <form class="account-register-form" id="account-register-form">
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-user"></i>
                                        <input type="text" name="username" class="form-control user required" placeholder="请输入姓名" tips="请输入姓名">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-phone"></i>
                                        <input type="text" name="mobile" class="form-control user required" placeholder="请输入手机号" tips="请输入手机号">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-password"></i>
                                        <input type="password" name="password" class="form-control password required" placeholder="密码" tips="请输入密码">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-password"></i>
                                        <input type="password" name="rpassword" class="form-control password required" placeholder="确认密码" tips="请填写确认密码">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-email"></i>
                                        <input type="email" name="email" class="form-control email required" placeholder="请输入邮箱" tips="请输入邮箱">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <div class="code-img">
                                            <img src="/cpacha/generate_cpacha?vl=4&fs=25&w=128&h=40&method=home_register_img_code" class="pull-right" id="captcha" style="cursor: pointer;" onclick="this.src=this.src+'&d='+Math.random();" title="点击刷新" alt="captcha">
                                        </div>
                                        <div class="proving-code">
                                            <i class="ico ico-code"></i>
                                            <input type="text" class="form-control
                                                    code required" placeholder="验证码" tips="请输入验证码" name="code">
                                        </div>
                                    </div>
                                </div>
                                </form>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <a class="btn btn-blue" href="javascript:void(0);" id="register-btn-form">注 册</a>
                                    </div>
                                    <div class="ele-wrap" style="margin-top: 20px;">
                                        <a class="btn btn-blue" href="javascript:void(0);" id="login-btn">登 录</a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="foot-record">
            Copyright © 20XX-20XX   版权所有
            <a class="record-num" target="_blank" href="http://www.yuanlrc.com">
                <img src="/home/images/icp.png"/>
                <span>鄂ICP备18000674号</span>
            </a>
            <a class="record-num" target="_blank" href="http://www.yuanlrc.com">
                <img src="/home/images/record_img.jpg"/>
                <span>鄂公网安备 42018502000754号</span>
            </a>
        </div>
    </div>
</div>
</body>
</html>
<#include  "../common/login-js.ftl"/>
