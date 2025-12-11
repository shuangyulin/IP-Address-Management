package com.dao;

import com.entity.DizhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DizhiVO;
import com.entity.view.DizhiView;


/**
 * 地址
 * 
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface DizhiDao extends BaseMapper<DizhiEntity> {
	
	List<DizhiVO> selectListVO(@Param("ew") Wrapper<DizhiEntity> wrapper);
	
	DizhiVO selectVO(@Param("ew") Wrapper<DizhiEntity> wrapper);
	
	List<DizhiView> selectListView(@Param("ew") Wrapper<DizhiEntity> wrapper);

	List<DizhiView> selectListView(Pagination page,@Param("ew") Wrapper<DizhiEntity> wrapper);

	
	DizhiView selectView(@Param("ew") Wrapper<DizhiEntity> wrapper);
	

}
