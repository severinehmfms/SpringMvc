package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;

@Entity
//@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Tableau de CartItem (ligne de commande ! chacune contient Article, et Quantité
    @ToString.Exclude
    @OneToMany(mappedBy = "cart")
    private Collection<CartItem> items = new ArrayList<>();

    /**
     * Fonction qui permet d'ajouter un élément CartItem dans la liste items
     * @param item
     */
    public void addItem(CartItem item) {
        if (items == null) {
            items = new ArrayList<>();
        }

        items.add(item);

        //On renseigne le Cart dans l'item (important)
        item.setCart(this);
    }
}

