package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.database.DatabaseManager;
import com.model.Case;
import com.model.CcLink;
import com.model.LinkType;

import javafx.application.HostServices;

import com.model.Contact;

public class CaseService {
    public HostServices hostServices;

    public CaseService(){}

    public CaseService(HostServices hostServices){
        this.hostServices = hostServices;
    }

    public List<Case> getCasesFiltered(String filter, Boolean croissant) {
        List<Case> cases = new ArrayList<>();
        String sql;

        if(croissant){
            sql = "SELECT * FROM cases ORDER BY "+filter;
        }
        else{
            sql = "SELECT * FROM cases ORDER BY "+filter+" DESC";
        }

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                cases.add(case1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cases;
    }
    public static List<Case> getCasesStatic() {
        List<Case> cases = new ArrayList<>();
        String sql = "SELECT * FROM cases";

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                cases.add(case1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cases;
    }

    public List<Case> getCases() {
        List<Case> cases = new ArrayList<>();
        String sql = "SELECT * FROM cases";

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                cases.add(case1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cases;
    }
    public void createCase(Case case1) {
        if (alreadyExists(case1.getName())) {
            System.out.println("Erreur : Ce nom d'affaire existe deja.");
            return;
        }
        try {
            String sql = "INSERT INTO cases (name, description, startDate, endDate) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
                pstmt.setString(1, case1.getName());
                pstmt.setString(2, case1.getDescription());
                pstmt.setString(3, case1.getStartDate());
                pstmt.setString(4, case1.getEndDate());
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        System.out.println("Affaire cree avec succes.");
    }
    public void updateCase(Case case1){
        if (findCaseById(case1.getId())==null) {
            System.out.println("Erreur : cette affaire n'existe pas.");
            return;
        }
        String sql = "UPDATE cases SET name = ?, description = ?, startDate = ?, endDate = ? WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, case1.getName());
            pstmt.setString(2, case1.getDescription());
            pstmt.setString(3, case1.getStartDate());
            pstmt.setString(4, case1.getEndDate());
            pstmt.setDouble(5, case1.getId());
            pstmt.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        
        System.out.println("Affaire modifiee avec succes.");
    }

    public void deleteCase(Double id) {
        String sql = "DELETE FROM cases WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setDouble(1, id);
            pstmt.executeUpdate();
            System.out.println("Affaire supprimee avec succes.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Case findCaseById(Double id) {
        String sql = "SELECT * FROM cases WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setDouble(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                return case1;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Case findCaseByName(String name) {
        String sql = "SELECT * FROM cases WHERE name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                return case1;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public static Case findCaseByNameStatic(String name) {
        String sql = "SELECT * FROM cases WHERE name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                return case1;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public static Case findCaseByIdStatic(Double id) {
        String sql = "SELECT * FROM cases WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setDouble(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Case case1 = new Case();
                case1.setId(rs.getDouble("id"));
                case1.setName(rs.getString("name"));
                case1.setDescription(rs.getString("description"));
                case1.setStartDate(rs.getString("startDate"));
                case1.setEndDate(rs.getString("endDate"));
                return case1;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public boolean alreadyExists(String name) {
        String sql = "SELECT * FROM cases WHERE name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public List<CcLink> getCasesContacts(Double caseId) {

        List<CcLink> links = new ArrayList<>();
        String sql = "SELECT * FROM cc_links WHERE caseId = ?";

        try (PreparedStatement pstmt =
                    DatabaseManager.getInstance()
                            .getConnection()
                            .prepareStatement(sql)) {

            pstmt.setDouble(1, caseId);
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

    public Contact getCaseContactById(Double contactId) {

        Contact contact = new Contact();
        String sql = "SELECT * FROM contacts WHERE contact_id = ?";

        try (PreparedStatement pstmt =
                    DatabaseManager.getInstance()
                            .getConnection()
                            .prepareStatement(sql)) {

            pstmt.setDouble(1, contactId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                contact.setId(rs.getDouble("id"));
                contact.setFullName(rs.getString("fullname"));
                contact.setPhoneNumber(rs.getString("phoneNumber"));
                contact.setTeamsEmail(rs.getString("teamsEmail"));
                contact.setEmail(rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contact;
    }
}
