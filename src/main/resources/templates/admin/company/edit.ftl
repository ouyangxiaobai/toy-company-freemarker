<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, company-scalable=no" />
<title>${siteName!""}|公司信息管理-添加公司介绍信息</title>
<#include "../common/header.ftl"/>
</head>
  
<body>
<div class="lyear-layout-web">
  <div class="lyear-layout-container">
    <!--左侧导航-->
    <aside class="lyear-layout-sidebar">
      
      <!-- logo -->
      <div id="logo" class="sidebar-header">
        <a href="index.html"><img src="/admin/images/logo-sidebar.png" title="${siteName!""}" alt="${siteName!""}" /></a>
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
              <div class="card-header"><h4>添加介绍信息</h4></div>
              <div class="card-body">
                <form action="add" id="company-add-form" method="post" class="row">
                    <input type="hidden" id="id" name="id" value="${company.id}"/>
                    <div class="form-group col-md-12">
                        <label>公司图片</label>
                        <div class="form-controls">
                            <ul class="list-inline clearfix lyear-uploads-pic">
                                <li class="col-xs-4 col-sm-3 col-md-2">
                                    <figure>
                                        <#if company.pic?length gt 0>
                                            <img src="/photo/view?filename=${company.pic}" id="show-picture-img">
                                        <#else>
                    		                <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                                        </#if>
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
                    <span class="input-group-addon">一级标题</span>
                    <input type="text" class="form-control required" id="caption" name="caption" value="${company.caption}"
                           placeholder="请输入标题" tips="请输入标题" />
                  </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">小标题</span>
                        <input type="text" class="form-control required" id="secondaryTitle" name="secondaryTitle" value="${company.secondaryTitle}"
                               placeholder="请输入标题" tips="请输入标题" />
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">内容标题</span>
                        <input type="text" class="form-control required" id="contentTitle" name="contentTitle" value="${company.contentTitle}"
                               placeholder="请输入标题" tips="请输入标题" />
                    </div>
                    <div class="form-group">
                        <label for="content">公司介绍</label>
                        <textarea class="form-control" id="content" name="content" rows="5" placeholder="请填写公司介绍，内容必须大于100">${company.content}</textarea>
                    </div>
                    <div class="form-group col-md-12">
                    <button type="button" class="btn btn-primary ajax-post" id="add-form-submit-btn">确 定</button>
                    <button type="button" class="btn btn-default" onclick="javascript:history.back(-1);return false;">返 回</button>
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


<script type="text/javascript">
$(document).ready(function(){
	//提交按钮监听事件
	$("#add-form-submit-btn").click(function(){
		if(!checkForm("company-add-form")){
			return;
		}
		var data = $("#company-add-form").serialize();
		$.ajax({
			url:'edit',
			type:'POST',
			data:data,
			dataType:'json',
			success:function(data){
				if(data.code == 0){
					showSuccessMsg('公司介绍编辑成功!',function(){
						window.location.href = 'list';
					})
				}else{
					showErrorMsg(data.msg);
				}
			},
			error:function(data){
				alert('网络错误!');
			}
		});
	});

	//监听上传图片按钮
	$("#add-pic-btn").click(function(){
		$("#select-file").click();
	});
});

</script>
</body>
</html>