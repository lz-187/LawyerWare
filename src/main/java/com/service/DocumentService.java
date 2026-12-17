package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.database.DatabaseManager;
import com.model.DocumentObject;

public class DocumentService {

    public List<DocumentObject> getDocuments() {
        List<DocumentObject> documents = new ArrayList<>();
        String sql = "SELECT * FROM documents";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                DocumentObject document = new DocumentObject();
                document.setId(rs.getDouble("id"));
                document.setTitle(rs.getString("title"));
                document.setContent(rs.getString("content"));
                documents.add(document);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return documents;
    }

    public void createDocument(DocumentObject document) {

        String sql = "INSERT INTO documents (title, content) VALUES (?, ?)";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, document.getTitle());
            pstmt.setString(2, document.getContent());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Document cree avec succes.");
    }

    public void updateDocument(DocumentObject document) {

        if (findDocumentById(document.getId()) == null) {
            System.out.println("Erreur : ce document n'existe pas.");
            return;
        }

        String sql = "UPDATE documents SET title = ?, content = ? WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, document.getTitle());
            pstmt.setString(2, document.getContent());
            pstmt.setDouble(3, document.getId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Document modifie avec succes.");
    }

    public void deleteDocument(Double id) {

        String sql = "DELETE FROM documents WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, id);
            pstmt.executeUpdate();

            System.out.println("Document supprime avec succes.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public DocumentObject findDocumentById(Double id) {

        String sql = "SELECT * FROM documents WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                DocumentObject document = new DocumentObject();
                document.setId(rs.getDouble("id"));
                document.setTitle(rs.getString("title"));
                document.setContent(rs.getString("content"));
                return document;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}