package fit.hutech.spring.services;

import fit.hutech.spring.entities.Book; 
import lombok.RequiredArgsConstructor; 
import org.springframework.stereotype.Service; 

import java.util.List; 
import java.util.Optional; // Thêm import này để dùng Optional

@Service 
@RequiredArgsConstructor
public class BookService {
    private final List<Book> books; 

    public List<Book> getAllBooks() { 
        return books; 
    } 

    // Bổ sung hàm tìm sách theo ID
    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    // Bổ sung hàm thêm sách mới
    public void addBook(Book book) {
        books.add(book);
    }

    // Hàm cập nhật thông tin sách
    public void updateBook(Book book) {
        var bookOptional = getBookById(book.getId());
        if (bookOptional.isPresent()) {
            Book bookUpdate = bookOptional.get();
            bookUpdate.setTitle(book.getTitle());
            bookUpdate.setAuthor(book.getAuthor());
            bookUpdate.setPrice(book.getPrice());
            bookUpdate.setCategory(book.getCategory());
        }
    }

    // Hàm xóa sách theo ID
    public void deleteBookById(Long id) {
        getBookById(id).ifPresent(books::remove);
    }
}