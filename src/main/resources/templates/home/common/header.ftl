<!-- 顶部 -->
<div id="top">
    <div style="">
        <p class="l">欢迎
            <#if bysj_account??>
                 <font style="color: green;font-weight: bold;">
                     ${bysj_account.username}</font>
            <#else>
            <font></font>
            </#if>
            来到玩具企业【官网】!</p>
        <p class="r">
            <#if bysj_account??>
             <span class="sp6" onclick="accountLogout()" style="cursor:pointer">注销</span>
            <#else>
               <span class="sp4" onclick="login()" style="cursor:pointer">登录</span>
            <span class="sp5" onclick="register()" style="cursor:pointer">注册</span>
            </#if>
            <span class="sp2">400-006-0009</span>
            <span class="sp3">demo@example.org</span>
        </p>
    </div>
</div>

<!-- 头部  -->
<div id="hd">
    <div class="wp pr">
        <div class="logo">
            <a href="/home/index/index"><img src="/home/images/logo.png"></a>
        </div>
        <div class="nav">
            <ul class="ul-nav">
                <li class="">
                    <a href="/home/index/index">首页</a>
                </li>
                <li class="">
                    <a href="/home/company/list">公司介绍</a>
                </li>
                <li class="">
                    <a href="/home/news/list">新闻中心</a>
                </li>
                <li class="">
                    <a href="/home/product/product">产品中心</a>
                </li>
                <li class="">
                    <a href="/home/after_sale/index">售后服务</a>
                </li>

                <li class="">
                    <a href="/home/leave_word/about">留言反馈</a>
                </li>
                <#if  bysj_account??>
                   <li class="">
                       <a href="/home/index/personal">会员中心</a>
                   </li>
                </#if>
            </ul>

        </div>
    </div>
</div>
<!-- 头部end -->