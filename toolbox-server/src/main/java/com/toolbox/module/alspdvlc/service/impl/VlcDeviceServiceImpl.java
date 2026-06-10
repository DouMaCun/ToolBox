package com.toolbox.module.alspdvlc.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.toolbox.module.alspdvlc.entity.VlcDevice;
import com.toolbox.module.alspdvlc.mapper.VlcDeviceMapper;
import com.toolbox.module.alspdvlc.service.VlcDeviceService;
import org.springframework.stereotype.Service;

/**
 * VLC 设备 Service 实现。
 * 继承 MyBatis-Plus ServiceImpl，具备自动生成的 CRUD 实现。
 * 如需要覆盖默认逻辑或添加自定义业务，直接在本类中覆写或新增方法。
 */
@Service
public class VlcDeviceServiceImpl extends ServiceImpl<VlcDeviceMapper, VlcDevice>
        implements VlcDeviceService {
}
