package com.toolbox.module.alspdvlc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.toolbox.module.alspdvlc.entity.VlcDevice;
import org.apache.ibatis.annotations.Mapper;

/**
 * VLC 设备 Mapper，继承 MyBatis-Plus BaseMapper 获得通用 CRUD 能力。
 * 如需自定义 SQL，在此接口声明方法并在 XML 中编写对应映射。
 */
@Mapper
public interface VlcDeviceMapper extends BaseMapper<VlcDevice> {
}
