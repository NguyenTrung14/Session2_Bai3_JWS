package com.example.session2_bai3;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final Map<Long, Item> items = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(0);

    public Optional<Item> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    public Item create(Item item) {
        Long id = idSequence.incrementAndGet();
        Item createdItem = new Item(id, item.getName(), item.getQuantity(), item.getPrice());
        items.put(id, createdItem);
        return createdItem;
    }

    public Optional<Item> update(Long id, Item item) {
        if (!items.containsKey(id)) {
            return Optional.empty();
        }

        Item updatedItem = new Item(id, item.getName(), item.getQuantity(), item.getPrice());
        items.put(id, updatedItem);
        return Optional.of(updatedItem);
    }

    public boolean delete(Long id) {
        return items.remove(id) != null;
    }
}
