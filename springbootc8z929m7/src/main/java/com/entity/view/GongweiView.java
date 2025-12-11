package com.entity.view;

import com.entity.GongweiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 工位
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
@TableName("gongwei")
public class GongweiView  extends GongweiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GongweiView(){
	}
 
 	public GongweiView(GongweiEntity gongweiEntity){
 	try {
			BeanUtils.copyProperties(this, gongweiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
