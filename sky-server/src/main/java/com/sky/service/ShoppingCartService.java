package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;

import java.util.List;

public interface ShoppingCartService {

    void insertShops(ShoppingCartDTO shoppingCartDTO);

    List<ShoppingCart> queryShop();

    void deleteOne(ShoppingCartDTO shoppingCartDTO);

    void deleteAll();
}
