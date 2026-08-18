package com.onepiece.ctf.controller.loguetown;

import com.onepiece.ctf.model.loguetown.Book;
import com.onepiece.ctf.service.loguetown.LibraryService;
import com.onepiece.ctf.utils.CommonUtils;
import com.onepiece.ctf.utils.FileService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Pattern;

@RestController
@RequestMapping("loguetown/api/library")
public class LibraryController {

    private final LibraryService libraryService;
    private final FileService fileService;

    public LibraryController(LibraryService libraryService, FileService fileService) {
        this.libraryService = libraryService;
        this.fileService = fileService;
    }


    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam("prefix") String prefix) {
        if (prefix == null) return List.of();


        prefix = java.text.Normalizer.normalize(prefix.trim(), java.text.Normalizer.Form.NFC);

        Pattern allow = Pattern.compile("^[\\p{L}\\p{N}\\p{Zs}_\\-\\.\\p{So}]{1,200}$");
        if (prefix.length() == 0 || prefix.length() > 200 || !allow.matcher(prefix).matches()) {
            return List.of(new Book("needles_wont_hurt_me_buddy_i_am_dbless.txt", "0", false));
        }

        // optional extra safeguards
        if (prefix.contains("--") || prefix.contains("/*") || prefix.contains("*/")) {
            return List.of(new Book("needles_wont_hurt_me_buddy_i_am_dbless.txt", "0", false));
        }

        // still: the service layer MUST use parameterized queries
        return libraryService.search(prefix);
    }


    @GetMapping("/getFile")
    public ResponseEntity<Resource> downloadByBookId(
            @RequestParam("fileId") String bookId,
            @RequestParam(name = "inline", defaultValue = "false") boolean inline
    ) throws IOException {

        var bookOpt = libraryService.findByBookId(bookId);
        if (bookOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var book = bookOpt.get();
        try {
            String referenceFileName = CommonUtils.getFileContent(Paths.get(fileService.getBaseAssetsDir().toString(),"assets","loguetown", "library", book.getFilename()).toAbsolutePath());
            String ext = referenceFileName.contains(".txt") ? "txt" : "img";
            return fileService.serveFile(Paths.get("assets","temp", ext), referenceFileName, !inline);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
