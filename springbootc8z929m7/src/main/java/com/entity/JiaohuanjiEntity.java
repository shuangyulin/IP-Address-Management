package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 交换机
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
@TableName("jiaohuanji")
public class JiaohuanjiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiaohuanjiEntity() {
		
	}
	
	public JiaohuanjiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 交换机名称
	 */
					
	private String jiaohuanjimingcheng;
	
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：交换机名称
	 */
	public void setJiaohuanjimingcheng(String jiaohuanjimingcheng) {
		this.jiaohuanjimingcheng = jiaohuanjimingcheng;
	}
	/**
	 * 获取：交换机名称
	 */
	public String getJiaohuanjimingcheng() {
		return jiaohuanjimingcheng;
	}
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
