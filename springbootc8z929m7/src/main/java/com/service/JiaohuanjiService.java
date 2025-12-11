package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiaohuanjiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiaohuanjiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiaohuanjiView;


/**
 * 交换机
 *
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface JiaohuanjiService extends IService<JiaohuanjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaohuanjiVO> selectListVO(Wrapper<JiaohuanjiEntity> wrapper);
   	
   	JiaohuanjiVO selectVO(@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);
   	
   	List<JiaohuanjiView> selectListView(Wrapper<JiaohuanjiEntity> wrapper);
   	
   	JiaohuanjiView selectView(@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiaohuanjiEntity> wrapper);

   	

}

