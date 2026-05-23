package com.mycompany.sudokudao;

import java.util.List;

public interface Dao<T> extends AutoCloseable {
    T read(String name) throws Exception;

    void write(String name, T object) throws Exception;

    List<String> names();
}
