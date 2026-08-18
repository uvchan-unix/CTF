
package com.onepiece.ctf.model.loguetown;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Book {
    private final String filename;
    private final String bookId;
    private final boolean secure;
}
