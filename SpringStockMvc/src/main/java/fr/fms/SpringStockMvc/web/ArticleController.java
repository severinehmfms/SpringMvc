package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.services.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService){
        this.articleService = articleService;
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
    public String index(Model model, @RequestParam(name="page", defaultValue="0")int page){
        Page<Article> articles = articleService.getArticlesByPage(page, 5);

        model.addAttribute("listArticle", articles);
        return "articles";
    }



}
