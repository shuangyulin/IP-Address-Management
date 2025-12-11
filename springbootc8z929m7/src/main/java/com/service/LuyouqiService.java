package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LuyouqiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LuyouqiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LuyouqiView;


/**
 * 路由器
 *
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface LuyouqiService extends IService<LuyouqiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LuyouqiVO> selectListVO(Wrapper<LuyouqiEntity> wrapper);
   	
   	LuyouqiVO selectVO(@Param("ew") Wrapper<LuyouqiEntity> wrapper);
   	
   	List<LuyouqiView> selectListView(Wrapper<LuyouqiEntity> wrapper);
   	
   	LuyouqiView selectView(@Param("ew") Wrapper<LuyouqiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LuyouqiEntity> wrapper);

   	

}

