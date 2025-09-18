package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.domain.Article;
import com.example.dto.AddArticleRequest;
import com.example.dto.ArticleListViewResponse;
import com.example.dto.ArticleViewResponse;
import com.example.dto.UpdateArticleRequest;
import com.example.service.BlogService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BlogViewController {
	
	@Autowired
	private final BlogService blogService;
	
	@GetMapping("/articles")
	public String getArticles(Model model) {
		List<Article> articles = blogService.findAll();
		List<ArticleListViewResponse> articlesResponse = articles.stream()
															.map(ArticleListViewResponse::new)
															.toList();
		model.addAttribute("articles", articlesResponse);
		return "articleList";
	}
	
	@GetMapping("/articles/{id}")
	public String getArticle(@PathVariable("id") Long id, Model model) {
		Article article = blogService.findById(id);
		ArticleViewResponse articleViewResponse = new ArticleViewResponse(article);
		
		model.addAttribute("article", articleViewResponse);
		return "article";
	}
	
	@DeleteMapping("/articles/{id}")
	public void deleteArticle(@PathVariable("id") Long id) {
		blogService.deleteById(id);
	}
	
	@GetMapping("/new-article")
	public String newArticle(@RequestParam(value = "id", required = false) Long id, Model model) {
		if (id == null) {
			model.addAttribute("article", new ArticleViewResponse());	
		}
		else {
			Article article = blogService.findById(id);
			model.addAttribute("article", new ArticleViewResponse(article));	
		}
		
		return "newArticle";
	}
	
	@PutMapping("/articles/{id}")
	@ResponseBody
	public void updateArticle(@PathVariable("id") Long id, @RequestBody UpdateArticleRequest request) {
		blogService.update(id, request);
	}
	
	@PostMapping("/articles")
	public void addArticle(@RequestBody AddArticleRequest request) {
		blogService.save(request);
	}
}
