package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import fr.fms.SpringStockMvc.services.CategoryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Optional;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	ArticleRepository articleRepository;
	CategoryService categoryService;

	//On injecte les dépendances pour l'application
	public SpringStockMvcApplication(ArticleRepository articleRepository, CategoryService categoryService){
		this.articleRepository = articleRepository;
		this.categoryService = categoryService;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args){
		/*Optional<Category> surf = categoryService.getCategoryById(1L);
		if (surf.isPresent()){
			articleRepository.save(new Article(null, "Planche de surf", "Ripcurl", 650, surf.get()));
			articleRepository.save(new Article(null, "Planche de surf", "Roxy", 780, surf.get()));
			articleRepository.save(new Article(null, "Planche de surf longboard", "Ripcurl", 550, surf.get()));
			articleRepository.save(new Article(null, "Planche de surf longboard", "Roxy", 480, surf.get()));
			articleRepository.save(new Article(null, "Planche de surf mousse", "Ripcurl", 250, surf.get()));
			articleRepository.save(new Article(null, "Planche de surf mousse", "Roxy", 250, surf.get()));
		}

		Optional<Category> bodyboard = categoryService.getCategoryById(2L);
		if (bodyboard.isPresent()){
			articleRepository.save(new Article(null, "Bodyboard bleu", "Quicksilver", 80, bodyboard.get()));
			articleRepository.save(new Article(null, "Bodyboard rose et noir", "Roxy", 90, bodyboard.get()));
			articleRepository.save(new Article(null, "Bodyboard noir et vert", "Ripcurl", 90, bodyboard.get()));
			articleRepository.save(new Article(null, "Bodyboard jaune", "Quicksilver", 80, bodyboard.get()));
			articleRepository.save(new Article(null, "Bodyboard jaune et noir", "Roxy", 90, bodyboard.get()));
			articleRepository.save(new Article(null, "Bodyboard noir et bleu", "Ripcurl", 90, bodyboard.get()));
		}

		Optional<Category> combilongue = categoryService.getCategoryById(3L);
		if (combilongue.isPresent()) {
			articleRepository.save(new Article(null, "Combinaison néoprène noire et rouge", "Ripcurl", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène noire et rose", "Roxy", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène bleu et rouge", "Ripcurl", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène violette et rose", "Roxy", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène noire et vert", "Ripcurl", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène bleu et rose", "Roxy", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène rouge", "Ripcurl", 150, combilongue.get()));
			articleRepository.save(new Article(null, "Combinaison néoprène noire", "Roxy", 150, combilongue.get()));
		}
		*/

		articleRepository.findAll().forEach(System.out::println);

		/*
		categoryService.saveCategory(new Category(null, "Planche de surf",null));
		categoryService.saveCategory(new Category(null, "Bodyboard",null));
		categoryService.saveCategory(new Category(null, "Combinaison néoprène longue",null));
		categoryService.saveCategory(new Category(null, "Shorty",null));
		*/

	}

}
