<!DOCTYPE html>
<html lang="zh-CN">

<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <title>玩具企业【官网】</title>
    <meta name="keywords" content="#">
    <meta name="description" content="#">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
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
</style>
<#include "../common/header.ftl"/>
<div id="banner" class="fullSlide">
    <div class="bd">
        <ul>
            <li style="background:url(/home/images/20160421111412.png) no-repeat center">
                <a href="#"></a>
            </li>
            <li style="background-image: url(/home/images/20170223163537.jpg); display: none; background-position: 50% 50%; background-repeat: no-repeat no-repeat; ">
                <a href="#"></a>
            </li>
            <li style="background-image: url(/home/images/20170802091435.jpg); display: none; background-position: 50% 50%; background-repeat: no-repeat no-repeat; ">
                <a href="#"></a>
            </li>
        </ul>
    </div>
    <div class="hd">
        <ul>
            <li class="on">1</li>
            <li>2</li>
            <li>3</li>
        </ul>
    </div>
</div>
<div class="c"></div>
<div class="m-ipro wow fadeInUp animated">
    <div class="ipro-wp wow fadeInUp animated">
        <div id="scroll-list" style="padding-left:50px;">
            <a href="javascript:;" class="prev pr"><img src="/home/images/prev.png"></a>
            <a href="javascript:;" class="next pr"><img src="/home/images/next.png"></a>
            <div class="tempWrap">
                <ul class="ul-pics fix pr MENU"
                    style="width: 3456px; position: relative; overflow: hidden; padding: 0px; margin: 0px; left: -1152px; ">
                    <#list productList as product>
                        <li style="float: left; width: 356px; ">
                            <a href="/home/product/detail?id=${product.id}" class="img"><img src="/photo/view?filename=${product.pic!""}" style="height: 280px;width: 348px;" alt=""></a>
                            <div class="aico">
                                <p>
                                    <a href="/home/product/detail?id=${product.id}" class="i-lk"></a>
                                    <a href="/home/product/detail?id=${product.id}" class="i-zo"></a>
                                </p>
                            </div>
                        </li>
                    </#list>
                </ul>
            </div>
        </div>
    </div>
</div>
<div class="h20"></div>
<div class="wp fix">
    <div class="col-1 l">
        <div class="g-tit wow fadeInUp animated">
            <strong>产品浏览量排行</strong>
        </div>
        <div class="i-slide-txt wow fadeInUp animated">
            <div class="bd">
                <div class="tempWrap">
                    <ul class="ul-imgtxt"
                        style="height: 1728px; position: relative; padding: 0px; margin: 0px; top: -576px; ">
                        <#list productsViewList as viewProduct>
                            <li style="height: 75px; ">
                                <a href="/home/product/detail?id=${viewProduct.id}"><img src="/photo/view?filename=${viewProduct.pic!""}" alt="" style="width:78px; height:55px;"></a>
                                <h5><a href="/home/product/detail?id=${viewProduct.id}" style="color: blue;">${viewProduct.name!""}</a></h5>
                                <p></p>
                            </li>
                        </#list>

                    </ul>
                </div>
            </div>
            <div class="h"></div>
            <p class="imgtxt-a">
                <a href="javascript:;" class="prev imgtxt-s"></a>
                <a href="javascript:;" class="next imgtxt-x"></a>
            </p>
        </div>
    </div>
    <div class="col-2 l">
        <div class="g-tit wow fadeInUp animated">
            <strong>新闻中心</strong>
        </div>
        <ul class="ul-news wow fadeInUp animated">
            <#list newsList as news>
            <li>
                <span style="width:45px; padding-left:0px; text-align:center">
                    <strong>${news.createTime?substring(8,9)}</strong>
                    <em>${news.createTime?substring(0,7)}</em>
                </span>
                <h5><a href="/home/news/details?id=${news.id}">${news.headline?substring(0,5)}...</a></h5>
                <p>${news.content?substring(0,20)}..</p>
            </li>
            </#list>
        </ul>
    </div>
    <div class="col-3 r">
        <div class="g-tit wow fadeInUp animated">
            <strong>关于公司</strong>
        </div>
        <div class="m-about wow fadeInUp animated">
            <p>${companyIntroduce.content?substring(0,50)}...</p>
            <a href="/home/company/list">Read More</a>
        </div>
        <div class="h20"></div>

    </div>
</div>
	  <#include "../common/footer-js.ftl"/>
	<#include  "../common/footer.ftl"/>
</body>

</html>