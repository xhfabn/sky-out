package com.sky.service;


import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.util.List;


public interface CategoryService {

    void saveCate(CategoryDTO categoryDTO);

    PageResult pageQue(CategoryPageQueryDTO categoryPageQueryDTO);

    void chStatus(Integer status, Long id);

    void delete(Long id);

    List<Category> categoryQue(Integer type);

    void updateCate(CategoryDTO categoryDTO);
}
