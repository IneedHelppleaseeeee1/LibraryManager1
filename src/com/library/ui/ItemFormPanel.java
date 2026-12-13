package com.library.ui;
import javax.swing.*;
import java.awt.*;

public class ItemFormPanel extends JPanel {
    private final JTextField titleField;
    private final JTextField authorField;
    private final JTextField yearField;
    private final JComboBox<String> genreBox;
    public ItemFormPanel() {
        setLayout(new GridLayout(2, 4, 10, 5));
        setBackground(Color.WHITE);

        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        genreBox = new JComboBox<>(new String[] {
                "Fiction", "Science", "History", "Fantasy", "Mystery", "Romance", "Technology", "Other"
        });

        add(new JLabel("Title:"));
        add(new JLabel("Author:"));
        add(new JLabel("Year:"));
        add(new JLabel("Genre:"));

        add(titleField);
        add(authorField);
        add(yearField);
        add(genreBox);

        for (Component component : getComponents()) {
            if (component instanceof JLabel label) {
                label.setFont(new Font("Segoe UI", Font.BOLD, 16));
                label.setForeground(new Color(22, 101, 52));
            }
        }
        setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );
    }


    public String getTitle() {
        return titleField.getText().trim();
    }

    public String getAuthor() {
        return authorField.getText().trim();
    }

    public String getYear() {
        return yearField.getText().trim();
    }

    public String getGenre() {
        return (String) genreBox.getSelectedItem();
    }

    public void setBookDetails(
            String title,
            String author,
            int year,
            String genre
    ) {
        titleField.setText(title);
        authorField.setText(author);
        yearField.setText(String.valueOf(year));
        genreBox.setSelectedItem(genre);
    }

    public void clearForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }
}
