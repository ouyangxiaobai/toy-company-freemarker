package com.bysj.base.constant;

import java.util.Arrays;
import java.util.List;

/**
 * 系统运行时的常量
 * @author Administrator
 *
 */
public class RuntimeConstant {

	//登录拦截器无需拦截的url
	public static List<String> loginExcludePathPatterns = Arrays.asList(
			"/system/login",
			"/admin/css/**",
			"/system/auth_order",
			"/admin/fonts/**",
			"/admin/js/**",
			"/admin/images/**",
			"/error",
			"/cpacha/generate_cpacha",
			"/admin/product/uploadFile",
			"/admin/layui/**",
			"/photo/**",
			"/photo/view/**",
/*			"/home/after_sale/index",
			"/home/company/**",
			"/home/news/**",
			"/home/product/**",
			"/home/leave_word/about",
			"/home/index/**",
			"/home/css/**",
			"/home/images/**",
			"/home/js/**",
			"/home/layer/**",
			"/home/user/edit",*/
            "/home/**"
	);
	//权限拦截器无需拦截的url
	public static List<String> authorityExcludePathPatterns = Arrays.asList(
			"/system/login",
			"/system/index",
			"/system/auth_order",
			"/system/no_right",
			"/admin/css/**",
			"/admin/fonts/**",
			"/admin/js/**",
			"/admin/images/**",
			"/error",
			"/cpacha/generate_cpacha",
			"/system/logout",
			"/system/update_userinfo",
			"/system/update_pwd",
			"/admin/layui/**",
			"/admin/product/uploadFile",
			"/admin/layui/**",
			"/photo/view/**",
			"/home/**",
			"/photo/view/**",
			"/photo/view/**",
			"/home/user/edit"
	);
	//前台登录拦截器无需拦截的url
	public static List<String> homeLoginExcludePathPatterns = Arrays.asList(
			"/system/**",
			"/admin/**",
			"/error",
			"/cpacha/generate_cpacha",
			"/photo/**",
			"/upload/upload_photo",
			"/download/**",
			"/home/index/**",
			"/home/cinema/**",
			"/home/help/**",
			"/home/images/**",
			"/home/css/**",
			"/home/js/**",
			"/home/layer/**",
			"/admin/layui/**",
			"/home/leave_word/**",
			"/home/layer/**",
			"/photo/view/**",
			"/home/after_sale/index",
			"/home/company/**",
			"/home/news/**",
			"/home/product/**",
			"/home/leave_word/about",
			"/home/**",
			"/photo/view/**",
			"/home/**",
			"/photo/view/**",
			"/home/user/edit",
            "/database_bak/**"
	);
}
