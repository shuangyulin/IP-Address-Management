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
 * 工位
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
@TableName("gongwei")
public class GongweiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public GongweiEntity() {
		
	}
	
	public GongweiEntity(T t) {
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
	 * 工位编号
	 */
					
	private String gongweibianhao;
	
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
	 * 设置：工位编号
	 */
	public void setGongweibianhao(String gongweibianhao) {
		this.gongweibianhao = gongweibianhao;
	}
	/**
	 * 获取：工位编号
	 */
	public String getGongweibianhao() {
		return gongweibianhao;
	}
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
