package com.dao;

import com.entity.JiaohuanjiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiaohuanjiVO;
import com.entity.view.JiaohuanjiView;


/**
 * 交换机
 * 
 * @author 
 * @email 
 * @date 2025-04-12 22:51:12
 */
public interface JiaohuanjiDao extends BaseMapper<JiaohuanjiEntity> {
	
	List<JiaohuanjiVO> selectListVO(@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);
	
	JiaohuanjiVO selectVO(@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);
	
	List<JiaohuanjiView> selectListView(@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);

	List<JiaohuanjiView> selectListView(Pagination page,@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);

	
	JiaohuanjiView selectView(@Param("ew") Wrapper<JiaohuanjiEntity> wrapper);
	

}
