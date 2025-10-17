package com.isp3.api.controllers;


import com.isp3.api.models.Client;
import com.isp3.api.services.IService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


public abstract class BaseController<TModel,ID,TService extends IService<TModel,ID>> {
    protected TService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TModel client) {
        service.create(client);
        return new ResponseEntity<>(HttpStatus.CREATED);

    }
    @GetMapping
    public ResponseEntity<List<TModel>> read() {
        final List<TModel> clients = service.readAll();

        return clients != null &&  !clients.isEmpty()
                ? new ResponseEntity<>(clients, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TModel> read(@PathVariable(name = "id")  ID id) {
        final TModel client = service.read(id);

        return client != null
                ? new ResponseEntity<>(client, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable(name = "id") ID id, @RequestBody TModel client){
        final boolean updated = service.update(client, id);

        return updated
                ? new ResponseEntity<>(HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_MODIFIED);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable(name = "id") ID id) {
        final boolean deleted = service.delete(id);

        return deleted
                ? new ResponseEntity<>(HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_MODIFIED);

    }
}
