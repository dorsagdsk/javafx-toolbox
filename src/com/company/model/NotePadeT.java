package com.company.model;

import java.nio.file.Path;
import java.util.List;

public class NotePadeT {
    // this class is for the path of the file and info

    private final Path file;
    private final List<String> ContentUser;

    public NotePadeT(Path file, List<String> content) {
        this.file = file;
        this.ContentUser = content;
    }

    public Path getFile(){
        return file;
    }
    public List<String> getContent(){
        return ContentUser;
    }
}