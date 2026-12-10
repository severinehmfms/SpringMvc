package fr.fms.SpringStockMvc.services;

import fr.fms.SpringStockMvc.dao.CartRepository;
import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {
    private final CartRepository cartRepository;

    //On injecte les dépendances
    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    /**
     * Fonction qui retourne le panier
     * @return
     */
    public Cart getCart(){
        Optional<Cart> cart = getCartById(1L);
        if (cart!=null && cart.isPresent()) {
            return cart.get();
        }else{
            return null;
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
}
