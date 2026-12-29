package com.bysj.base.bean;
/**
 * 错误码统一处理类，所有的错误码统一定义在这里
 * @author Administrator
 *
 */
public class CodeMsg {

	private int code;//错误码

	private String msg;//错误信息

	/**
	 * 构造函数私有化即单例模式
	 *
	 * @param code
	 * @param msg
	 */
	private CodeMsg(int code, String msg) {
		this.code = code;
		this.msg = msg;
	}

	public int getCode() {
		return code;
	}


	public void setCode(int code) {
		this.code = code;
	}


	public String getMsg() {
		return msg;
	}


	public void setMsg(String msg) {
		this.msg = msg;
	}

	//通用错误码定义
	//处理成功消息码
	public static CodeMsg SUCCESS = new CodeMsg(0, "success");
	//非法数据错误码
	public static CodeMsg DATA_ERROR = new CodeMsg(-1, "非法数据！");
	public static CodeMsg CPACHA_EMPTY = new CodeMsg(-2, "验证码不能为空！");
	public static CodeMsg VALIDATE_ENTITY_ERROR = new CodeMsg(-3, "");
	public static CodeMsg SESSION_EXPIRED = new CodeMsg(-4, "会话已失效，请刷新页面重试！");
	public static CodeMsg CPACHA_ERROR = new CodeMsg(-5, "验证码错误！");
	public static CodeMsg USER_SESSION_EXPIRED = new CodeMsg(-6, "还未登录或会话失效，请重新登录！");
	public static CodeMsg UPLOAD_PHOTO_SUFFIX_ERROR = new CodeMsg(-7, "图片格式不正确！");
	public static CodeMsg UPLOAD_PHOTO_ERROR = new CodeMsg(-8, "图片上传错误！");
	public static CodeMsg SAVE_ERROR = new CodeMsg(-11, "保存失败，请联系管理员！");
	public static CodeMsg ORDER_SN_ERROR = new CodeMsg(-12, "订单编号错误！");
	public static CodeMsg PHONE_ERROR = new CodeMsg(-13, "手机号错误！");
	public static CodeMsg ORDER_AUTH_ERROR = new CodeMsg(-14, "\u8ba2\u5355\u9a8c\u8bc1\u5931\u8d25\uff0c\u8ba2\u5355\u7f16\u53f7\u6216\u624b\u673a\u53f7\u8f93\u5165\u6709\u8bef\u6216\u8005\u53ef\u80fd\u4f60\u8d2d\u4e70\u7684\u662f\u76d7\u7248\uff0c\u8bf7\u8054\u7cfb\u3010\u733f\u6765\u5165\u6b64\u3011\u5ba2\u670d\uff01");

	//后台管理类错误码
	//用户管理类错误
	public static CodeMsg ADMIN_USERNAME_EMPTY = new CodeMsg(-2000, "用户名不能为空！");
	public static CodeMsg ADMIN_PASSWORD_EMPTY = new CodeMsg(-2001, "密码不能为空！");
	public static CodeMsg ADMIN_NO_RIGHT = new CodeMsg(-2002, "您所属的角色没有该权限！");

