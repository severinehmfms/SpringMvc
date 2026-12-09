package fr.fms.SpringStockMvc.services;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    private final CategoryService categoryService;

    /**
     * Constructeur avec injection du Repository, et du service pour les catégories
     * @param articleRepository
     * @param categoryService
     */
    public ArticleService(ArticleRepository articleRepository, CategoryService categoryService) {
        this.articleRepository = articleRepository;
        this.categoryService = categoryService;
    }

    /**
     * Fonction qui va retourner un article à partir de son id
     * @param id
     * @return Optional<Article>
     */
    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    /**
     * Fonction qui va retourner la liste de tous les articles
     * @return List<Article>
     */
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    /**
     * Fonction qui va retourner la liste des id de tous les articles (pour les contrôles)
     * @return List<Long>
     */
    public List<Long> getArticlesIdList(){
        //List<Article> listArticles = getAllArticles();
        List<Long> authorized_ids = new ArrayList<>();
        //On récupère la liste des id autorisés pour la catégorie
        for (Article a : getAllArticles()) {
            authorized_ids.add(a.getId());
        }
        return authorized_ids;
    }

    /**
     * Fonction qui va retourner la liste des articles, en gérant la pagination
     * @param page
     * @param size
     * @return Page<Article>
     */
    public Page<Article> getArticlesByPage(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id")
        );
        return articleRepository.findAll(pageable);
    }

    /**
     * Fonction qui va retourner la liste des articles par mot clé ET par id de la catégorie, avec pagination
     */
    public Page<Article> searchArticles(String keyword, int page, int size, int category){
        if (category != 0){
            return articleRepository.findByNameContainsAndCategory_Id(keyword, (long) category, PageRequest.of(page, size));
        }else{
            return articleRepository.findByNameContains(keyword, PageRequest.of(page, size));
        }
    }

    /**
     * Fonction qui retourne la liste des articles pour la catégorie dont l'id est passé en paramètre
     */
    public List<Article> getListArticlesByCategory(long id_category){
        return articleRepository.findByCategory_Id(id_category);
    }

    /**
     * Fonction pour l'ajout d'un nouvel article
     * @param article
     * @return Article
     */
    public Article addArticle(Article article) {
        articleRepository.save(article);
        return article;
    }

    /**
     * Fonction pour sauvegarder un article (create ou update du coup)
     * @param article
     */
    public void saveArticle(Article article) {
        articleRepository.save(article);
    }

    /**
     * Fonction pour la modification d'un article existant
     * @param id
     * @param name
     * @param brand
     * @param price
     * @param category
     * @return Article
     */
    public Article updateArticle(Long id, String name, String brand, double price, Category category) {
        // On récupère l'article ou on déclenche une exception
        Article articleFound = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));

        // On récupère la catégorie ou on déclenche une exception
        /*Category category = categoryService.getCategoryById(idCategory)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));*/

        // Traitement de l'article
        articleFound.setName(name);
        articleFound.setBrand(brand);
        articleFound.setPrice(price);
        articleFound.setCategory(category);
        articleRepository.save(articleFound);

        return articleFound;
    }

    /**
     * Fonction pour la suppression d'un article
     * @param id
     */
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }


}
