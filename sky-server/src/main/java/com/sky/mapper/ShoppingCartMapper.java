package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annonation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.ShoppingCart;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {


    List<ShoppingCart> list(ShoppingCart shoppingCart);


    void updateNumber(ShoppingCart cart);

    void insert(ShoppingCart shoppingCart);

    @Select("select * from shopping_cart where user_id=#{id}")
    List<ShoppingCart> queryAll(Long id);

    void deleteOne(ShoppingCart shoppingCart);
    @Delete("delete from shopping_cart where user_id=#{id}")
    void deleteAll(Long id);
}
