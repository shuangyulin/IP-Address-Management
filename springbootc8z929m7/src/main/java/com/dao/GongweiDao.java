package com.dao;

import com.entity.GongweiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.GongweiVO;
import com.entity.view.GongweiView;


/**
 * 工位
 * 
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface GongweiDao extends BaseMapper<GongweiEntity> {
	
	List<GongweiVO> selectListVO(@Param("ew") Wrapper<GongweiEntity> wrapper);
	
	GongweiVO selectVO(@Param("ew") Wrapper<GongweiEntity> wrapper);
	
	List<GongweiView> selectListView(@Param("ew") Wrapper<GongweiEntity> wrapper);

	List<GongweiView> selectListView(Pagination page,@Param("ew") Wrapper<GongweiEntity> wrapper);

	
	GongweiView selectView(@Param("ew") Wrapper<GongweiEntity> wrapper);
	

}
