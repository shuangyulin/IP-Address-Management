package com.entity.view;

import com.entity.JiaohuanjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 交换机
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
@TableName("jiaohuanji")
public class JiaohuanjiView  extends JiaohuanjiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiaohuanjiView(){
	}
 
 	public JiaohuanjiView(JiaohuanjiEntity jiaohuanjiEntity){
 	try {
			BeanUtils.copyProperties(this, jiaohuanjiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
