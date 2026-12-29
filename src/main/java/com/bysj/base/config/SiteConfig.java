package com.bysj.base.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * 网站基础信息配置类
 * @author Administrator
 *
 */
@Component
@PropertySource(value="classpath:site.properties")
public class SiteConfig {

	@Value("${AfterSale}")
	private String afterSale;

	public void setAfterSale(String afterSale)
	{
		this.afterSale = afterSale;
	}

	public String getAfterSale()
	{
		return afterSale;
	}
}
