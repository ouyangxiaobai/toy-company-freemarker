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
</style>
<#include "../common/header.ftl"/>
<div class="ban-news"></div>
<div class="m-news">
    <div class="wp">
        <h2 class="g-tit-j1 wow fadeInUp">Company News</h2>
        <h4 class="g-tit-j2 wow fadeInUp">─ 公司动态 ─</h4>
        <ul class="ul-news on">
            <#if pageBean.content?size gt 0>
                <#list pageBean.content as news>
                  <li>
                      <a href="/home/news/details?id=${news.id}">
                          <img src="/photo/view?filename=${news.picture}">
                      </a>
                      <p class="t1">${news.createTime}</p>
                      <p class="t2">
                          <a href="/home/news/details?id=${news.id}">${news.headline?substring(0,10)}...</a>
                      </p>
                      <p class="t3">${news.content?substring(0,20)}...</p>
                      <p class="t4">
                          <a href="/home/news/details?id=${news.id}">Read More</a>
                      </p>
                  </li>
                 </#list>
                </#if>
        </ul>
        <div class="layui-row">
            <div id="demo11" style="text-align: center;">

            </div>
        </div>
    </div>
    <div class="h20 pt20"></div>
</div>

	  <#include "../common/footer-js.ftl"/>
	<#include  "../common/footer.ftl"/>
<script type="text/javascript">
    $(function(){

        layui.use('laypage',function()
        {
            laypage = layui.laypage;
            //完整功能
            laypage.render({
                elem: 'demo11'
                ,count:${pageBean.getTotal()},
                limit:${pageBean.getPageSize()}
                ,curr:${pageBean.getCurrentPage()}
                ,layout: ['count', 'prev', 'page', 'next']
                ,jump: function(obj, first){
                    if(!first)
                    {
                        location.href = "list?currentPage="+obj.curr;
                    }
                }
            });
        });
    });

</script>
</body>

</html>