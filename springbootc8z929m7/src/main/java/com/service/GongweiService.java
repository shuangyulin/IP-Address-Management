package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.GongweiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.GongweiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.GongweiView;


/**
 * 工位
 *
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface GongweiService extends IService<GongweiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GongweiVO> selectListVO(Wrapper<GongweiEntity> wrapper);
   	
   	GongweiVO selectVO(@Param("ew") Wrapper<GongweiEntity> wrapper);
   	
   	List<GongweiView> selectListView(Wrapper<GongweiEntity> wrapper);
   	
   	GongweiView selectView(@Param("ew") Wrapper<GongweiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GongweiEntity> wrapper);

   	

}

