package guru.springframework.sdjpa_intro.bootstrap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import guru.springframework.sdjpa_intro.repositories.BookRepository;
import guru.springframework.sdjpa_intro.domain.Book;
@Component
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    
    @Autowired
    public DataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
      
        Book bookDDD = new Book("Domain Driven Design", "121212","Harper Collins");
        System.out.println("id: " + bookDDD.getId());

        bookRepository.save(bookDDD);
        System.out.println("id: " + bookDDD.getId());

        Book bookEEE = new Book("Spring In Action", "3232212","Orelly");

        System.out.println("id: " + bookEEE.getId());

        bookRepository.save(bookEEE);

        bookRepository.findAll().forEach(book -> {
            System.out.println("id: " + book.getId());
        });
    }

}
