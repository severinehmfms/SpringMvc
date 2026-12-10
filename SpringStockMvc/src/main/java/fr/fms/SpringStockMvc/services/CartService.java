package fr.fms.SpringStockMvc.services;

import fr.fms.SpringStockMvc.dao.CartItemRepository;
import fr.fms.SpringStockMvc.dao.CartRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.entities.CartItem;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService<CartItemService> {
    private final CartRepository cartRepository;
    private final ArticleService articleService;
    private final CartItemRepository cartItemRepository;

    //On injecte les dépendances
    public CartService(CartRepository cartRepository, ArticleService articleService, CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.articleService = articleService;
        this.cartItemRepository = cartItemRepository;
    }

    /**
     * Fonction qui retourne le panier courant (TODO On modifiera quand on cherchera le panier d'un utilisateur précis)
     * @return
     */
    public Cart getCurrentCart(){
        //TODO pour l'instant on met en dur on récupère le panier id numéro 1
        Optional<Cart> cart = getCartById(1L);
        if (cart!=null && cart.isPresent()) {
            return cart.get();
        }else{
            Cart cartnew = new Cart();
            cartRepository.save(cartnew);
            return cartnew;
        }
    }

    /**
     * Fonction qui retourne un panier à partir de son id
     * @param id
     * @return Optional<Cart>
     */
    public Optional<Cart> getCartById(Long id) {
        Optional<Cart> cart = cartRepository.findById(id);
        if (cart!=null && cart.isPresent()) {
            return cart;
        }else {
            return null;
        }
    }

    /**
     * Fonction qui vérifie si un article existe dans le panier TODO Ecrire la fonction
     * @param article
     * @param cart
     * @return true/false
     */
    public CartItem getCartItemByArticleAndCart(Article article, Cart cart){
        /*
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getArticle().getId().equals(article.getId()))
                .findFirst()
                .orElse(null);
         */
        CartItem item = null;

        for (CartItem currentItem : cart.getItems()) {
            if (currentItem.getArticle().getId().equals(article.getId())) {
                item = currentItem;
                break;
            }
        }
        return item;
    }

    /**
     * Fonction qui va ajouter un article au panier
     * @param id_article
     * @param id_cart
     * @param quantity
     */
    public void addArticleToCart(Long id_article, Long id_cart, int quantity){
        //On récupère l'objet Article correspondant à id_article
        Optional<Article> articleOpt = articleService.getArticleById(id_article);

        /*Article article = articleService.getArticleById(id_article)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));*/

        //On récupère l'objet Cart correspondant à id_cart
        Optional<Cart> cartOpt = getCartById(id_cart);
        if (articleOpt != null && articleOpt.isPresent() && cartOpt != null && cartOpt.isPresent()) {
            //On vérifie si cet article n'est pas DEJA dans le panier
            CartItem item = getCartItemByArticleAndCart(articleOpt.get(), cartOpt.get());
            if (item !=null){
                // Article déjà présent : augmenter la quantité
                item.setQuantity(item.getQuantity() + quantity);
                //On l'enregistre l'item en base
                cartItemRepository.save(item);
            } else{
                //On va créer un nouveau CartItem (Cart, Article, quantity)
                item = new CartItem();
                item.setArticle(articleOpt.get());
                item.setQuantity(quantity);
                item.setCart(cartOpt.get());
                //On l'enregistre l'item en base
                cartItemRepository.save(item);
                //On va ajouter ce CartItem à la liste de cartItem du panier
                cartOpt.get().addItem(item);
            }
        }
    }
}
