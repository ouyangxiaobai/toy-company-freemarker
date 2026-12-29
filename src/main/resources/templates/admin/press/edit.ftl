<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|新闻管理-编辑新闻</title>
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
                            <div class="card-header"><h4>编辑新闻</h4></div>
                            <div class="card-body">
                                <form action="add" id="press-edit-form" method="post" class="row">
                                    <input type="hidden" name="id" value="${press.id}">
                                    <div class="form-group col-md-12">
                                        <label>新闻图片上传</label>
                                        <div class="form-controls">
                                            <ul class="list-inline clearfix lyear-uploads-pic">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <figure>
                              <#if press.picture??>
                            <#if press.picture?length gt 0>
                    		<img src="/photo/view?filename=${press.picture}" id="show-picture-img">
                            <#else>
                    		<img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                            </#if>
                              <#else>
                             <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                              </#if>
                                                    </figure>
                                                </li>
                                                <input type="hidden" name="picture" id="picture"
                                                       value="${press.picture!""}">
                                                <input type="file" id="select-file" style="display:none;"
                                                       onchange="upload('show-picture-img','picture')">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <a class="pic-add" id="add-pic-btn" href="javascript:void(0)"
                                                       title="点击上传"></a>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">新闻标题</span>
                                        <input type="text" class="form-control required" id="headline" name="headline"
                                               value="${press.headline}" placeholder="请输入新闻名" tips="请填写新闻名"/>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">新闻内容</span>
                                        <textarea class="form-control" id="edit-content"
                                                  name="content" placeholder="请输入新闻内容" tips="请填写新闻内容">
                                        ${press.content}
                                        </textarea>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">新闻作者</span>
                                        <input type="text" class="form-control required" id="edit-author" name="author"
                                               value="${press.author}" placeholder="请输入新闻作者" tips="请填写新闻作者"/>
                                    </div>
                                    <div class="input-group">
                                        <span class="input-group-addon">是否展示：</span>
                                        <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                                            <input type="radio" name="show" value="true" <#if press.show == true>checked</#if>>
                                            <span>是</span>
                                            <label class="lyear-radio radio-inline radio-primary">
                                                <input type="radio" name="show" value="false" <#if press.show == false>checked</#if>>
                                                <span>否</span>
                                            </label>
                                    </div>

                                <div class="form-group col-md-12">
                                    <button type="button" class="btn btn-primary ajax-post"
                                            id="edit-form-submit-btn">确 定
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
    $(document).ready(function () {

        KindEditor.ready(function (K) {
            K.create('#edit-content', {
                uploadJson: '/admin/product/uploadFile',
                filePostName: 'imgFile',
                allowFileManager: true,
                allowImageUpload: true,
                width: '100%',  //编辑器的宽
                height: '460px',  //编辑器的高
                items: ['fontname', 'fontsize', 'forecolor', 'hilitecolor', 'bold',
                    'italic', 'underline', 'removeformat', 'justifyleft', 'justifycenter', 'justifyright',
                    'insertorderedlist', 'insertunorderedlist', 'emoticons', 'image', 'insertfile'
                ],
                afterBlur: function () {
                    this.sync();
                },
                allowImageRemote: false,
                afterUpload: function (url, data, name) { //上传文件后执行的回调函数，必须为3个参数
                    if (name == "image" || name == "multiimage") { //单个和批量上传图片时
                        var img = new Image();
                        img.src = url;
                        img.onload = function () {

                        }
                    }
                }
            });
        });

        //提交按钮监听事件
        $("#edit-form-submit-btn").click(function () {
            if (!checkForm("press-edit-form")) {
                return;
            }
            var headline=$("input[name='headline']").val();
            if(headline.length<=10){
                showWarningMsg("新闻标题不能少于10个文字");
                return;
            }
            var newContent=$("#edit-content").val();
            if(newContent.length<=25){
                showWarningMsg("新闻内容不能少于25个文字");
                return;
            }
            var data = $("#press-edit-form").serialize();
            $.ajax({
                url: 'edit',
                type: 'POST',
                data: data,
                dataType: 'json',
                success: function (data) {
                    if (data.code == 0) {
                        showSuccessMsg('新闻编辑成功!', function () {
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