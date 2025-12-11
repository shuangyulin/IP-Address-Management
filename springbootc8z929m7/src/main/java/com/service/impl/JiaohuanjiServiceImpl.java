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


import com.dao.JiaohuanjiDao;
import com.entity.JiaohuanjiEntity;
import com.service.JiaohuanjiService;
import com.entity.vo.JiaohuanjiVO;
import com.entity.view.JiaohuanjiView;

@Service("jiaohuanjiService")
public class JiaohuanjiServiceImpl extends ServiceImpl<JiaohuanjiDao, JiaohuanjiEntity> implements JiaohuanjiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaohuanjiEntity> page = this.selectPage(
                new Query<JiaohuanjiEntity>(params).getPage(),
                new EntityWrapper<JiaohuanjiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaohuanjiEntity> wrapper) {
		  Page<JiaohuanjiView> page =new Query<JiaohuanjiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiaohuanjiVO> selectListVO(Wrapper<JiaohuanjiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiaohuanjiVO selectVO(Wrapper<JiaohuanjiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiaohuanjiView> selectListView(Wrapper<JiaohuanjiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaohuanjiView selectView(Wrapper<JiaohuanjiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
