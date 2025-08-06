package org.example;

import java.sql.SQLException;

public class EtoNullAndThrow {
    private static void checkData() throws SQLException {
        try {
            throw new SQLException();
        } catch (Exception e) {
//            throw e;
        }
    }

    public static void main(String[] args) {

        StringBuilder s = new StringBuilder();
        s.append("<UNK>");
        try {
            checkData(); //Line 17
            System.out.println(null == "");
            System.out.println( "" == null);
            System.out.println( "" == "");
            System.out.println("" + null);
            System.out.println(null + "");
        } catch(SQLException e) {
            System.out.println("NOT AVAILABLE");
        }
    }
}