package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.database.DatabaseManager;
import com.model.*;

import javafx.application.HostServices;

public class ContactService {
    public HostServices hostServices;

    public ContactService(){}

    public ContactService(HostServices hostServices){
        this.hostServices = hostServices;
    }
    
    public List<Contact> getContactsLike(String word){
        List<Contact> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts WHERE fullName LIKE '%"+word+"%'";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getDouble("id"));
                contact.setFullName(rs.getString("fullName"));
                contact.setPhoneNumber(rs.getString("phoneNumber"));
                contact.setTeamsEmail(rs.getString("teamsEmail"));
                contact.setEmail(rs.getString("email"));
                contacts.add(contact);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contacts;
    }

    public static List<Contact> getContacts() {
        List<Contact> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getDouble("id"));
                contact.setFullName(rs.getString("fullName"));
                contact.setPhoneNumber(rs.getString("phoneNumber"));
                contact.setTeamsEmail(rs.getString("teamsEmail"));
                contact.setEmail(rs.getString("email"));
                contacts.add(contact);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contacts;
    }

    public List<Contact> getContactsFiltered(String filter, Boolean croissant) {
        List<Contact> contacts = new ArrayList<>();
        String sql;

        if(croissant){
            sql = "SELECT * FROM contacts ORDER BY "+filter;
        }
        else{
            sql = "SELECT * FROM contacts ORDER BY "+filter+" DESC";
        }

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Contact contact1 = new Contact();
                contact1.setId(rs.getDouble("id"));
                contact1.setFullName(rs.getString("fullName"));
                contact1.setPhoneNumber(rs.getString("phoneNumber"));
                contact1.setTeamsEmail(rs.getString("teamsEmail"));
                contact1.setEmail(rs.getString("email"));
                contacts.add(contact1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contacts;
    }

    public void createContact(Contact contact) {

        if (alreadyExists(contact.getEmail())) {
            System.out.println("Erreur : cet email existe deja.");
            return;
        }

        String sql = "INSERT INTO contacts (fullName, phoneNumber, teamsEmail, email) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, contact.getFullName());
            pstmt.setString(2, contact.getPhoneNumber());
            pstmt.setString(3, contact.getTeamsEmail());
            pstmt.setString(4, contact.getEmail());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Contact cree avec succes.");
    }

    public void updateContact(Contact contact) {

        if (findContactById(contact.getId()) == null) {
            System.out.println("Erreur : ce contact n'existe pas.");
            return;
        }

        String sql = "UPDATE contacts SET fullName = ?, phoneNumber = ?, teamsEmail = ?, email = ? WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, contact.getFullName());
            pstmt.setString(2, contact.getPhoneNumber());
            pstmt.setString(3, contact.getTeamsEmail());
            pstmt.setString(4, contact.getEmail());
            pstmt.setDouble(5, contact.getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Contact modifie avec succes.");
    }

    public void deleteContact(Double id) {

        String sql = "DELETE FROM contacts WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, id);
            pstmt.executeUpdate();

            System.out.println("Contact supprime avec succes.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Contact findContactById(Double id) {

        String sql = "SELECT * FROM contacts WHERE id = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setDouble(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getDouble("id"));
                contact.setFullName(rs.getString("fullName"));
                contact.setPhoneNumber(rs.getString("phoneNumber"));
                contact.setTeamsEmail(rs.getString("teamsEmail"));
                contact.setEmail(rs.getString("email"));
                return contact;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static Contact findContactByEmail(String email) {

        String sql = "SELECT * FROM contacts WHERE email = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getDouble("id"));
                contact.setFullName(rs.getString("fullName"));
                contact.setPhoneNumber(rs.getString("phoneNumber"));
                contact.setTeamsEmail(rs.getString("teamsEmail"));
                contact.setEmail(rs.getString("email"));
                return contact;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public Contact findContactByFullName(String fullName) {

        String sql = "SELECT * FROM contacts WHERE fullName = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, fullName);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getDouble("id"));
                contact.setFullName(rs.getString("fullName"));
                contact.setPhoneNumber(rs.getString("phoneNumber"));
                contact.setTeamsEmail(rs.getString("teamsEmail"));
                contact.setEmail(rs.getString("email"));
                return contact;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public boolean alreadyExists(String email) {

        String sql = "SELECT * FROM contacts WHERE email = ?";

        try (PreparedStatement pstmt =
                     DatabaseManager.getInstance()
                             .getConnection()
                             .prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public List<CcLink> getContactsCases(Double contactId) {

    List<CcLink> links = new ArrayList<>();
    String sql = "SELECT * FROM cc_links WHERE contactId = ?";

    try (PreparedStatement pstmt =
                 DatabaseManager.getInstance()
                         .getConnection()
                         .prepareStatement(sql)) {

        pstmt.setDouble(1, contactId);
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            CcLink link = new CcLink();
            link.setId(rs.getDouble("id"));
            link.setCaseId(rs.getDouble("caseId"));
            link.setContactId(rs.getDouble("contactId"));
            link.setType(LinkType.valueOf(rs.getString("type")));
            links.add(link);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return links;
}
}
