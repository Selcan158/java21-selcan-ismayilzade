package az.developia.iselcanjava21;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@RestController
public class Iselcanjava21Application {

	public static void main(String[] args) {
		SpringApplication.run(Iselcanjava21Application.class, args);
	}

	@GetMapping("/uc")
	public List<A> m3() {
		return List.of(
			new A(1, "kebab", LocalDate.of(2020, 10, 12)),
			new A(2, "dolma", LocalDate.of(2020, 10, 12))
		);
	}

	static class A {
		private int id;
		private String name;
		private LocalDate date;

		public A(int id, String name, LocalDate date) {
			this.id = id;
			this.name = name;
			this.date = date;
		}

		public int getId() { return id; }
		public String getName() { return name; }
		public LocalDate getDate() { return date; }
	}
}
