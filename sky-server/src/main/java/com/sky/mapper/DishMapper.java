package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annonation.AutoFill;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Mapper
public interface DishMapper {

    @Select("select count(id) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);

    @AutoFill(value = OperationType.INSERT)
    void insert(Dish dish);


    Page<DishVO> pageQuery(DishPageQueryDTO queryDTO);

    @Select("select * from dish where id=#{id}")
    Dish getDishById(Long id);


    @Delete("delete  from dish where id=#{id}")
    void deleteDishById(Long id);

    void deleteDishByIds(List<Long> ids);


    List<Dish> selectByCateId(Dish dish);

    DishVO getById(Long id);

    @Update("update dish set status=#{status} where id=#{id}")
    void updateStatus(Integer status,Long id);

    @AutoFill(value = OperationType.UPDATE)
    void updateDish(Dish dish);

    Integer countByMap(Map map);
}
