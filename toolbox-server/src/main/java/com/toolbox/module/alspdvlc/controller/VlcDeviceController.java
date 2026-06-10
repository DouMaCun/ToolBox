package com.toolbox.module.alspdvlc.controller;

import com.toolbox.common.Result;
import com.toolbox.module.alspdvlc.entity.VlcDevice;
import com.toolbox.module.alspdvlc.service.VlcDeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * VLC 设备管理 REST 接口。
 * 提供设备的增删改查，所有接口路径以 {@code /api/vlc/device} 开头。
 */
@RestController
@RequestMapping("/api/vlc/device")
public class VlcDeviceController {

    private final VlcDeviceService deviceService;

    /** 构造注入设备 Service */
    public VlcDeviceController(VlcDeviceService deviceService) {
        this.deviceService = deviceService;
    }

    /** 查询设备列表，按排序号升序、创建时间降序排列 */
    @GetMapping("/list")
    public Result<List<VlcDevice>> list() {
        List<VlcDevice> list = deviceService.lambdaQuery()
                .orderByAsc(VlcDevice::getSortOrder)
                .orderByDesc(VlcDevice::getCreateTime)
                .list();
        return Result.ok(list);
    }

    /** 根据 ID 查询单个设备，不存在时返回错误提示 */
    @GetMapping("/{id}")
    public Result<VlcDevice> getById(@PathVariable Long id) {
        VlcDevice device = deviceService.getById(id);
        return device != null ? Result.ok(device) : Result.fail("设备不存在");
    }

    /** 新增设备，请求体携带 VlcDevice JSON */
    @PostMapping
    public Result<Void> add(@RequestBody VlcDevice device) {
        deviceService.save(device);
        return Result.ok();
    }

    /** 更新设备信息，根据 ID 匹配并覆盖字段 */
    @PutMapping
    public Result<Void> update(@RequestBody VlcDevice device) {
        deviceService.updateById(device);
        return Result.ok();
    }

    /** 根据 ID 删除设备（逻辑删除，标记 {@code is_deleted=1}） */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        deviceService.removeById(id);
        return Result.ok();
    }
}
