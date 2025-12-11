package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DizhiDao;
import com.entity.DizhiEntity;
import com.service.DizhiService;
import com.entity.vo.DizhiVO;
import com.entity.view.DizhiView;

@Service("dizhiService")
public class DizhiServiceImpl extends ServiceImpl<DizhiDao, DizhiEntity> implements DizhiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DizhiEntity> page = this.selectPage(
                new Query<DizhiEntity>(params).getPage(),
                new EntityWrapper<DizhiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DizhiEntity> wrapper) {
		  Page<DizhiView> page =new Query<DizhiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DizhiVO> selectListVO(Wrapper<DizhiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DizhiVO selectVO(Wrapper<DizhiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DizhiView> selectListView(Wrapper<DizhiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DizhiView selectView(Wrapper<DizhiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
