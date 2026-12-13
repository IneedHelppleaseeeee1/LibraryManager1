package com.library.ui;

import com.library.model.*;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Library library;
    private final ItemFormPanel formPanel;
    private final JTable table;
    private final DefaultTableModel model;
    private final JTextField searchField;

    private int editingId = -1;

    //Color green for theme
    private final Color DARK_GREEN = new Color(22, 101, 52);
    private final Color GREEN = new Color(34, 139, 87);
    private final Color LIGHT_GREEN = new Color(220, 252, 231);
    private final Color BACKGROUND = new Color(248, 250, 249);
    private final Color TEXT = new Color(31, 41, 55);

    public MainFrame() {
        library = new Library();
        setTitle("Library Management System");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(15, 15));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK_GREEN);
        header.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel("Library Management System");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Manage your books and library records"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(220, 252, 231));

        JPanel headerText = new JPanel(new GridLayout(2, 1, 0, 5));
        headerText.setOpaque(false);
        headerText.add(title);
        headerText.add(subtitle);

        header.add(headerText, BorderLayout.WEST);

        formPanel = new ItemFormPanel();
        formPanel.setBackground(Color.WHITE);

        String[] columns = {
                "ID", "Title", "Author", "Year", "Genre", "Status"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(LIGHT_GREEN);
        table.setSelectionForeground(TEXT);
        table.setGridColor(new Color(229, 231, 235));
        table.setShowVerticalLines(false);
        table.getTableHeader().setBackground(
                new Color(240, 253, 244)
        );

        table.getTableHeader().setForeground(DARK_GREEN);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        table.getTableHeader().setPreferredSize(
                new Dimension(100, 40)
        );
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(229, 231, 235)
                )
        );
        table.removeColumn(
                table.getColumnModel().getColumn(0)
        );

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(BACKGROUND);

        JLabel searchLabel = new JLabel("Search books:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(200, 35));

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        styleButton(searchButton, GREEN);
        styleButton(clearButton, new Color(107, 114, 128));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 15)
        );

        buttonPanel.setBackground(Color.WHITE);

        JButton addButton = new JButton("Add Book");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        styleButton(addButton, DARK_GREEN);
        styleButton(editButton, new Color(59, 130, 246));
        styleButton(deleteButton, new Color(220, 38, 38));
        styleButton(borrowButton, GREEN);
        styleButton(returnButton, new Color(107, 114, 128));

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(BACKGROUND);
        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 20, 0, 20)
        );

        JLabel tableTitle = new JLabel("Book Inventory");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 19));
        tableTitle.setForeground(DARK_GREEN);

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setBackground(BACKGROUND);
        tableHeader.add(tableTitle, BorderLayout.WEST);
        tableHeader.add(searchPanel, BorderLayout.EAST);

        centerPanel.add(tableHeader, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        JPanel mainBottom = new JPanel(new BorderLayout());
        mainBottom.setBackground(BACKGROUND);

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(5, 20, 5, 20),
                        BorderFactory.createLineBorder(
                                new Color(229, 231, 235)
                        )
                )
        );
        mainBottom.add(formPanel, BorderLayout.NORTH);
        mainBottom.add(bottomPanel, BorderLayout.SOUTH);
        add(mainBottom, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            if (editingId == -1) {
                addBook();
            } else {
                updateBook();
            }
        });
        editButton.addActionListener(e -> editBook());
        deleteButton.addActionListener(e -> deleteItem());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());
        searchButton.addActionListener(e -> searchItems());
        searchField.addActionListener(e -> searchItems());
        clearButton.addActionListener(e -> {
            searchField.setText("");
            editingId = -1;
            formPanel.clearForm();
            refreshTable();
        });
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showDetails();
                }
            }
        });

        refreshTable();
    }
    //Style for buttons
    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(110, 38));
    }

    private void addBook() {
        try {
            String title = formPanel.getTitle();
            String author = formPanel.getAuthor();
            if (title.isEmpty() || author.isEmpty()) {
                throw new IllegalArgumentException(
                        "Title and author cannot be empty."
                );
            }
            int year = Integer.parseInt(formPanel.getYear());
            Book book = new Book(
                    library.generateId(),
                    title,
                    author,
                    year,
                    formPanel.getGenre()
            );
            library.add(book);
            refreshTable();
            formPanel.clearForm();
            JOptionPane.showMessageDialog(
                    this, "Book added successfully!"
            );
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Year must be a whole number."
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }

    private void editBook() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a book to edit."
            );
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        LibraryItem item = library.getById(id);
        if (!(item instanceof Book book)) {
            JOptionPane.showMessageDialog(
                    this, "Only books can be edited."
            );
            return;
        }
        editingId = id;
        formPanel.setBookDetails(
                book.getTitle(),
                book.getAuthor(),
                book.getYear(),
                book.getGenre()
        );
    }

    private void updateBook() {
        try {
            Book book = (Book) library.getById(editingId);
            if (book == null) {
                throw new IllegalArgumentException(
                        "Book no longer exists."
                );
            }
            String title = formPanel.getTitle();
            String author = formPanel.getAuthor();
            if (title.isEmpty() || author.isEmpty()) {
                throw new IllegalArgumentException(
                        "Title and author cannot be empty."
                );
            }
            int year = Integer.parseInt(formPanel.getYear());
            book.setTitle(title);
            book.setAuthor(author);
            book.setYear(year);
            book.setGenre(formPanel.getGenre());
            editingId = -1;
            refreshTable();
            formPanel.clearForm();
            JOptionPane.showMessageDialog(
                    this, "Book updated successfully!"
            );
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Year must be a whole number."
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }

    private void deleteItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select an item."
            );
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this item?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            library.remove(id);
            editingId = -1;
            formPanel.clearForm();
            refreshTable();
        }
    }

    private void searchItems() {
        String keyword = searchField.getText().trim();
        model.setRowCount(0);
        for (LibraryItem item : library.search(keyword)) {
            addRow(item);
        }
    }

    private void borrowItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) return;
        if (!(item instanceof Borrowable)) {
            JOptionPane.showMessageDialog(
                    this, "This item cannot be borrowed."
            );
            return;
        }
        String name = JOptionPane.showInputDialog(
                this, "Enter borrower's name:"
        );
        if (name == null) return;
        try {
            ((Borrowable) item).borrow(name);
            refreshTable();
            JOptionPane.showMessageDialog(
                    this, "Book borrowed successfully!"
            );
        } catch (IllegalArgumentException |
                 IllegalStateException e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }

    private void returnItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) return;
        if (!(item instanceof Borrowable)) {
            JOptionPane.showMessageDialog(
                    this, "This item cannot be returned."
            );
            return;
        }
        try {
            ((Borrowable) item).returnItem();
            refreshTable();
            JOptionPane.showMessageDialog(
                    this, "Book returned successfully!"
            );

        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select an item first."
            );
            return null;
        }
        int id = (int) model.getValueAt(row, 0);

        return library.getById(id);
    }

    private void showDetails() {
        LibraryItem item = getSelectedItem();
        if (item != null) {
            JOptionPane.showMessageDialog(
                    this,
                    item.getDetails(),
                    "Item Details",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (LibraryItem item : library.getAll()) {
            addRow(item);
        }
    }

    private void addRow(LibraryItem item) {

        String author = "";
        String genre = "";
        String status = "Available";

        if (item instanceof Book book) {
            author = book.getAuthor();
            genre = book.getGenre();
            if (book.isBorrowed()) {
                status = "Borrowed";
            }
        }

        if (item instanceof Magazine magazine) {
            genre = "Issue #" + magazine.getIssueNumber();
        }
        model.addRow(new Object[] {
                item.getId(),
                item.getTitle(),
                author,
                item.getYear(),
                genre,
                status
        });
    }
}