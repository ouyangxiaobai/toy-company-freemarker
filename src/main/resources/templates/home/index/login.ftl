<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <link rel="stylesheet" href="/admin/css/bootstrap.min.css">
    <link rel="stylesheet" href="/home/css/basic.css">
    <link rel="stylesheet" href="/home/css/login.css">

    <#include  "../common/common.ftl"/>
    <title>玩具官网</title>
    <style>
        .input-group
        {
            padding: 6px;
        }
    </style>
</head>
<body style="background:url('/admin/images/bg.jpg') no-repeat; background-size: cover;">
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
        <div class="login-page jtgl-login" >
            <div class="login-block">
                <span class="jtgl-bg"></span>
                <div class="login-pop">
                    <h3 class="platform-name">用户登录</h3>
                    <div class="login-body clearfix">
                        <div class="login-info">
                            <div class="form-error">
                                <div class="msg-error" style="display: none;">
                                    <i class="btn btn-error"></i>
                                    用户名或密码错误
                                </div>
                            </div>
                            <div class="form-list">
                                <form class="account-login-form" id="account-login-form">
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-phone"></i>
                                        <input type="text" name="mobile" class="form-control user required" id="login-mobile" placeholder="请输入手机号" tips="请输入手机号">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <i class="ico ico-password"></i>
                                        <input type="password" name="password" class="form-control password" placeholder="密码">
                                    </div>
                                </div>
                                <div class="li">
                                    <div class="ele-wrap">
                                        <div class="code-img">
                                            <img src="/cpacha/generate_cpacha?vl=4&fs=25&w=128&h=40&method=home_login_img_code" class="pull-right" id="captcha" style="cursor: pointer;" onclick="this.src=this.src+'&d='+Math.random();" title="点击刷新" alt="captcha">
                                        </div>
                                        <div class="proving-code">
                                            <input type="text" class="form-control
                                                    code" placeholder="验证码" name="code">
                                        </div>
                                    </div>
                                </div>
                                </form>

                                <div class="li">
                                    <div class="ele-wrap">
                                        <a class="btn btn-blue" href="javascript:void(0);" id="login-form-btn">登 录</a>
                                    </div>
                                    <div class="ele-wrap" style="margin-top: 20px;">
                                        <a class="btn btn-blue" href="javascript:void(0);" id="register-btn">注 册</a>
                                    </div>
                                    <div class="ele-wrap" style="margin-top: 20px;">
                                        <a class="btn btn-blue" href="javascript:dialog();" id="register-btn">忘记密码</a>
                                    </div>
                                </div>

                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="foot-record">
            Copyright © 20XX-20XX   027soft.cn 版权所有

        </div>
    </div>

    <div id="myModal" class="modal fade bs-example-modal-lg" tabindex="-1" role="dialog" aria-labelledby="myLargeModalLabel">
            <div class="modal-dialog modal-lg" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">×</span></button>
                        <h4 class="modal-title" id="myLargeModalLabel">密码修改</h4>
                    </div>
                    <div class="modal-body">
                        <form action="/home/user/edit" id="student-add-form" method="post" class="row">
                            <div class="input-group m-b-10">
                                <span class="input-group-addon">手机号:</span>
                                <input type="text" class="form-control required" id="mobile" name="mobile" value="" placeholder="请输入手机号" tips="请填写手机号"/>
                            </div>

                            <div class="input-group m-b-10">
                                <span class="input-group-addon">密码:</span>
                                <input type="password" class="form-control required" id="password" name="password" value="" placeholder="请输入密码" tips="请填写密码"/>
                            </div>

                            <div class="input-group m-b-10">
                                <span class="input-group-addon">确认密码:</span>
                                <input type="password" class="form-control required" id="password2" name="password2" value="" placeholder="请确认密码" tips="请确认密码"/>
                            </div>

                            <div class="modal-footer">
                                <button type="button" class="btn btn-default" data-dismiss="modal">关闭</button>
                                <button type="button" class="btn btn-primary" id="add-form-submit-btn" >修改</button>
                            </div>
                        </form>
                    </div>

                </div>
            </div>
        </div>
</div>
</body>
</html>
<script type="text/javascript" src="/home/js/jQuery.js"></script>
<script type="text/javascript" src="/admin/js/bootstrap.min.js"></script>


<script type="text/javascript" src="/home/js/basic.js"></script>
<!--对话框-->
<script src="/admin/js/jconfirm/jquery-confirm.min.js"></script>
<script src="/home/js/common.js"></script>
<script type="text/javascript" src="/home/layer/layer.js" ></script>
<script>
    $(function () {
        // 获取焦点
        $('.login-info .li .form-control').on('focus', function () {
            $(this).closest('.li').addClass('focus');
            $(this).closest('.li').siblings().removeClass('focus');
        });
        $('.login-info .li .form-control').on('blur', function () {
            $(this).closest('.li').removeClass('focus');
        });
        // 计算高度
        function height() {
            var winH = $(window).height() - 35;
            if (winH < 680){
                var conH = 680 - $('.foot-record').outerHeight() - $('.login-head').outerHeight();
                $('.jtgl-login').css({'height':conH+'px'});
            } else {
                var conH = winH - $('.foot-record').outerHeight() - $('.login-head').outerHeight();
                $('.jtgl-login').css({'height':conH+'px'});
            }
            var bgH = conH+40;
            var bgW = 993/737*bgH;
            console.log(bgH)
            $('.jtgl-bg').css({
                'height': bgH+'px',
                'width': bgW+'px'
            });
        }
        height();
        $(window).on('resize', height);

        $("#register-btn").click(function() {
            window.location.href = "/home/index/register";
        });

        //登录按钮点击
        $("#login-form-btn").click(function(){
            //手机号验证
            var phone = /^(13[0-9]|14[5|7]|15[0|1|2|3|4|5|6|7|8|9]|18[0|1|2|3|5|6|7|8|9])\d{8}$/;
            var mobile=$("#login-mobile").val();
            if(!phone.test(mobile)){
                layer.msg("请输入正确的手机号!", {icon: 5});
                return;
            }
            var data=$("#account-login-form").serialize();
            ajaxRequest("/home/index/login","post",data,function(){
                layer.msg("登录成功!", {icon: 1});
                window.location.href="/home/index/index";
            });

        });

    });

    function dialog() {
        $('#myModal').modal('show');
    }

    $(function()
    {
        $("#add-form-submit-btn").click(function(){
            if(!checkForm("company-add-form")){
                return;
            }

            var data = $("#student-add-form").serialize();
            $.ajax({
                url:'/home/user/edit',
                type:'POST',
                data:data,
                dataType:'json',
                success:function(data){
                    if(data.code == 0){
                        layer.msg("修改成功");
                        $('#myModal').modal('hide');
                        $("#mobile").val('');
                        $("#password").val('');
                        $("#password2").val('');
                    }else{
                        layer.msg(data.msg);
                    }
                },
                error:function(data){
                    layer.msg('网络错误!');
                }
            });
        });
    });
</script>

