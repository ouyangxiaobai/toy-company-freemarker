<script type="text/javascript" src="/home/js/jQuery.js"></script>
    <script type="text/javascript" src="/home/js/basic.js"></script>
<!--对话框-->
<script src="/admin/js/jconfirm/jquery-confirm.min.js"></script>
<script src="/home/js/common.js"></script>
<script type="text/javascript" src="/home/layer/layer.js" ></script>
<script>
    $(function () {
        // 获取焦点
        $('.login-info .li .form-control').on('focus', function () {
            $(this).closest('.li').addClass('focus');
            $(this).closest('.li').siblings().removeClass('focus');
        });
        $('.login-info .li .form-control').on('blur', function () {
            $(this).closest('.li').removeClass('focus');
        });
        // 计算高度
        function height() {
            var winH = $(window).height() - 35;
            if (winH < 680){
                var conH = 680 - $('.foot-record').outerHeight() - $('.login-head').outerHeight();
                $('.jtgl-login').css({'height':conH+'px'});
            } else {
                var conH = winH - $('.foot-record').outerHeight() - $('.login-head').outerHeight();
                $('.jtgl-login').css({'height':conH+'px'});
            }
            var bgH = conH+40;
            var bgW = 993/737*bgH;
            console.log(bgH)
            $('.jtgl-bg').css({
                'height': bgH+'px',
                'width': bgW+'px'
            });
        }
        height();
        $(window).on('resize', height);

        $("#login-btn").click(function(){
            window.location.href="/home/index/login";
        });
        $("#register-btn").click(function() {
            window.location.href = "/home/index/register";
        });


        //注册按钮点击
        $("#register-btn-form").click(function(){
          if(!checkForm("account-register-form")){
                return;
            }
            //密码和重复密码
          var password= $("input[name='password']").val();
           var rpassword= $("input[name='rpassword']").val();
           if(password!=rpassword){
               layer.msg("两次密码不一致!", {icon: 5});
               return;
           }
            //邮箱验证
            var reg_email = /^\w+([-+.]\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/;
             if(!reg_email.test($("input[name='email']").val())){
                 layer.msg("请输入正确的邮箱地址!", {icon: 5});
              return;
            }

            //手机号验证
            var phone = /^(13[0-9]|14[5|7]|15[0|1|2|3|4|5|6|7|8|9]|18[0|1|2|3|5|6|7|8|9])\d{8}$/;
           var mobile=$("input[name='mobile']").val();
           if(!phone.test(mobile)){
               layer.msg("请输入正确的手机号!", {icon: 5});
               return;
           }
           var data=$("#account-register-form").serialize();
            ajaxRequest("/home/index/register","post",data,function(){
                layer.msg("注册成功!", {icon: 5});
               window.location.href="/home/index/login";
            });
        });


    });
</script>