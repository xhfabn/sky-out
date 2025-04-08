package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annonation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.User;
import com.sky.enumeration.OperationType;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {
    @Select("select * from user where openid=#{openid}")
    User selectUserById(String openid);


    void insertUserById(User user);

    @Select("select * from user where id=#{id}")
    User getById(Long userId);

    @Select("select count(id) from user where create_time < #{beginTime}")
    Integer getByOrderTime(LocalDateTime beginTime);

    @Select("select count(id) from user where create_time between #{beginTime} and #{endTime}")
    Integer getNewByOrderTime(LocalDateTime beginTime, LocalDateTime endTime);

    Integer countByMap(Map map);
}
