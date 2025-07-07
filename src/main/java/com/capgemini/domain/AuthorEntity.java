package com.capgemini.domain;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "AUTHOR")
public class AuthorEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	@Column(nullable = false, length = 50)
	private String firstName;
	@Column(nullable = false, length = 50)
	private String lastName;

	//TODO SPECIFICATION-WISE, THIS MAY NOT NEED TO BE A FETCHTYPE.EAGER, BUT SWITCH IT TO LAZY, TO SEE THE POTENTIAL
	// PROBLEMS WITH LAZY LOADING
	@ManyToMany(mappedBy = "authors", fetch = FetchType.EAGER)
	Set<BookEntity> books;

	// for hibernate
  public AuthorEntity() {
	}
	public AuthorEntity(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public void setId(Long id) {
  	this.id = id;
	}

	public Long getId() {
		return this.id;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

  public Set<BookEntity> getBooks() {
    return this.books;
  }

  public void setBooks(Set<BookEntity> books) {
    this.books = books;
  }

}
