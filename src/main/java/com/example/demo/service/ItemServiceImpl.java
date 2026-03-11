package com.example.demo.service;

import com.example.demo.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {
    private final List<Item> items = new ArrayList<>();

    public ItemServiceImpl() {
        items.add(new Item(1L, "First item"));
        items.add(new Item(2L, "Second item"));
        items.add(new Item(3L, "Third item"));
    }

    @Override
    public List<Item> findAll() {
        return new ArrayList<>(items);
    }

    @Override
    public Item findById(Long id) {
        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
