package com.isp3.api.repository;

import com.isp3.api.models.Todos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodosRepository extends JpaRepository<Todos, Integer> {
}
