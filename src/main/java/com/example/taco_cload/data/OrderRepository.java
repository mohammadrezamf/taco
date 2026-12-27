package com.example.taco_cload.data;

import com.example.taco_cload.TacoOrder;

public interface OrderRepository {
    TacoOrder save(TacoOrder order);
}
