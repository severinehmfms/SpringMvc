package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.entities.Category;
import fr.fms.SpringStockMvc.services.ArticleService;
import fr.fms.SpringStockMvc.services.CartService;
import fr.fms.SpringStockMvc.services.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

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

    @GetMapping("/cart")
    public String cart(Model model){

        //On va récupérer le panier (pas besoin de donner des détails, le service saura quel panier trouver !)
        Cart cart = cartService.getCart();

        //On envoie le panier au template
        model.addAttribute("cart", cart);

        return "cart";
    }


}
