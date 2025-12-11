package com.entity.model;

import com.entity.LuyouqiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 路由器
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public class LuyouqiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 型号
	 */
	
	private String xinghao;
		
	/**
	 * 所属位置
	 */
	
	private String suoshuweizhi;
		
	/**
	 * 端口数量
	 */
	
	private Integer duankoushuliang;
		
	/**
	 * 网关地址
	 */
	
	private String wangguandizhi;
		
	/**
	 * 起始地址
	 */
	
	private String qishidizhi;
		
	/**
	 * 结束地址
	 */
	
	private String jieshudizhi;
		
	/**
	 * DNS
	 */
	
	private String dns;
				
	
	/**
	 * 设置：型号
	 */
	 
	public void setXinghao(String xinghao) {
		this.xinghao = xinghao;
	}
	
	/**
	 * 获取：型号
	 */
	public String getXinghao() {
		return xinghao;
	}
				
	
	/**
	 * 设置：所属位置
	 */
	 
	public void setSuoshuweizhi(String suoshuweizhi) {
		this.suoshuweizhi = suoshuweizhi;
	}
	
	/**
	 * 获取：所属位置
	 */
	public String getSuoshuweizhi() {
		return suoshuweizhi;
	}
				
	
	/**
	 * 设置：端口数量
	 */
	 
	public void setDuankoushuliang(Integer duankoushuliang) {
		this.duankoushuliang = duankoushuliang;
	}
	
	/**
	 * 获取：端口数量
	 */
	public Integer getDuankoushuliang() {
		return duankoushuliang;
	}
				
	
	/**
	 * 设置：网关地址
	 */
	 
	public void setWangguandizhi(String wangguandizhi) {
		this.wangguandizhi = wangguandizhi;
	}
	
	/**
	 * 获取：网关地址
	 */
	public String getWangguandizhi() {
		return wangguandizhi;
	}
				
	
	/**
	 * 设置：起始地址
	 */
	 
	public void setQishidizhi(String qishidizhi) {
		this.qishidizhi = qishidizhi;
	}
	
	/**
	 * 获取：起始地址
	 */
	public String getQishidizhi() {
		return qishidizhi;
	}
				
	
	/**
	 * 设置：结束地址
	 */
	 
	public void setJieshudizhi(String jieshudizhi) {
		this.jieshudizhi = jieshudizhi;
	}
	
	/**
	 * 获取：结束地址
	 */
	public String getJieshudizhi() {
		return jieshudizhi;
	}
				
	
	/**
	 * 设置：DNS
	 */
	 
	public void setDns(String dns) {
		this.dns = dns;
	}
	
	/**
	 * 获取：DNS
	 */
	public String getDns() {
		return dns;
	}
			
}
