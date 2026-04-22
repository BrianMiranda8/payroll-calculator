package org.example.interfaces;

import java.util.List;

public interface ReaderInterface<T> {
     List<T> getContent(String fileName);
}
