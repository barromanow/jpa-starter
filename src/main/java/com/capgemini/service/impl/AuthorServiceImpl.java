package com.capgemini.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.capgemini.dao.AuthorDao;
import com.capgemini.domain.AuthorEntity;
import com.capgemini.service.AuthorService;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

  @Autowired
  private AuthorDao authorRepository;

  @Transactional
  @Override
  //TODO IMPORTANT: DO NOT USE ENTITIES AS A RESULT OF SERVICE METHOD. THIS IS JUST TO SHOWCASE THE DIFFERENCE IN
  // @TRANSACTIONAL AND NON-TRANSACTIONAL TESTS
  //IF A TO WOULD BE USED, SAME EFFECT CAN BE ACHIEVED (but different problems may and will occur)
  public AuthorEntity findAuthorById(Long id) {

    return this.authorRepository.findOne(id);
  }
}
