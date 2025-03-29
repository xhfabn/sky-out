package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annonation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationType;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface SetmealMapper {
    @AutoFill(value = OperationType.INSERT)
    void insert(Setmeal setmeal);

    Page<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    @Select("select id from setmeal where name=#{name}")
    Long selectId(Setmeal setmeal);

    SetmealVO getById(Long id);

    void delete(List<Long> ids);

    @Update("update setmeal set status=#{status} where id=#{id}")
    void changeStatus(Integer status, Long id);

    @AutoFill(value = OperationType.UPDATE)
    void update(Setmeal setmeal);
}
