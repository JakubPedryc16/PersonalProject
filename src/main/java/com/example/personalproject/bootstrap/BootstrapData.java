package com.example.personalproject.bootstrap;

import com.example.personalproject.domain.Author;
import com.example.personalproject.domain.Book;
import com.example.personalproject.domain.Publisher;
import com.example.personalproject.repositories.AuthorRepository;
import com.example.personalproject.repositories.BookRepository;
import com.example.personalproject.repositories.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;

    public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository,  PublisherRepository publisherRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Author author = new Author();
        author.setFirstname("John");
        author.setLastname("Doe");

        Author author2 = new Author();
        author.setFirstname("Jake");
        author.setLastname("Banquilla");

        Book book = new Book();
        book.setIsbn("321312312");
        book.setTitle("Tit Le");

        Book book2 = new Book();
        book.setIsbn("123456789");
        book.setTitle("Title");

        Publisher publisher = new Publisher();
        publisher.setName("Publisher");
        publisher.setAddress("Street");
        publisher.setCity("City");
        publisher.setState("State");
        publisher.setZipcode("12345");

        Author savedAuthor = authorRepository.save(author);
        Author savedAuthor2 = authorRepository.save(author2);
        Book savedBook = bookRepository.save(book);
        Book savedBook2 = bookRepository.save(book2);
        savedAuthor.getBooks().add(savedBook);
        savedAuthor2.getBooks().add(savedBook2);

        Publisher savedPublisher = publisherRepository.save(publisher);



        System.out.println("Author Count " + authorRepository.count());
        System.out.println("Book Count " + bookRepository.count());
        System.out.println("Publisher Count " + publisherRepository.count());
    }
}
