package com.library.service;

import com.library.model.*;
import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryItem> items;
    private int nextId;

    public Library() {
        items = new ArrayList<>();
        nextId = 1;
    }

    public void add(LibraryItem item) {
        items.add(item);

        if (item.getId() >= nextId) {
            nextId = item.getId() + 1;
        }
    }

    public int generateId() {
        return nextId++;
    }

    public void remove(int id) {
        items.removeIf(item -> item.getId() == id);
    }

    public void update(LibraryItem updatedItem) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == updatedItem.getId()) {
                items.set(i, updatedItem);
                return;
            }
        }
        throw new IllegalArgumentException("Item not found.");
    }

    public LibraryItem getById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();

        for (LibraryItem item : items) {
            boolean matches = item.getTitle()
                    .toLowerCase()
                    .contains(keyword.toLowerCase());
            if (item instanceof Book) {
                Book book = (Book) item;

                matches = matches || book.getAuthor()
                        .toLowerCase()
                        .contains(keyword.toLowerCase());
            }

            if (matches) {
                results.add(item);
            }
        }
        return results;
    }
}