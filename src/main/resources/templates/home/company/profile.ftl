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

<!-- 头部end -->
<div class="cont-ban jg-ban1"></div>
<div class="wp">
    <#list companiesProfileList as companyProfile>


    <div class="lm-tit01 wow fadeInUp">
        <h3>${companyProfile.caption!""}</h3>
        <p>—${companyProfile.secondaryTitle!""}—</p>
    </div>
    <div class="lm-txtimg">
        <div class="txt1 l wow fadeInLeft">
            <h3 class="lm-tit02">${companyProfile.contentTitle!""}</h3>
            <p>
                ${companyProfile.content!""}
            </p>
        </div>
        <div class="img-l wow fadeInRight"><img src="/photo/view?filename=${companyProfile.pic}" height="373" width="611" alt=""></div>
    </div>
    <div class="c"></div>
    </#list>
    <div class="lm-txtimg">
        <div class="txt2 wow fadeInUp">
            <p>
                品牌战略是以塑造行业强势品牌为核心目标的企业发展战略，乐高以十余年的发展经验总结出品牌建设必须提升到企业经营战略的高度，对企业的现在与未来的属性、结构、范围、内容、愿景与管理机制等问题做出明确规划。<br> 某某的品牌战略以市场发展为核心，从产品、服务、品牌、传播四个层面全方位的构建品牌核心竞争力，不断提高品牌的附加值，为企业与品牌发展奠定坚实的市场基础。
            </p>
        </div>
        <div class="imgtxt-roll">
            <ul>
                <li class="wow fadeInUp" data-wow-delay="0s">
                    <div class="item">
                        <em class="border-white"></em>
                        <a class="btn"></a>
                        <img src="/photo/view?filename=20201106/20151230155740gjzz.jpg" alt="">
                        <p class="p1">
                            产品层面 <span>PRODUCT LEVEL</span>
                        </p>
                        <p class="p2" style="font-size:13px; margin-left:10px;  ">
                            -产品线规划与定位<br> -合理的成本与制造工艺
                            <br> -标准化与模块化
                            <br>
                        </p>
                    </div>
                </li>
                <li class="wow fadeInUp" data-wow-delay="0.2s">
                    <div class="item">
                        <em class="border-white"></em>
                        <a class="btn"></a>
                        <img src="/photo/view?filename=20201106/20151230155936tefs.jpg" alt="">
                        <p class="p1">
                            服务层面 <span>SERVICE LEVEL</span>
                        </p>
                        <p class="p2" style="font-size:13px; margin-left:10px;  ">
                            -用户研究与消费者调查<br> -市场营销团队建设指导
                            <br> -360销售服务理念
                            <br>
                        </p>
                    </div>
                </li>
                <li class="wow fadeInUp" data-wow-delay="0s">
                    <div class="item">
                        <em class="border-white"></em>
                        <a class="btn"></a>
                        <img src="/photo/view?filename=20201106/20151230155943agng.jpg" alt="">
                        <p class="p1">
                            品牌层面 <span>BRAND LEVEL</span>
                        </p>
                        <p class="p2" style="font-size:13px; margin-left:10px;  ">
                            -品牌识别性研究<br> -品牌核心价值观
                            <br> -品牌与市场有效对话
                            <br>
                        </p>
                    </div>
                </li>
                <li class="wow fadeInUp" data-wow-delay="0.4s">
                    <div class="item">
                        <em class="border-white"></em>
                        <a class="btn"></a>
                        <img src="/photo/view?filename=20201106/20151230155949badw.jpg" alt="">
                        <p class="p1">
                            传播层面 <span>SPREAD LEVEL</span>
                        </p>
                        <p class="p2" style="font-size:13px; margin-left:10px;  ">
                            -产品展示与店面终端设计<br> -媒体发布与平台推广
                            <br> -行业展会塑造强势品牌
                            <br>
                        </p>
                    </div>
                </li>
            </ul>
        </div>
    </div>

</div>

	  <#include "../common/footer-js.ftl"/>
	<#include  "../common/footer.ftl"/>
</body>

</html>