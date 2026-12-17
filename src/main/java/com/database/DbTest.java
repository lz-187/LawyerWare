package com.database;
import com.service.*;

import java.util.List;

import com.model.*;
public class DbTest {
    public static void testData(){
        ContactService contactService = new ContactService();
        // List<Contact> contacts = List.of(
        //     new Contact("Alice Martin", 101.0, "0612345678", "alice.martin@teams.com", "alice.martin@email.com", null),
        //     new Contact("Lucas Bernard", 102.0, "0623456789", "lucas.bernard@teams.com", "lucas.bernard@email.com", null),
        //     new Contact("Sophie Dubois", 103.0, "0634567890", "sophie.dubois@teams.com", "sophie.dubois@email.com", null),
        //     new Contact("Thomas Leroy", 104.0, "0645678901", "thomas.leroy@teams.com", "thomas.leroy@email.com", null),
        //     new Contact("Emma Moreau", 105.0, "0656789012", "emma.moreau@teams.com", "emma.moreau@email.com", null),
        //     new Contact("Hugo Petit", 106.0, "0667890123", "hugo.petit@teams.com", "hugo.petit@email.com", null),
        //     new Contact("Chloé Garnier", 107.0, "0678901234", "chloe.garnier@teams.com", "chloe.garnier@email.com", null),
        //     new Contact("Nathan Rousseau", 108.0, "0689012345", "nathan.rousseau@teams.com", "nathan.rousseau@email.com", null),
        //     new Contact("Camille Faure", 109.0, "0690123456", "camille.faure@teams.com", "camille.faure@email.com", null),
        //     new Contact("Louis Mercier", 110.0, "0601234567", "louis.mercier@teams.com", "louis.mercier@email.com", null)
        // );

        List<Contact> contacts = contactService.getContactsLike("l");

        System.out.print(contacts.get(0));

    }

    public static void main(String[] args){
        DbTest.testData();
    }
}
