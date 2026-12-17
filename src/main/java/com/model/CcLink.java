package com.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;

public class CcLink {
    private Double id;
    private Double caseId;
    private Double contactId;
    private LinkType type;

    public CcLink(){}

    public CcLink(Double id, Double caseId, Double contactId, LinkType type) {
        this.id = id;
        this.caseId = caseId;
        this.contactId = contactId;
        this.type = type;
    }

    public Double getId() {
        return id;
    }

    public void setId(Double id) {
        this.id = id;
    }

    public Double getCaseId() {
        return caseId;
    }

    public void setCaseId(Double caseId) {
        this.caseId = caseId;
    }

    public Double getContactId() {
        return contactId;
    }

    public void setContactId(Double contactId) {
        this.contactId = contactId;
    }

    public LinkType getType() {
        return type;
    }

    public void setType(LinkType type) {
        this.type = type;
    }

    public void save(){
        String checkSql = "SELECT id FROM cc_links WHERE caseId = ? AND contactId = ? AND type = ?";

        try (PreparedStatement checkStmt =
                    DatabaseManager.getInstance().getConnection().prepareStatement(checkSql)) {

            checkStmt.setDouble(1, this.getId());
            checkStmt.setDouble(2, this.getContactId());
            checkStmt.setString(3, this.getType().toString());

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                System.out.println("Erreur : ce lien existe deja.");
                return;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        String insertSql = "INSERT INTO cc_links (caseId, contactId, type) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt =
                    DatabaseManager.getInstance().getConnection().prepareStatement(insertSql)) {

            pstmt.setDouble(1, this.getCaseId());
            pstmt.setDouble(2, this.getContactId());
            pstmt.setString(3, this.getType().toString());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        System.out.println("Lien cree avec succes.");
    }
    
    public void delete(){
        
    }
}
