package example;

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ReflectiveScan;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@ReflectiveScan
@SpringBootApplication
public class SpringReflectiveBindingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringReflectiveBindingApplication.class, args);
	}

	@PostMapping("/test")
	void foo(@ModelAttribute MyForm form) {

		System.out.println(form.inner);
	}

	static class MyForm {

		private final Inner inner;

		public MyForm(Inner inner) {
			this.inner = inner;
		}
	}

	@RegisterReflectionForBinding
	static class Inner {

		private final String[] elements;

		private Inner(String[] elements) {
			this.elements = elements;
		}

		public static Inner of(String elements) {
			return new Inner(elements.split(","));
		}
	}
}
