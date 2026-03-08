package fit.hutech.spring.controllers;

import fit.hutech.spring.entities.Book; 
import fit.hutech.spring.services.BookService; 
import lombok.RequiredArgsConstructor; 
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping; 

import java.util.List;

@Controller 
@RequestMapping("/books") 
@RequiredArgsConstructor 
public class BookController {
    private final BookService bookService; 

    @GetMapping 
    public String showAllBooks(Model model) { 
        model.addAttribute("books", bookService.getAllBooks()); 
        return "book/list"; 
    }

    // Xử lý yêu cầu GET để hiển thị form thêm sách
    @GetMapping("/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "book/add";
    }

    // Xử lý yêu cầu POST khi người dùng submit form thêm sách
    @PostMapping("/add")
    public String addBook(@ModelAttribute("book") Book book) {
        if(bookService.getBookById(book.getId()).isEmpty()) {
            bookService.addBook(book);
        }
        return "redirect:/books";
    }

    // Import thêm thư viện này ở đầu file nếu VS Code báo lỗi đỏ ở @PathVariable
    // import org.springframework.web.bind.annotation.PathVariable;

    @GetMapping("/edit/{id}")
    public String editBookForm(Model model, @PathVariable long id) {
        var book = bookService.getBookById(id).orElse(null);
        model.addAttribute("book", book != null ? book : new Book());
        return "book/edit";
    }

    @PostMapping("/edit")
    public String editBook(@ModelAttribute("book") Book book) {
        bookService.updateBook(book);
        return "redirect:/books";
    }

    // Xử lý yêu cầu xóa sách
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable long id) {
        if (bookService.getBookById(id).isPresent()) {
            bookService.deleteBookById(id);
        }
        return "redirect:/books";
    }
}