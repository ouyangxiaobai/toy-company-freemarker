<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <title>${homeTitle!"玩具企业官网【官网】"}</title>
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

    .news-p img {
        width: 800px;
    }
</style>
<#include "../common/header.ftl"/>
<!-- 新闻详情-->
<div class="cont-ban jg-ban9"></div>
<div class="m-news-di">
    <div class="wp">
        <div class="news-tit">
            <h3>${news.headline}</h3>
            <em>时间：${news.createTime}</em>
        </div>
        <div class="news-p">
        ${news.content}
        </div>
        <div class="news-n">
            <#if prevNews??>
         <a href="/home/news/details?id=${prevNews.id}" class="last">
             上一篇：${prevNews.headline?substring(0,5)}
         </a>
            <#else>
                <a href="#" class="last">
                    上一篇：无
                </a>
            </#if>
            <br/>

            <#if nextNews??>
            <a class="next" href="/home/news/details?id=${nextNews.id}">
                下一篇：${nextNews.headline?substring(0,5)}
            </a>
            <#else>
             <a class="next" href="#">
                 下一篇：无
             </a>
            </#if>
            <br/>

        </div>
        <div class="news-more">
            <a href="javascript:void(0);" onClick="javascript:history.go(-1);">更多</a>
        </div>
    </div>
</div>
<div class="h"></div>
<!-- 新闻详情end-->
  <#include "../common/footer-js.ftl"/>
	<#include  "../common/footer.ftl"/>
</body>

</html>