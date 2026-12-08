package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	ArticleRepository articleRepository;

	public SpringStockMvcApplication(ArticleRepository articleRepository){
		this.articleRepository = articleRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args){
		/*
		articleRepository.save(new Article(null, "Planche de surf", "Ripcurl", 850));
		articleRepository.save(new Article(null, "Combinaison néoprène noire et rouge", "Ripcurl", 150));
		articleRepository.save(new Article(null, "Combinaison néoprène noire et rose", "Roxy", 150));
		articleRepository.save(new Article(null, "Bodyboard bleu", "Quicksilver", 80));
		articleRepository.save(new Article(null, "Bodyboard rose et noir", "Roxy", 90));
		articleRepository.save(new Article(null, "Bodyboard noir et vert", "Ripcurl", 90));
		articleRepository.save(new Article(null, "Planche de surf", "Roxy", 180));
		*/
		articleRepository.findAll().forEach(System.out::println);
	}

}
