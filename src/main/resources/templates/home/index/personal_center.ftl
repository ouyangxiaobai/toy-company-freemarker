<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <link rel="stylesheet" href="/home/css/basic.css">
    <link rel="stylesheet" href="/home/css/login.css">
    <script type="text/javascript" src="/home/js/jQuery.js"></script>
    <script type="text/javascript" src="/home/js/basic.js"></script>
        <#include "../../admin/common/header.ftl"/>
    <title>个人中心</title>
</head>
<body>
<div class="pagewrap">
    <div class="website-modify"></div>
    <div class="main" id="screen">
        <div class="login-page jkgl-login">
            <div class="bottom-bg">
                <img src="/home/images/jkgl_login/bottom_bg.png">

            </div>
            <div class="yun-img">
                <div class="yun-list">
                    <div class="yun">
                        <i class="ico ico-yun1"></i>
                        <i class="ico ico-yun2"></i>
                        <i class="ico ico-yun3"></i>
                        <i class="ico ico-yun4"></i>
                        <i class="ico ico-yun5"></i>
                        <!-- <i class="ico ico-yun6"></i> -->
                    </div>
                    <div class="yun">
                        <!-- <i class="ico ico-yun1"></i> -->
                        <i class="ico ico-yun2"></i>
                        <i class="ico ico-yun3"></i>
                        <i class="ico ico-yun4"></i>
                        <i class="ico ico-yun5"></i>
                        <i class="ico ico-yun6"></i>
                    </div>
                </div>
            </div>
            <div class="login-block">
                <div class="login-pop">
                    <h3 class="platform-name">
                        <i class="ico ico-logo"></i>
                        个人中心
                    </h3>
                    <div class="login-body clearfix">
                        <div class="login-info">
                            <div class="form-error" style="display: none;">
                                <div class="msg-error">
                                    <i class="btn btn-error"></i>
                                    用户名或密码错误
                                </div>
                            </div>
                            <div class="form-list">
                                <form class="account-register-form" id="account-personal-form">
                                    <input type="hidden" name="id" value="${loginAccount.id}"/>
                                    <input type="hidden" name="headPic" id="headPic" value="${loginAccount.headPic!""}" />
                                    <div class="li">
                                        <div class="ele-wrap">
                                            <i class="ico ico-user"></i>
                                            <input type="text" name="username" class="form-control user required"
                                                   placeholder="请输入姓名" tips="请输入姓名" value="${loginAccount.username!""}">
                                        </div>
                                    </div>
                                    <div class="li">
                                        <div class="ele-wrap">
                                            <i class="ico ico-password"></i>
                                            <input type="password" name="password"
                                                   class="form-control password required" placeholder="密码" tips="请输入密码"
                                                   value="${loginAccount.password!""}">
                                        </div>
                                    </div>
                                    <div class="li">
                                        <div class="ele-wrap">
                                            <i class="ico ico-email"></i>
                                            <input type="email" name="email" class="form-control email required"
                                                   placeholder="请输入邮箱" tips="请输入邮箱" value="${loginAccount.email!""}">
                                        </div>
                                    </div>
                                    <div class="example-box" style="text-align: center;">
                                        <label class="lyear-radio radio-inline radio-primary">
                                            <input type="radio" name="sex" value="1"
                                                   <#if loginAccount.sex==1>checked</#if>><span>男</span>
                                        </label>
                                        <label class="lyear-radio radio-inline radio-primary">
                                            <input type="radio" name="sex" value="2"
                                                   <#if loginAccount.sex==2>checked</#if>><span>女</span>
                                        </label>
                                        <label class="lyear-radio radio-inline radio-primary">
                                            <input type="radio" name="sex" value="0"
                                                   <#if loginAccount.sex==0>checked</#if>><span>未知</span>
                                        </label>
                                    </div>
                                    <div class="li" style="margin-top: 20px;">
                                        <div class="ele-wrap">
                                            <a class="btn btn-blue" id="personal-submint-btn" href="javascript:;" style="margin-bottom: 15px;">修 改</a>
                                            <a href="/home/index/index" >前往首页</a>

                                        </div>
                                    </div>
                                </form>
                            </div>
                        </div>
                        <div class="login-right">
                            <div class="login-ewm">
                                <div class="ewm-img">
                                    <#if loginAccount.headPic??>
                                        <#if loginAccount.headPic?length gt 0>
                                            <img src="/photo/view?filename=${loginAccount.headPic}" id="show-picture-img">
                                        <#else>
                                             <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                                        </#if>
                                    <#else>
                                        <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                                    </#if>
                                </div>
                                <span class="ewm-txt">
                                    <a href="#" class="personal-pic">点击更换头像</a>
                                </span>
                                <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','headPic')">
                            </div>
                        </div>
                    </div>
                    <div class="record-block">
                        <div class="badge-bloak">

                        </div>
                    </div>
                </div>
            </div>
        </div>

    </div>
</div>

</body>
</html>
<script type="text/javascript" src="/home/js/jQuery.js"></script>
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
        // 左右高度计算
        var infoH = $('.login-info').outerHeight();
        $('.login-right').height(infoH + 'px');
        // 徽章
        $('.badge-cell .ico-badge').hover(function () {
            var badgConH = $('.login-body').outerHeight() - 25;
            $('.badg-con, .badg-details').css('height', badgConH + 'px');
            var index = $(this).index();
            var icoBadg = $(this).closest('.ico-badge');
            var arrowLeft = $('.badge-cell .ico-badge:eq(' + index + ')').position().left + $('.badge-cell .ico-badge:eq(' + index + ')').width() / 2 + 5;
            $(this).closest('.badge-bloak').find('.badg-con .ico-arrow').css('left', arrowLeft + 'px');
            icoBadg.find('.badg-con').show();
            icoBadg.siblings().find('.badg-con').hide();
        }, function () {
            $('.badg-con').hide();
        });

        //监听上传图片按钮
        $(".personal-pic").click(function () {
           $("#select-file").click();
        });


        //提交按钮监听事件
        $("#personal-submint-btn").click(function(){
            if(!checkForm("account-personal-form")){
                return;
            }
            //邮箱验证
            var reg_email = /^\w+([-+.]\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/;
            if(!reg_email.test($("input[name='email']").val())){
                layer.msg("请输入正确的邮箱地址!", {icon: 5});
                return;
            }
            var data = $("#account-personal-form").serialize();
           $.ajax({
                url:'editPersonal',
                type:'POST',
                data:data,
                dataType:'json',
                success:function(data){
                    if(data.code == 0){
                        showSuccessMsg('修改信息成功!',function(){
                            window.location.href = '/home/index/index';
                        })
                    }else{
                        showErrorMsg(data.msg);
                    }
                },
                error:function(data){
                    alert('网络错误!');
                }
            });
        });
    });
</script>