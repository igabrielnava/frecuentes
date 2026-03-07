package com.example.frecuentes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.frecuentes.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
