package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.domain.Article;
import com.example.dto.AddArticleRequest;
import com.example.dto.UpdateArticleRequest;
import com.example.repository.BlogRepository;

import jakarta.transaction.Transactional;

@Service
public class BlogService {
	
	@Autowired
	BlogRepository blogRepository;
	
	public List<Article> findAll() {
		return blogRepository.findAll();
	}
	
	public Article findById(Long id) {
		return blogRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found" + id));
	}
	
	public void deleteById(Long id) {
		blogRepository.deleteById(id);
	}

	@Transactional
	public void update(Long id, UpdateArticleRequest request) {
		Article article = blogRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found: " + id));
		article.update(request.getTitle(), request.getContent());
	}
	
	public void save(AddArticleRequest request) {
		blogRepository.save(request.toEntity());
	}
}
