package com.example.demo.service;

import com.example.demo.model.Item;
import java.util.List;

public interface ItemService {
    List<Item> findAll();
    Item findById(Long id);
}
