package com.isp3.api.services;

import com.isp3.api.models.Client;

import java.util.List;
import java.util.Optional;

public interface IService<T,ID> {

    List<T> readAll();

    void create(T client);

    T read(ID id);

    boolean update(T client, ID id);


    boolean delete(ID id);
}
