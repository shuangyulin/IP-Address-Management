package com.dao;

import com.entity.LuyouqiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LuyouqiVO;
import com.entity.view.LuyouqiView;


/**
 * 路由器
 * 
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface LuyouqiDao extends BaseMapper<LuyouqiEntity> {
	
	List<LuyouqiVO> selectListVO(@Param("ew") Wrapper<LuyouqiEntity> wrapper);
	
	LuyouqiVO selectVO(@Param("ew") Wrapper<LuyouqiEntity> wrapper);
	
	List<LuyouqiView> selectListView(@Param("ew") Wrapper<LuyouqiEntity> wrapper);

	List<LuyouqiView> selectListView(Pagination page,@Param("ew") Wrapper<LuyouqiEntity> wrapper);

	
	LuyouqiView selectView(@Param("ew") Wrapper<LuyouqiEntity> wrapper);
	

}
