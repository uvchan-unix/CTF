package com.onepiece.ctf.service.loguetown;

import com.onepiece.ctf.model.loguetown.Book;
import com.onepiece.ctf.model.loguetown.LibraryTrie;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

import static com.onepiece.ctf.utils.CommonUtils.normalize;

@Repository
public class LibraryService {

    private final LibraryTrie root = new LibraryTrie();
    private final Map<String, Book> idToBook = new HashMap<>();

    @PostConstruct
    public void init() throws IOException {
        Path folder = Paths.get("src/main/resources/assets/loguetown/library").toAbsolutePath();
        Files.createDirectories(folder);

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folder)) {
            for (Path path : stream) {
                String filename = path.getFileName().toString();
                boolean secure = filename.contains("Gold_D_Roger_logbook");
                String id = UUID.randomUUID().toString();

                Book book = new Book(filename, id, secure);
                insert(book);
                idToBook.put(id, book);
            }
            idToBook.put("0", new Book("needles_wont_hurt_me_buddy_i_am_dbless.txt", "0", false));

        }
    }

    public void insert(Book book) {
        String key = normalize(book.getFilename());
        LibraryTrie node = root;
        for (char c : key.toCharArray()) {
            node = node.getChildren().computeIfAbsent(c, k -> new LibraryTrie());
            node.getBooks().add(book);
        }
    }

    public List<Book> search(String prefix) {
        String key = normalize(prefix);
        LibraryTrie node = root;
        for (char c : key.toCharArray()) {
            node = node.getChildren().get(c);
            if (node == null) return Collections.emptyList();
        }
        return node.getBooks();
    }

    public Optional<Book> findByBookId(String bookId) {
        return Optional.ofNullable(idToBook.get(bookId));
    }
}
