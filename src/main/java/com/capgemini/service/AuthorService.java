package com.capgemini.service;

import com.capgemini.domain.AuthorEntity;

public interface AuthorService {
  AuthorEntity findAuthorById(Long id);
}
