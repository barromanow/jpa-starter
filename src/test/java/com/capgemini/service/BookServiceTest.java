package com.capgemini.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import javax.transaction.Transactional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.capgemini.domain.AuthorEntity;
import com.capgemini.types.AuthorTO;
import com.capgemini.types.AuthorTO.AuthorTOBuilder;
import com.capgemini.types.BookTO;
import com.capgemini.types.BookTO.BookTOBuilder;

@RunWith(SpringRunner.class)
@SpringBootTest
public class BookServiceTest {

  @Autowired
  private BookService bookService;

  @Autowired
  private AuthorService authorService;

  @Test
  public void testShouldFindBookByIdNonTransactional() {

    // given
    String bookTitle = "Herr Tadeusz";
    AuthorTO author = new AuthorTOBuilder().withFirstName("Adam").withLastName("Mickiewicz").build();
    BookTO panTadeuszBook = new BookTOBuilder().withTitle(bookTitle).withAuthor(author).build();
    BookTO savedBook = this.bookService.saveBook(panTadeuszBook);

    // when
    BookTO book = this.bookService.findBookById(savedBook.getId());

    // then
    assertNotNull(book);
    assertEquals(savedBook.getAuthors(), book.getAuthors());
    assertEquals(savedBook.getTitle(), book.getTitle());

    // not needed, its just a showcase, how find by parent will react
    AuthorEntity authorEntity = this.authorService.findAuthorById(book.getAuthors().iterator().next().getId());
    assertNotNull(authorEntity.getBooks());
    assertNotNull(authorEntity.getBooks().iterator().next());
  }

  @Test
  @Transactional
  public void testShouldFindBookByIdTransactional() {

    // given
    String bookTitle = "Herr Tadeusz";
    AuthorTO author = new AuthorTOBuilder().withFirstName("Adam").withLastName("Mickiewicz").build();
    BookTO panTadeuszBook = new BookTOBuilder().withTitle(bookTitle).withAuthor(author).build();
    BookTO savedBook = this.bookService.saveBook(panTadeuszBook);

    // when
    BookTO book = this.bookService.findBookById(savedBook.getId());

    // then
    assertNotNull(book);
    assertEquals(savedBook.getAuthors(), book.getAuthors());
    assertEquals(savedBook.getTitle(), book.getTitle());

    // not needed, its just a showcase, how find by parent will react
    AuthorEntity authorEntity = this.authorService.findAuthorById(book.getAuthors().iterator().next().getId());
    assertNotNull(" Entity Manager inside of a transaction did not realised, that this reference already exists!",
        authorEntity.getBooks());
    assertNotNull(authorEntity.getBooks().iterator().next());
  }

  @Test
  @Transactional
  public void testShouldFindBooksById() {

    // given
    String bookTitle = "Herr Tadeusz";
    AuthorTO author = new AuthorTOBuilder().withFirstName("Adam").withLastName("Mickiewicz").build();
    BookTO panTadeuszBook = new BookTOBuilder().withTitle(bookTitle).withAuthor(author).build();
    this.bookService.saveBook(panTadeuszBook);

    // when
    List<BookTO> books = this.bookService.findBooksByTitle(bookTitle);

    // then
    assertNotNull(books);
    assertFalse(books.isEmpty());
    assertTrue(books.stream().anyMatch(b -> b.getTitle().equals(bookTitle)));
  }

  @Test
  @Transactional
  public void testShouldFindBooksByAuthor() {

    // given
    String bookTitle = "Herr Tadeusz";
    AuthorTO author = new AuthorTOBuilder().withFirstName("Adam").withLastName("Mickiewicz").build();
    BookTO panTadeuszBook = new BookTOBuilder().withTitle(bookTitle).withAuthor(author).build();
    BookTO savedBook = this.bookService.saveBook(panTadeuszBook);

    // when
    List<BookTO> books = this.bookService.findBooksByAuthor(savedBook.getAuthors().iterator().next().getId());

    // then
    assertNotNull(books);
    assertTrue(books.stream().anyMatch(b -> b.getTitle().equals(bookTitle)));
  }
}
