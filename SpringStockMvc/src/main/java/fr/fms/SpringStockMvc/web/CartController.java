package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.services.ArticleService;
import fr.fms.SpringStockMvc.services.CartService;
import fr.fms.SpringStockMvc.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final CartService cartService;

    //On injecte les dépendances dont le controleur a besoin
    public CartController(ArticleService articleService, CategoryService categoryService, CartService cartService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.cartService = cartService;
    }

    /**
     * Méthode pour afficher le panier, récupère le panier courant et l'affiche
     * @param model
     * @return
     */
    @GetMapping("/cart")
    public String cart(Model model){

        //On va récupérer le panier (pas besoin de donner des détails, le service saura quel panier trouver !)
        Cart cart = cartService.getCurrentCart();

        //On envoie le panier au template
        model.addAttribute("cart", cart);

        return "cart";
    }

    /**
     * Méthode pour l'ajout d'un article au panier (dans la page index : liste des articles)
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

        //On récupère le panier courant
        Cart cart = cartService.getCurrentCart();
        cartService.addArticleToCart(id,cart.getId(), quantity);

        //On redirige sur la page cart (controleur CartController)
        return "redirect:/cart";
    }


}
