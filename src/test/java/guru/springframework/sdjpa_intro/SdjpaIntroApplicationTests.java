package guru.springframework.sdjpa_intro;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import guru.springframework.sdjpa_intro.repositories.BookRepository;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SdjpaIntroApplicationTests {

	@Autowired
	BookRepository bookRepository;

	@Test
	void testBookRepository(){
			long count = bookRepository.count();
			assertThat(count).isPositive();
		}

	@Test
	void contextLoads() {
	}

}
