package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.entities.CartItem;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<Cart> findById(double id);

    //Fonction qui retourne la liste des CartItem pour un Cart dont l'id est passé en paramètre
    public List<CartItem> findByCart_Id(Long id);

}
