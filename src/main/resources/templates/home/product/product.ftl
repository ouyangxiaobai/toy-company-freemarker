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
    <script type="text/javascript" src="/admin/layui/layui.all.js"></script>
    <script type="text/javascript" src="/admin/layui/layui.js"></script>
    <script type="text/javascript" src="/admin/js/jquery.min.js"></script>

</head> <#include "../common/common.ftl"/>

<body class="white" style="">

<style>
    #top div {
        height: 43px;
        line-height: 43px;
        margin: 0 auto;
        width: 1120px;
    }
</style>


<!-- 头部  -->
<#include "../common/header.ftl"/>
<!-- 头部end -->


<div class="jg-ban9"></div>
<div class="f0f0 fix">
    <div class="wp">
        <div class="jz-t2">产品中心</div>
        <ul class="ul-pic ul-pic-a1">
        <#if pageBean.content?size gt 0>
            <#list pageBean.content as product>
            <li class="">
                <a href="/home/product/detail?id=${product.id}">
                    <img src="/photo/view?filename=${product.pic}">
                    <div class="jz-txt">
                        <em> </em>
                        <p>${product.name}</p>
                        <span>查看详情</span>
                    </div>
                </a>
            </li>
            </#list>
        <#else>
            <tr align="center">
                <td colspan="9">这里空空如也！</td>
            </tr>
        </#if>
    </div>

    <div class="layui-row"   >
        <div id="demo11" style="text-align: center">
        </div>
    </div>
</div>


<div class="c"></div>
<div>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <style>
        .layui-laypage a, .layui-laypage span{
            padding: 1px 20px;
            height: 40px;
            line-height: 40px;
            font-size: 24px"
        }
        .mod-page {
            padding: 20px 0;
            text-align: center;
            height: 24px;
            zoom: normal;
            font-size: 0
        }

        .mod-page a,
        .mod-page span {
            font-size: 12px;
            margin: 0 2px;
            vertical-align: middle;
            border-radius: 2px
        }

        .mod-page a {
            display: inline-block;
            padding: 0 14px;
            height: 30px;
            line-height: 30px;
            background: #fff;
            border: 1px solid #e3e3e3;
            text-align: center
        }

        .mod-page a.a1 {
            background: url(/Myapp/Common/images/titleBg001.png) 0 -60px no-repeat;
            width: 56px
        }

        .mod-page a:hover {
            background: #f1f1f1;
            color: #000;
            text-decoration: none
        }

        .mod-page .current {
            display: inline-block;
            padding: 0 14px;
            height: 30px;
            line-height: 30px;
            background: #288ce6;
            color: #fff;
            text-align: center
        }

        .mod-page .noPage {
            display: inline-block;
            width: 56px;
            height: 22px;
            line-height: 22px;
            background: url(/Myapp/Common/images/images/titleBg001.png) 0 -60px repeat-x;
            border: 1px solid #e3e3e3;
            text-align: center;
            color: #a4a4a4
        }
    </style>

    <div class="comdiv mod-page">

    </div>

</div>
<!-- <div class="txt-loading">loading...</div>-->



<#include "../common/footer-js.ftl"/>
<#include  "../common/footer.ftl"/>


</body>

<script>
    layui.use('laypage',function()
    {
        laypage = layui.laypage;

        //完整功能
        laypage.render({
            elem: 'demo11'
            ,count: ${pageBean.total}
            ,curr:${pageBean.currentPage}
            ,limit:${pageBean.getPageSize()}
            ,layout: ['count', 'prev', 'page', 'next']
            ,jump: function(obj, first){
                if(!first)
                {
                    location.href = "product?currentPage="+obj.curr;
                }
            }
        });
    });
</script>
</html>