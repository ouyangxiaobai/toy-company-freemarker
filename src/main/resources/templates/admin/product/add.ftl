<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|用户管理-添加用户</title>
<#include "../common/header.ftl"/>

</head>

<body>
<div class="lyear-layout-web">
    <div class="lyear-layout-container">
        <!--左侧导航-->
        <aside class="lyear-layout-sidebar">

            <!-- logo -->
            <div id="logo" class="sidebar-header">
                <a href="index.html"><img src="/admin/images/logo-sidebar.png" title="${siteName!""}"
                                          alt="${siteName!""}"/></a>
            </div>
            <div class="lyear-layout-sidebar-scroll">
        <#include "../common/left-menu.ftl"/>
            </div>

        </aside>
        <!--End 左侧导航-->
    
    <#include "../common/header-menu.ftl"/>

        <!--页面主要内容-->
        <main class="lyear-layout-content">

            <div class="container-fluid">

                <div class="row">
                    <div class="col-lg-12">
                        <div class="card">
                            <div class="card-header"><h4>添加产品</h4></div>
                            <div class="card-body">
                                <form action="add" id="product-add-form" method="post" class="row">

                                    <div class="form-group col-md-12">
                                        <label>产品图片封面上传</label>
                                        <div class="form-controls">
                                            <ul class="list-inline clearfix lyear-uploads-pic">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <figure>
                                                        <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                                                    </figure>
                                                </li>
                                                <input type="hidden" name="pic" id="pic">
                                                <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','pic')">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <a class="pic-add" id="add-pic-btn" href="javascript:void(0)" title="点击上传"></a>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">产品类别</span>
                                        <select name="type" class="form-control" id="type">
                                        <#list values as value>
                                            <option value="${value.getCode()}">${value.getName()}</option>
                                        </#list>
                                        </select>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">产品编号</span>
                                        <input type="text" class="form-control required" id="num" name="num" value=""
                                               onblur="checkNum()" placeholder="请输入产品编号" tips="请填写产品编号"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">产品名称</span>
                                        <input type="text" class="form-control required" id="name" name="name" value=""
                                               placeholder="请输入产品名" tips="请填写产品名"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">产品品牌</span>
                                        <input type="text" class="form-control required" id="brand" name="brand" value=""
                                               placeholder="请输入产品品牌" tips="请填写产品品牌"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">是否展示在首页</span>
                                        <select name="state" class="form-control" id="state">
                                            <option value="0">不展示</option>
                                            <option value="1">展示</option>
                                        </select>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">产品介绍</span>
                                        <textarea style="width:700px;height:250px" id="introduce" name="introduce"></textarea>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">生产地址</span>
                                        <input type="tel" class="form-control" id="address" name="address" value=""/>
                                    </div>

                                    <div class="form-group col-md-12">
                                        <button type="button" class="btn btn-primary ajax-post"
                                                id="add-form-submit-btn">确 定
                                        </button>
                                        <button type="button" class="btn btn-default"
                                                onclick="javascript:history.back(-1);return false;">返 回
                                        </button>
                                    </div>
                                </form>

                            </div>
                        </div>
                    </div>

                </div>

            </div>

        </main>
        <!--End 页面主要内容-->
    </div>
</div>
<#include "../common/footer.ftl"/>
<script type="text/javascript" src="/admin/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<#--富文本编辑器-->
<link href="/admin/js/kindeditor/themes/default/default.css" type="text/css" rel="stylesheet">
<script type="text/javascript" charset="utf-8" src="/admin/js/kindeditor/kindeditor-all-min.js"></script>

<script type="text/javascript">

    function checkNum(){
        var num = document.getElementById('num').value;
        var reg = /^([A-Z]|[a-z]|[\d])*$/;
        if(!(reg.test(num))){
            alert("编号只能是英文或数字！");
            $("#num").focus();
            return;
        }
    }


    $(document).ready(function () {


        KindEditor.ready(function(K) {
            K.create('#introduce', {
                uploadJson : '/admin/product/uploadFile',
                filePostName: 'imgFile',
                allowFileManager : true,
                allowImageUpload:true,
                items:['fontname', 'fontsize', 'forecolor', 'hilitecolor', 'bold',
                    'italic', 'underline', 'removeformat', 'justifyleft', 'justifycenter', 'justifyright',
                    'insertorderedlist', 'insertunorderedlist', 'emoticons', 'image', 'insertfile'
                ],
                afterBlur: function(){this.sync();},
                allowImageRemote: false,
                afterUpload : function(url, data, name) { //上传文件后执行的回调函数，必须为3个参数
                    if(name=="image" || name=="multiimage"){ //单个和批量上传图片时
                        var img = new Image();
                        img.src = url;
                        img.onload = function(){ }
                    }
                }
            });
        });

        //提交按钮监听事件
        $("#add-form-submit-btn").click(function () {
            if (!checkForm("product-add-form")) {
                return;
            }
            var data = $("#product-add-form").serialize();
            $.ajax({
                url: 'add',
                type: 'POST',
                data: data,
                dataType: 'json',
                success: function (data) {
                    if (data.code == 0) {
                        showSuccessMsg('产品添加成功!', function () {
                            window.location.href = 'list';
                        })
                    } else {
                        showErrorMsg(data.msg);
                    }
                },
                error: function (data) {
                    alert('网络错误!');
                }
            });
        });
        //监听上传图片按钮
        $("#add-pic-btn").click(function () {
            $("#select-file").click();
        });
    });

</script>
</body>
</html>