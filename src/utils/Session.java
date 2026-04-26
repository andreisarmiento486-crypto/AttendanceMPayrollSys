/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author Andrei
 */
public class Session {
     private static int currentUserId;
    private static String currentRole;

    public static void setSession(int id, String role) {
        currentUserId = id;
        currentRole = role;
    }
    public static int getCurrentUserId() { return currentUserId; }
    public static String getCurrentRole() { return currentRole; }
    
}
