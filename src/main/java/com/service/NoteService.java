package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.database.DatabaseManager;
import com.model.Note;

public class NoteService {

    public List<Note> getNotes() {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT * FROM notes";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Note note = new Note();
                note.setId(rs.getDouble("id"));
                note.setTitle(rs.getString("title"));
                note.setText(rs.getString("text"));
                note.setCaseId(rs.getDouble("caseId"));
                notes.add(note);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notes;
    }

    public void createNote(Note note) {

        String sql = "INSERT INTO notes (title, text, caseId) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, note.getTitle());
            pstmt.setString(2, note.getText());
            pstmt.setDouble(3, note.getCaseId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Note creee avec succes.");
    }

    public void updateNote(Note note) {

        if (findNoteById(note.getId()) == null) {
            System.out.println("Erreur : cette note n'existe pas.");
            return;
        }

        String sql = "UPDATE notes SET title = ?, text = ?, caseId = ? WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, note.getTitle());
            pstmt.setString(2, note.getText());
            pstmt.setDouble(3, note.getCaseId());
            pstmt.setDouble(4, note.getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Note modifiee avec succes.");
    }

    public void deleteNote(Double id) {

        String sql = "DELETE FROM notes WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, id);
            pstmt.executeUpdate();

            System.out.println("Note supprimee avec succes.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Note findNoteById(Double id) {

        String sql = "SELECT * FROM notes WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Note note = new Note();
                note.setId(rs.getDouble("id"));
                note.setTitle(rs.getString("title"));
                note.setText(rs.getString("text"));
                note.setCaseId(rs.getDouble("caseId"));
                return note;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public List<Note> getNotesByCaseId(double caseId) {

        List<Note> notes = new ArrayList<>();
        String sql = "SELECT * FROM notes WHERE caseId = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, caseId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Note note = new Note();
                note.setId(rs.getDouble("id"));
                note.setTitle(rs.getString("title"));
                note.setText(rs.getString("text"));
                note.setCaseId(rs.getDouble("caseId"));
                notes.add(note);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notes;
    }
}