	//登录类错误码
	public static CodeMsg ADMIN_USERNAME_NO_EXIST = new CodeMsg(-3000, "该用户名不存在！");
	public static CodeMsg ADMIN_PASSWORD_ERROR = new CodeMsg(-3001, "密码错误！");
	public static CodeMsg ADMIN_USER_UNABLE = new CodeMsg(-3002, "该用户已被冻结，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_UNABLE = new CodeMsg(-3003, "该用户所属角色状态不可用，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_AUTHORITES_EMPTY = new CodeMsg(-3004, "该用户所属角色无可用权限，请联系管理员！");

	//后台菜单管理类错误码
	public static CodeMsg ADMIN_MENU_ADD_ERROR = new CodeMsg(-4000, "菜单添加失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_EDIT_ERROR = new CodeMsg(-4001, "菜单编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_ID_EMPTY = new CodeMsg(-4002, "菜单ID不能为空！");
	public static CodeMsg ADMIN_MENU_ID_ERROR = new CodeMsg(-4003, "菜单ID错误！");
	public static CodeMsg ADMIN_MENU_DELETE_ERROR = new CodeMsg(-4004, "改菜单下有子菜单，不允许删除！");
	//后台角色管理类错误码
	public static CodeMsg ADMIN_ROLE_ADD_ERROR = new CodeMsg(-5000, "角色添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_NO_EXIST = new CodeMsg(-5001, "该角色不存在！");
	public static CodeMsg ADMIN_ROLE_EDIT_ERROR = new CodeMsg(-5002, "角色编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_DELETE_ERROR = new CodeMsg(-5003, "该角色下存在用户信息，不可删除！");
	//后台用户管理类错误码
	public static CodeMsg ADMIN_USER_ROLE_EMPTY = new CodeMsg(-6000, "请选择用户所属角色！");
	public static CodeMsg ADMIN_USERNAME_EXIST = new CodeMsg(-6001, "该用户名已存在，请换一个试试！");
	public static CodeMsg ADMIN_USE_ADD_ERROR = new CodeMsg(-6002, "用户添加失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_NO_EXIST = new CodeMsg(-6003, "用户不存在！");
	public static CodeMsg ADMIN_USE_EDIT_ERROR = new CodeMsg(-6004, "用户编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_DELETE_ERROR = new CodeMsg(-6005, "该用户存在关联数据，不允许删除！");

	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_USER_UPDATE_PWD_ERROR = new CodeMsg(-7000, "旧密码错误！");
	public static CodeMsg ADMIN_USER_UPDATE_PWD_EMPTY = new CodeMsg(-7001, "新密码不能为空！");

	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_DATABASE_BACKUP_NO_EXIST = new CodeMsg(-8000, "备份记录不存在！");

	//前台用户错误码
	public static CodeMsg HOME_REGISTER_MOBILE_ERROR=new CodeMsg(-9001,"手机号不正确！");
	public static CodeMsg HOME_REGISTER_MOBILE_EMPTY_ERROR=new CodeMsg(-9002,"手机号已被注册,请登录！");
	public static CodeMsg HOME_REGISTER_EMAIL_ERROR=new CodeMsg(-9003,"请输入正确的邮箱！");
	public static CodeMsg HOME_REGISTER_PASSWORD_ERROR=new CodeMsg(-9004,"两次的密码不一致！");
	public static CodeMsg HOME_ROLE_NOTEMPTY_ERROR=new CodeMsg(-9005,"没有该角色");
	public static CodeMsg HOME_REGISTER_ERROR=new CodeMsg(-9006,"注册失败,请联系管理员");
	public static CodeMsg HOME_ACCOUNT_ISEMP_ERROR=new CodeMsg(-9007,"未登录！");
	public static CodeMsg HOME_UPDATE_ACCOUNT_ERROR=new CodeMsg(-9008,"修改失败,请联系管理员");
	public static CodeMsg HOME_PASSWORD_ISEMP_ERROR=new CodeMsg(-9008,"密码不能为空！");

	//前台登录错误码
	public static CodeMsg HOME_LOGIN_MOBILE_ERROR=new CodeMsg(-10005,"该手机号未注册!请注册!");
	public static CodeMsg HOME_LOGIN_PASSWORD_ERROR=new CodeMsg(-10006,"密码错误！");

	//后台公司介绍管理类错误码
	public static CodeMsg ADMIN_CAPTION_EXIST = new CodeMsg(-10001, "该标题已存在，请换一个试试！");
	public static CodeMsg ADMIN_COMPANY_ADD_ERROR = new CodeMsg(-10002, "介绍信息添加失败，请联系管理员！");
	public static CodeMsg ADMIN_COMPANY_NO_EXIST = new CodeMsg(-10003, "介绍信息不存在！");
	public static CodeMsg ADMIN_COMPANY_EDIT_ERROR = new CodeMsg(-10004, "介绍信息编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_COMPANY_DELETE_ERROR = new CodeMsg(-10005, "介绍信息删除失败，请联系管理员！");


	//后台产品管理错误码
	public static CodeMsg ADMIN_PRODUCTNAME_EXIST = new CodeMsg(-19001, "该产品名已存在，请换一个试试！");
	public static CodeMsg ADMIN_PRODUCT_ADD_ERROR = new CodeMsg(-19002, "产品添加失败，请联系管理员！");
	public static CodeMsg ADMIN_PRODUCT_NO_EXIST = new CodeMsg(-19003, "产品信息不存在！");
	public static CodeMsg ADMIN_PRODUCT_EDIT_ERROR = new CodeMsg(-19004, "产品编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_PRODUCT_DELETE_ERROR = new CodeMsg(-19005, "该产品存在关联数据，不允许删除！");
	public static CodeMsg ADMIN_PRODUCTNUM_EXIST = new CodeMsg(-19006, "该产品编号已存在，请换一个试试！");


	public static CodeMsg ADMIN_LEAVE_WORD_DELETE_ERROR = new CodeMsg(-11000, "回复删除失败");
	public static CodeMsg ADMIN_LEAVE_WORD_ADD_ERROR = new CodeMsg(-11001, "留言失败!");
	public static CodeMsg ADMIN_REPLY_ADD_ERROR = new CodeMsg(-12000, "回复失败!");
	public static CodeMsg ADMIN_REPLY_DELETE_ERROR = new CodeMsg(-12001, "回复撤回失败!");
	public static CodeMsg ADMIN_REPLY_EDIT_ERROR = new CodeMsg(-12002,"回复编辑失败");

	//后台管理错误码
	public static CodeMsg ADMIN_PRESSCENTERNAME_EXIST = new CodeMsg(-20001, "该新闻名已存在，请换一个试试！");
	public static CodeMsg ADMIN_PRESSCENTER_ADD_ERROR = new CodeMsg(-20002, "新闻添加失败，请联系管理员！");
	public static CodeMsg ADMIN_PRESSCENTER_NO_EXIST = new CodeMsg(-20003, "新闻信息不存在！");
	public static CodeMsg ADMIN_PRESSCENTER_EDIT_ERROR = new CodeMsg(-20004, "新闻编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_PRESSCENTER_DELETE_ERROR = new CodeMsg(-20005, "该新闻存在关联数据，不允许删除！");
	public static CodeMsg ADMIN_PRESSCENTER_CONTENT_ERROR = new CodeMsg(-20006, "新闻内容不能低于25个字！");
	public static CodeMsg ADMIN_PRESSCENTER_TITLE_ERROR = new CodeMsg(-20007, "新闻标题不能低于10个字！");


	//前台用户管理错误码
	public static CodeMsg ADMIN_ACCOUNT_NO_EXIST = new CodeMsg(-21003, "前台用户信息不存在！");
	public static CodeMsg ADMIN_ACCOUNT_EDIT_ERROR = new CodeMsg(-21004, "前台用户编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ACCOUNT_DELETE_ERROR = new CodeMsg(-21005, "该前台用户存在关联数据，不允许删除！");

	public static CodeMsg HOME_USER_EDIT_PASSWORD_ERROR = new CodeMsg(-20008, "修改失败请检查密码是否一致！");
	public static CodeMsg HOME_USER_EDIT_ERROR = new CodeMsg(-20009, "修改失败！");
	public static CodeMsg HOME_USER_EDIT_PHONE_ERROR = new CodeMsg(-20010,"没有这个手机号");

}

