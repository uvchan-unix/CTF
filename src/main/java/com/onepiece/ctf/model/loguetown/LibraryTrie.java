package com.onepiece.ctf.model.loguetown;

import lombok.Getter;

import java.util.*;

@Getter
public class LibraryTrie {
    private final Map<Character, LibraryTrie> children = new HashMap<>();
    private final List<Book> books = new ArrayList<>();
}