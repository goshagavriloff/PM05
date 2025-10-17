package com.isp3.api.models;

import jakarta.persistence.*;

@Entity
@Table(name = "todos")
public class Todos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client author;

    public String getName() {
        return name;
    }



    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(Client author) {
        this.author = author;
    }

    public void setId(int id) {
        this.id = id;
    }
}

