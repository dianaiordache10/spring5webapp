package guru.springframework.sdjpa_intro.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpa_intro.domain.Book;

public interface BookRepository extends JpaRepository<Book, Long>{

}
