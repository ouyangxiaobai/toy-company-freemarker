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

</head><#include "../common/common.ftl"/>

<body class="white" style="">
<style>
    #top div {
        height: 43px;
        line-height: 43px;
        margin: 0 auto;
        width: 1120px;
    }

    #banner
    {
        height: auto;
    }

</style>
<#include "../common/header.ftl"/>
<div id="banner" class="fullSlide">
    <div class="content whisper-content leacots-content">
        <div class="cont w1000">
            <div class="whisper-list">
                <div class="item-box">
                    <div class="review-version">
                        <div class="form-box">
                            <img class="banner-img" src="/admin/images/liuyan.jpg">
                            <div class="form">
                              <#if loginUser??>
                                <div class="layui-form-item layui-form-text">
                                    <div class="layui-input-block">
                                        <textarea name="content" id="content" placeholder="既然来了，就说几句" class="layui-textarea"></textarea>
                                    </div>
                                </div>
                                <div class="layui-form-item">
                                    <div class="layui-input-block" style="text-align: right;">
                                        <button class="layui-btn" id="form-btn-submit">确定</button>
                                    </div>
                                </div>
                              </#if>
                            </div>
                        </div>

	                    <#if pageBean.content??>
	                        <blockquote class="layui-elem-quote">
                                全部留言
                            </blockquote>
	                        <div class="list-cont">
	                        <#list pageBean.content as item>

                                <div rowid="${item.leaveWord.id}" class="cont">
                                    <div class="img">
                                        <img <#if item.leaveWord.account.headPic??>
	                                                src="/photo/view?filename=${item.leaveWord.account.headPic}"
                                        <#else>
	                                                src="/admin/images/default-head.jpg"
                                        </#if>
                                                    class="layui-nav-img" style="height: 50px; width: 50px;">
                                    </div>
                                    <div class="text">
                                        <p class="tit">
	                                            <span class="name">
                                                    ${item.leaveWord.account.username}
                                                </span>
                                            <span class="data">${item.leaveWord.createTime}</span></p>
                                        <p class="ct">
                                            ${item.leaveWord.content}
                                            <#if loginUser??>
                                                <#if item.leaveWord.account.id == loginUser.id>
                                                    <a href="javascript:removeById(${item.leaveWord.id});" style="color: red;">删除</a>
                                                </#if>
                                            </#if>
                                        </p>
                                    </div>
                                    <hr>
                                </div>
	                                <#if item.replies??>
	                                    <div class="bg-gray" rowid="${item.leaveWord.id}">
	                                        <#list item.replies as reply>
                                                <div class="cont">
                                                    <div class="img">
                                                        <img <#if reply.user??>
	                                                        src="/photo/view?filename=${reply.user.headPic}"
                                                        <#else>
	                                                        src="/admin/images/default-head.jpg"
                                                        </#if>
                                                            class="layui-nav-img" style="height: 50px; width: 50px;">
                                                    </div>
                                                    <div class="text">
                                                        <p class="tit">
                                                            <span class="name">${reply.user.username}</span>
                                                            <span class="data">${reply.createTime}</span>
                                                        </p>
                                                        <p class="ct">
                                                            ${reply.content}
                                                        </p>
                                                    </div>
                                                </div>
                                            </#list>
                                        </div>
                                    </#if>
                            </#list>
                            </div>
                        </#if>
                        <div class="layui-row">
                            <div id="demo11">

                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <div class="templates" style="display: none;">
        <div class="parent-cont">
            <div class="cont" rowid="##4">
                <div class="img">
                    <img class="layui-nav-img" src="##0" style="height: 50px; width: 50px;">
                </div>
                <div class="text">
                    <p class="tit">
	                <span class="name">
	                    ##1
	                </span>
                        <span class="data">
	                    ##2
	                </span>
                    </p>
                    <p class="ct">
                        ##3
                        <a href="javascript:removeById(##4);" style="color: red;">
                            ##5
                        </a>
                    </p>
                </div>
            </div>
            <hr>
        </div>
        <div class="bg-cont">

            <div class="cont">
                <div class="img">
                    <img class="layui-nav-img" src="##0" style="height: 50px; width: 50px;">
                </div>
                <div class="text">
                    <p class="tit">
                    <span class="name">
                        ##1
                    </span>
                        <span class="data">
                        ##2
                    </span>
                    </p>
                    <p class="ct">
                        ##3
                    </p>
                </div>
            </div>
        </div>
    </div>
