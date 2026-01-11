package com.lnut.iotserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lnut.iotserver.pojo.Device;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

    //查所有设备 视图 v_device
    @Select("select * from v_device order by id desc")
    List<Device> selectList();
    //根据pid查询设备,,,,,,
    @Select("select * from v_device where pid=#{pid} order by id desc")
    List<Device> selectDevice(@Param("pid") String pid);
}
