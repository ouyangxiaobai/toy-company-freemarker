<!DOCTYPE html>
<html lang="zh-CN">

<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <title>玩具企业【官网】</title>
    <meta name="keywords" content="#">
    <meta name="description" content="#">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <link rel="stylesheet" type="text/css" href="/admin/layui/css/layui.css">
    <link rel="stylesheet" type="text/css" href="/admin/css/main.css">
    <link rel="stylesheet" href="/admin/css/style.css">
    <link rel="stylesheet" href="/home/css/product/style.css">
    <link rel="stylesheet" href="/home/css/product/sell.css">
    <link rel="stylesheet" href="/home/css/product/inquiry.css">

    <script type="text/javascript" src="/admin/layui/layui.all.js"></script>
    <script type="text/javascript" src="/admin/layui/layui.js"></script>
    <script type="text/javascript" src="/admin/js/jquery.min.js"></script>

 <#include "../common/common.ftl"/>
</head>

<body class="white" style="">

<style>
    #top div {
        height: 43px;
        line-height: 43px;
        margin: 0 auto;
        width: 1120px;
    }

    #introduce img
    {
        display: block;
        width: 100%;
        height: 500px;
        object-fit: cover;
    }

    #introduce
    {
        width: 550px;
        font-size: 1.4em;
        font-family: "黑体";
    }
</style>

<#include "../common/header.ftl"/>

<div class="jg-ban9"></div>
<div class="m">
    <div class="m2l" style="width: 1040px;">
        <div class="b20 bd-t"></div>
        <h1 class="sell-title" id="title">${product.name}</h1>
            <table width="100%">
                <tbody>
                <tr>
                    <td width="468" valign="top">
                        <div id="mid_pos"></div>
                        <div id="mid_div">
                            <img src="/photo/view?filename=${product.pic}" width="438" height="350" id="mid_pic"/>
                        </div>
                    </td>
                    <td valign="top">
                        <div class="sell-price">
                            <table width="100%" cellpadding="5" cellspacing="5">
                                <tbody>
                                <tr>
                                    <td width="80" class="f_g">报价</td>
                                    <td class="f_b f_orange" align="left"><span class="px20">面议</span></td>
                                </tr>
                                <tr>
                                    <td class="f_g">起订量</td>
                                    <td class="" align="left">请咨询</td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                        <div class="sell-info">
                            <table width="100%" cellpadding="5" cellspacing="5">
                                <tbody>
                                <tr>
                                    <td width="80" class="f_g">编号</td>
                                    <td>${product.num}</td>
                                </tr>
                                <tr>
                                    <td class="f_g">品牌</td>
                                    <td>${product.brand}</td>
                                </tr>
                                <tr>
                                    <td class="f_g">地区</td>
                                    <td>${product.address}</td>
                                </tr>
                                <tr>
                                    <td class="f_g">供货总量</td>
                                    <td class="f_b f_orange">大量</td>
                                </tr>
                                <tr>
                                    <td class="f_g">发货期限</td>
                                    <td>自买家付款之日起 <span class="f_b f_orange">3</span>天内发货</td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                    </td>
                </tr>
                </tbody>
            </table>
    </div>
    <br class="c_b">
</div>
<div class="m-news-di">
    <div class="wp">
        <div class="m">
            <div class="head-txt"><strong>详细说明</strong></div>
            <div class="content c_b" id="content"><p>
                <p> <div style="display: inline-block" id="introduce">&nbsp;&nbsp;&nbsp;&nbsp;${product.introduce}</div> </p>
                <p>&nbsp;</p></div>
        </div>
        <div class="news-more">
            <a href="javascript:void(0);" onClick="javascript:history.go(-1);">更多</a>
        </div>
    </div>
</div>
<div class="h"></div>



<#include "../common/footer-js.ftl"/>
<#include  "../common/footer.ftl"/>
</body>

</html>