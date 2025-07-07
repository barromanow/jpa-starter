package com.capgemini.dao.impl;

import org.springframework.stereotype.Repository;

import com.capgemini.dao.AuthorDao;
import com.capgemini.domain.AuthorEntity;

@Repository
public class AuthorDaoImpl extends AbstractDao<AuthorEntity, Long> implements AuthorDao {

}
