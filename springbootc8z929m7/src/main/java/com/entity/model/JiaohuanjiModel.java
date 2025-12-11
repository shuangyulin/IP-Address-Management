package com.entity.model;

import com.entity.JiaohuanjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 交换机
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public class JiaohuanjiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 型号
	 */
	
	private String xinghao;
		
	/**
	 * 所属路由器
	 */
	
	private String luyouqimingcheng;
		
	/**
	 * 网关地址
	 */
	
	private String wangguandizhi;
		
	/**
	 * 端口数量
	 */
	
	private Integer duankoushuliang;
		
	/**
	 * 各端口名称
	 */
	
	private String geduankoumingcheng;
				
	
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
	 * 设置：所属路由器
	 */
	 
	public void setLuyouqimingcheng(String luyouqimingcheng) {
		this.luyouqimingcheng = luyouqimingcheng;
	}
	
	/**
	 * 获取：所属路由器
	 */
	public String getLuyouqimingcheng() {
		return luyouqimingcheng;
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
	 * 设置：各端口名称
	 */
	 
	public void setGeduankoumingcheng(String geduankoumingcheng) {
		this.geduankoumingcheng = geduankoumingcheng;
	}
	
	/**
	 * 获取：各端口名称
	 */
	public String getGeduankoumingcheng() {
		return geduankoumingcheng;
	}
			
}
