package com.kh.study00.book.service;

import com.kh.study00.book.dto.BookDto;
import com.kh.study00.book.entity.BookEntity;
import com.kh.study00.book.repository.BookRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BookService {

    private final BookRepo bookRepo;

    @Transactional
    public BookDto save(BookDto dto) {
        BookEntity entity = dto.toEntity();
        bookRepo.save(entity);

        return BookDto.from(entity);
    }

    public List<BookEntity> findAll() {
        return bookRepo.findAll();
    }

    public BookEntity findById(Long id) {
        return bookRepo.findById(id);
    }

    @Transactional
    public void remove(Long id) {
        BookEntity entity = bookRepo.findById(id);
        bookRepo.remove(entity);
    }

    @Transactional
    public void update(Long id, BookDto dto) {
        BookEntity entity = bookRepo.findById(id);

        entity.change(dto.getTitle(), dto.getPrice());
    }
}//c
