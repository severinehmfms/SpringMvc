package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import fr.fms.SpringStockMvc.services.ArticleService;
import fr.fms.SpringStockMvc.services.CartService;
import fr.fms.SpringStockMvc.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final CartService cartService;

    //On injecte les dépendances dont le controleur a besoin
    public ArticleController(ArticleService articleService, CategoryService categoryService, CartService cartService){
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.cartService = cartService;
    }

    /*
    @GetMapping("/index")
    public String index(Model model){
        List<Article> articles = articleService.getAllArticles();

        model.addAttribute("listArticle", articles);
        return "articles";
    }
    */

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue="0")int page,
                        @RequestParam(name="keyword", defaultValue="")String keyword,
                        @RequestParam(name="categoryChoice", defaultValue="0")int categoryChoice
    ){

        //On va récupérer la liste des catégories pour le choix de la catégorie
        List<Category> categories = categoryService.getAllCategories();

        //Page<Article> articles = articleService.getArticlesByPage(page, 5);
        //On récupère la liste des articles qui correspondent aux critères de recherche
        Page<Article> articles = articleService.searchArticles(keyword, page, 5, categoryChoice);

        //On envoie au template la liste des articles
        model.addAttribute("listArticle", articles);
        //On envoie au template le mot clé pour retourner sur la bonne page tout le temps
        model.addAttribute("keyword", keyword);

        //On envoie au template la liste des catégories et la catégorie sélectionnée du formulaire pour l'activation
        model.addAttribute("listCategory", categories);
        model.addAttribute("categoryChoice", categoryChoice);

        return "articles";
    }

    @PostMapping("/delete")
    public String deleteArticle(
                                @RequestParam("id") Long id,
                                @RequestParam(name="page", defaultValue="0")int page,
                                @RequestParam(name="keyword", defaultValue="")String keyword,
                                @RequestParam(name="categoryChoice", defaultValue="0")int categoryChoice,
                                RedirectAttributes redirectAttributes
                                ){

        //On supprime l'article
        articleService.deleteArticle(id);

        //On renvoie les informations de la page pour retourner sur la bonne page
        redirectAttributes.addAttribute("page",page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("categoryChoice", categoryChoice);

        //On retourne sur la page index
        return "redirect:/index";
    }

    /**
     * Pour la création d'un article
     * @param model
     * @return
     */
    @GetMapping("/article")
    public String article(Model model,
                          @RequestParam("id") Long id,
                          @RequestParam(name="page", defaultValue="0")int page,
                          @RequestParam(name="keyword", defaultValue="")String keyword,
                          @RequestParam(name="categoryChoice", defaultValue="0")int categoryChoice
                          ){

        //On va récupérer la liste des catégories pour le choix de la catégorie
        List<Category> categories = categoryService.getAllCategories();

        //On envoie au template l'article à créer
        model.addAttribute("article", new Article());

        //On envoie au template la liste des catégories et la catégorie sélectionnée pour l'activation
        model.addAttribute("listCategory", categories);

        //On envoie les informations pour retourner sur la bonne page après
        model.addAttribute("page", page);
        model.addAttribute("categoryChoice", categoryChoice);
        model.addAttribute("keyword", keyword);

        return "article";
    }

    /**
     * Pour la modification d'un article
     * @param model
     * @param id
     * @param page
     * @param keyword
     * @param category
     * @param redirectAttributes
     * @return
     */
    @PostMapping("/article")
    public String updateArticle(Model model,
            @RequestParam("id") Long id,
            @RequestParam(name="page", defaultValue="0")int page,
            @RequestParam(name="keyword", defaultValue="")String keyword,
            @RequestParam(name="categoryChoice", defaultValue="0")int categoryChoice,
            RedirectAttributes redirectAttributes
    ){
        //articleService.deleteArticle(id);
        Article article;
        String error = "";
        //On récupère l'article par son id
        Optional<Article> articleOptional = articleService.getArticleById(id);
        if (articleOptional.isPresent()){
            article = articleOptional.get();

            //On envoie au template l'article à créer
            model.addAttribute("article", article);
        }

        //On va récupérer la liste des catégories pour le choix de la catégorie
        List<Category> categories = categoryService.getAllCategories();

        //On envoie au template la liste des catégories et la catégorie sélectionnée pour l'activation
        model.addAttribute("listCategory", categories);

        //On envoie les informations pour retourner sur la bonne page après
        model.addAttribute("page", page);
        model.addAttribute("categoryChoice", categoryChoice);
        model.addAttribute("keyword", keyword);

        return "article";
    }

    /**
     * Action pour la création de l'article
     */
    /*@PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") Article article){
        articleService.saveArticle(article);
        return "redirect:/index";
    }*/

    /*
    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            System.out.println("On a au moins une erreur on retourne sur le formulaire");
            return "article";
        }
        articleService.saveArticle(article);
        return "redirect:/index";
    }*/

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult,
                              @RequestParam(name="page", defaultValue="0")int page,
                              @RequestParam(name="keyword", defaultValue="")String keyword,
                              @RequestParam(name="categoryChoice", defaultValue="0")int categoryChoice,
                              RedirectAttributes redirectAttributes,
                              Model model //On remet le modèle pour en cas d'erreur pouvoir renvoyer des informations...
    ){

        //On vérifie si pas d'erreur dans le formulaire
        if (bindingResult.hasErrors()){

            //ATTENTION Il faut renvoyer aussi la liste des catégories quand il y a une erreur sinon on perd la liste déroulante...
            //On va récupérer la liste des catégories pour le choix de la catégorie
            List<Category> categories = categoryService.getAllCategories();

            //On envoie au template la liste des catégories et la catégorie sélectionnée pour l'activation
            model.addAttribute("listCategory", categories);

            // Informations de pagination
            model.addAttribute("page", page);
            model.addAttribute("keyword", keyword);
            model.addAttribute("categoryChoice", categoryChoice);

            System.out.println("On a au moins une erreur on retourne sur le formulaire");
            return "article";
        }

        //On enregistre l'article (création ou modification)
        articleService.saveArticle(article);

        //On renvoie les informations pour la page
        redirectAttributes.addAttribute("page",page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("categoryChoice", categoryChoice);

        //On redirige sur la page index
        return "redirect:/index";
    }

    /**
     * Méthode pour l'ajout d'un article au panier
     * @param model
     * @param id
     * @param quantity
     * @return
     */
    @PostMapping("/addToCart")
    public String addToCart(Model model,
                            @RequestParam(name="id", defaultValue="0")Long id,
                            @RequestParam(name="qty", defaultValue="0")int quantity
    ){
        //j'ai mis en dur la quantité
        //int quantity = 10;

        //TODO pour l'instant j'ai mis 1 comme id du panier
        cartService.addArticleToCart(id,1L, quantity);
        //On redirige sur la page cart (controleur CartController)
        return "redirect:/cart";
    }

}
