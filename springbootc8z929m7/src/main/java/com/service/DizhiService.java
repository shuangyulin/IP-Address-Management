package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DizhiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DizhiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DizhiView;


/**
 * 地址
 *
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface DizhiService extends IService<DizhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DizhiVO> selectListVO(Wrapper<DizhiEntity> wrapper);
   	
   	DizhiVO selectVO(@Param("ew") Wrapper<DizhiEntity> wrapper);
   	
   	List<DizhiView> selectListView(Wrapper<DizhiEntity> wrapper);
   	
   	DizhiView selectView(@Param("ew") Wrapper<DizhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DizhiEntity> wrapper);

   	

}

