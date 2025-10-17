package com.isp3.api.controllers;

import com.isp3.api.models.Client;
import com.isp3.api.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController extends BaseController<Client,Integer,ClientService>{

    @Autowired
    public ClientController(ClientService clientService) {
        super();
        this.service=clientService;
    }

}
