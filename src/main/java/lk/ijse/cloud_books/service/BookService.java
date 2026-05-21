package lk.ijse.cloud_books.service;


import lk.ijse.cloud_books.dto.BookDTO;
import lk.ijse.cloud_books.entity.Book;
import lk.ijse.cloud_books.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get All Books
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Get Book By ID
    public BookDTO getBookById(String id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id: " + id));

        return toDTO(book);
    }

    // Create Book
    public BookDTO createBook(BookDTO dto) {

        Book book = new Book(
                dto.getTitle(),
                dto.getAuthor(),
                dto.getIsbn(),
                dto.getCategory(),
                dto.getQuantity()
        );

        book.setCoverImageUrl(dto.getCoverImageUrl());

        Book saved = bookRepository.save(book);

        return toDTO(saved);
    }

    // Update Book
    public BookDTO updateBook(String id, BookDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id: " + id));

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setCategory(dto.getCategory());
        book.setQuantity(dto.getQuantity());
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setUpdatedAt(LocalDateTime.now());

        Book updated = bookRepository.save(book);

        return toDTO(updated);
    }

    // Delete Book
    public void deleteBook(String id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id: " + id));

        bookRepository.delete(book);
    }

    // Search Books
    public List<BookDTO> searchBooks(String query) {

        return bookRepository
                .findByTitleContainingIgnoreCase(query)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Convert Entity -> DTO
    private BookDTO toDTO(Book book) {

        return new BookDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCategory(),
                book.getQuantity(),
                book.getCoverImageUrl()
        );
    }

    public BookDTO uploadCoverImage(String id, MultipartFile file) {


        return null;
    }
}