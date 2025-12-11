package com.entity.vo;

import com.entity.GongweiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 工位
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public class GongweiVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 楼栋
	 */
	
	private String loudong;
		
	/**
	 * 楼层
	 */
	
	private String louceng;
		
	/**
	 * 房间号
	 */
	
	private String fangjianhao;
		
	/**
	 * 工位名称
	 */
	
	private String gongweimingcheng;
		
	/**
	 * 绑定交换机
	 */
	
	private String jiaohuanjimingcheng;
				
	
	/**
	 * 设置：楼栋
	 */
	 
	public void setLoudong(String loudong) {
		this.loudong = loudong;
	}
	
	/**
	 * 获取：楼栋
	 */
	public String getLoudong() {
		return loudong;
	}
				
	
	/**
	 * 设置：楼层
	 */
	 
	public void setLouceng(String louceng) {
		this.louceng = louceng;
	}
	
	/**
	 * 获取：楼层
	 */
	public String getLouceng() {
		return louceng;
	}
				
	
	/**
	 * 设置：房间号
	 */
	 
	public void setFangjianhao(String fangjianhao) {
		this.fangjianhao = fangjianhao;
	}
	
	/**
	 * 获取：房间号
	 */
	public String getFangjianhao() {
		return fangjianhao;
	}
				
	
	/**
	 * 设置：工位名称
	 */
	 
	public void setGongweimingcheng(String gongweimingcheng) {
		this.gongweimingcheng = gongweimingcheng;
	}
	
	/**
	 * 获取：工位名称
	 */
	public String getGongweimingcheng() {
		return gongweimingcheng;
	}
				
	
	/**
	 * 设置：绑定交换机
	 */
	 
	public void setJiaohuanjimingcheng(String jiaohuanjimingcheng) {
		this.jiaohuanjimingcheng = jiaohuanjimingcheng;
	}
	
	/**
	 * 获取：绑定交换机
	 */
	public String getJiaohuanjimingcheng() {
		return jiaohuanjimingcheng;
	}
			
}
