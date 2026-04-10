package session5.kbt_session6.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import session5.kbt_session6.Model.Book;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {
    private List<Book> bookList = new ArrayList<>();

    public BookController() {
        bookList.add(new Book(1, "ABC", "Tác giả 1", 10.99));
        bookList.add(new Book(2, "Book 2", "Author 2", 15.99));
        bookList.add(new Book(3, "XYZ", "XYZ", 20.99));
    }
    @GetMapping
    public String ListBooks(Model model) {
        model.addAttribute("books", bookList);
        model.addAttribute("title", "Danh sách sách");
        return "bookList";
    }
    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable int id, Model model) {
        Book book = findBookById(id);
        if (book != null) {
            model.addAttribute("book", book);
            return "bookDetail";
        } else {
            return "bookNotFound";
        }
    }

    private Book findBookById(int id) {

    }
}
