package org.nioun.essentials.dal.dao.impl;
import org.nioun.essentials.dal.dao.AreaDao;
import org.nioun.essentials.dal.entity.Area;
import org.nioun.essentials.dal.mapper.AreaMapper;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
/**
 * <p>
 * 地区表 服务实现类
 * </p>
 *
 * @author zhengwei
 * @since 2019-11-03
 */
@Service
public class AreaDaoImpl extends ServiceImpl<AreaMapper, Area> implements AreaDao {
}