</div>
<#include "../common/footer-js.ftl"/>
<#include  "../common/footer.ftl"/>
</body>

<script>
    var M = {};
    M.count = ${pageBean.total};
    M.limit = ${pageBean.getPageSize()};
    M.curr = ${pageBean.currentPage};
    M.totalPage = ${pageBean.totalPage};

    function initPage()
    {
        layui.use('laypage',function()
        {
            laypage = layui.laypage;

            //完整功能
            laypage.render({
                elem: 'demo11'
                ,count: M.count,
                limit:  M.limit
                ,curr:M.curr
                ,layout: ['count', 'prev', 'page', 'next']
                ,jump: function(obj, first){
                    if(!first)
                    {
                        showData(obj.curr);
                    }
                }
            });
        });

    }

    $(document).ready(function(){
        //提交按钮监听事件
        $("#form-btn-submit").click(function(){

            var data = {};
            data.content = $("#content").val().trim();
            $.ajax({
                url:'add2',
                type:'POST',
                data:data,
                dataType:'json',
                success:function(data){
                    if(data.code == 0)
                    {
                        $("#content").val('');
                        layer.msg("添加成功",{icon:1});
                        addShow(data);
                    }else{
                        layer.msg(data.msg);
                    }
                },
                error:function(data){
                    layer.msg('网络错误!');
                }
            });
        });
        //监听上传图片按钮
        $("#add-pic-btn").click(function(){
            $("#select-file").click();
        });

        initPage();
    });

    function addShow(data)
    {
        showData(1);
    }

    function removeById(id)
    {
        layer.confirm('是否删除？', {
            btn: ['确认','取消']
        }, function(){
            deleteReq(id);
        }, function(){

        });
    }

    function deleteReq(id)
    {
        $.ajax({
            url:"delete2",
            type:'POST',
            data:{id:id},
            dataType:'json',
            success:function(data){
                if(data.code == 0){
                    layer.msg("删除成功",{icon:5});
                    if(M.count % 4 == 1 && M.curr == M.totalPage && M.curr != 1) M.curr--;
                    showData(M.curr);
                }else{
                    layer.msg(data.msg);
                }
            },
            error:function(data){
                layer.msg('网络错误!');
            }
        });
    }

    function showData(curr)
    {
        $.ajax({
            url:"list?currentPage=" + curr,
            type:'GET',
            dataType:'json',
            success:function(data){
                if(data.code == 0){
                    show(data.data);
                }else{
                    layer.msg(data.msg);
                }
            },
            error:function(data){
                layer.msg('网络错误!');
            }
        });
    }

    function show(data)
    {
        var page = data.page;
        M.count = page.total;
        M.limit = page.pageSize;
        M.curr = page.currentPage;
        M.totalPage = page.totalPage;

        initPage();

        var rows = data.content;
        var view = $(".list-cont");
        view.html('');

        for (var row of rows)
        {
            var parent = $(".parent-cont").html();
            var item = parent
                    .replace(/##0/g,row.img)
                    .replace(/##1/g,row.name)
                    .replace(/##2/g,row.data)
                    .replace(/##3/g,row.content)
                    .replace(/##4/g,row.id)
                    .replace(/##5/g,row.isDel ? "删除" : "");

            var bg_data = row.replys;

            var isFirst = true;

            for(var row2 of bg_data) {
                var bg =  "";
                if(isFirst) {
                    bg = '<div class="bg-gray" rowid="##4">' + $(".bg-cont").html();
                    isFirst = false;
                }else
                    bg = $(".bg-cont").html();

                var bg_item = bg
                        .replace(/##0/g, row2.img)
                        .replace(/##1/g, row2.name)
                        .replace(/##2/g, row2.data)
                        .replace(/##3/g, row2.content)
                        .replace(/##4/g, row.id);

                console.log(bg_item);
                item = item + bg_item;
            }
            item + "</div>";

            view.append(item);
        }
    }
</script>

</html>