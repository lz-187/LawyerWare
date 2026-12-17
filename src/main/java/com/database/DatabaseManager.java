package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.model.Contact;

public class DatabaseManager {

    private static DatabaseManager instance;
    private Connection connection;

    private final String URL = "jdbc:sqlite:lawyerware.db";

    private DatabaseManager() {
        try {
            connection = DriverManager.getConnection(URL);
            createTables();
        } catch (SQLException e) {
            System.err.println("Erreur connexion : " + e.getMessage());
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        } else {
            try {
                if (instance.getConnection().isClosed()) {
                    instance = new DatabaseManager();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public static void checkTableData(String table_name){
        String tableData = "SELECT * FROM "+table_name;
        try (PreparedStatement stmt = DatabaseManager.getInstance().getConnection().prepareStatement(tableData)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Contact c1 = new Contact();
                c1.setId(rs.getDouble("id"));
                c1.setFullName(rs.getString("fullName"));
                c1.setPhoneNumber(rs.getString("phoneNumber"));
                c1.setEmail(rs.getString("email"));
                c1.setTeamsEmail(rs.getString("teamsEmail"));
                System.out.println(c1.getId()+" "+c1.getFullName());
            }
            System.out.print(stmt.execute(tableData));
        } catch (SQLException e) {
            System.err.println("Erreur création tables : " + e.getMessage());
        }
    }

    private void createTables() {

        String casesTable =
                "CREATE TABLE IF NOT EXISTS cases (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name VARCHAR(255) NOT NULL UNIQUE," +
                "description TEXT," +
                "startDate TEXT," +
                "endDate TEXT"+
                ");";

        String contactsTable =
                "CREATE TABLE IF NOT EXISTS contacts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "fullName VARCHAR(255) NOT NULL," +
                "phoneNumber VARCHAR(30)," +
                "teamsEmail VARCHAR(255)," +
                "email VARCHAR(255) UNIQUE" +
                ");";

        String ccLinkTable =
            "CREATE TABLE IF NOT EXISTS cc_links (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "caseId INTEGER NOT NULL," +
            "contactId INTEGER NOT NULL," +
            "type VARCHAR(50) NOT NULL," +
            "FOREIGN KEY(caseId) REFERENCES cases(id) ON DELETE CASCADE," +
            "FOREIGN KEY(contactId) REFERENCES contacts(id) ON DELETE CASCADE" +
            ");";

        String documentsTable =
                "CREATE TABLE IF NOT EXISTS documents (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title VARCHAR(255) NOT NULL," +
                "content TEXT" +
                ");";

        String notesTable =
                "CREATE TABLE IF NOT EXISTS notes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title VARCHAR(255) NOT NULL," +
                "text TEXT," +
                "caseId INTEGER," +
                "FOREIGN KEY(caseId) REFERENCES cases(id) ON DELETE CASCADE" +
                ");";

        try (Statement stmt = connection.createStatement()) {

            stmt.execute(casesTable);
            stmt.execute(contactsTable);
            stmt.execute(documentsTable);
            stmt.execute(notesTable);
            stmt.execute(ccLinkTable);

        } catch (SQLException e) {
            System.err.println("Erreur création tables : " + e.getMessage());
        }
    }

    private void dropTables() {

        String dropCcLinks = "DROP TABLE IF EXISTS cc_links;";
        String dropNotes = "DROP TABLE IF EXISTS notes;";
        String dropDocuments = "DROP TABLE IF EXISTS documents;";
        String dropContacts = "DROP TABLE IF EXISTS contacts;";
        String dropCases = "DROP TABLE IF EXISTS cases;";

        try (Statement stmt = connection.createStatement()) {

            stmt.execute(dropCcLinks);
            stmt.execute(dropNotes);
            stmt.execute(dropDocuments);
            stmt.execute(dropContacts);
            // stmt.execute(dropCases);


        } catch (SQLException e) {
            System.err.println("Erreur suppression tables : " + e.getMessage());
        }
    }
}