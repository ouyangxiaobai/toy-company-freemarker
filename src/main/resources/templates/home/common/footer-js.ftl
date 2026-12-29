<script type="text/javascript" src="/home/js/jquery.js"></script>
<script type="text/javascript" src="/home/js/wow.min.js"></script>
<script type="text/javascript" src="/home/js/lib.js"></script>
<script type="text/javascript" src="/home/js/jquery.SuperSlide.js"></script>
<script type="text/javascript" src="/admin/js/bootstrap.min.js"></script>
 <script type="text/javascript" src="/admin/layui/layui.all.js"></script>
 <script type="text/javascript" src="/admin/layui/layui.js"></script>
<script type="text/javascript">
    jQuery("#scroll-list").slide({
        mainCell: "ul",
        effect: "leftLoop",
        autoPlay: false,
        vis: 3,
        scroll: 1,
        trigger: "click"
    });
    jQuery(".i-slide-txt").slide({
        mainCell: ".bd ul",
        effect: "topLoop",
        autoPlay: false,
        vis: 3,
        scroll: 1,
        trigger: "click"
    });
    jQuery(".fullSlide").slide({
        titCell: ".hd ul",
        mainCell: ".bd ul",
        effect: "fade",
        autoPlay: false,
        autoPage: true,
        trigger: "click"
    });

    //登录
    function login(){
        window.location.href="/home/index/login";
    }
    //注册
    function register(){
        window.location.href="/home/index/register";
    }

    //注销
    function accountLogout(){
        window.location.href="/home/index/log" +
                "out";
    }
</script>