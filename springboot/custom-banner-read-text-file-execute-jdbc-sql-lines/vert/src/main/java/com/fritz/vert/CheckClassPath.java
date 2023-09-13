package com.fritz.vert;

public class CheckClassPath {
    public static String getRuntimeClassPath(){
        String classpath = System.getProperty("java.class.path");
        return classpath;
    }

    public static boolean isPresentInProject(String jdbcDriverClass){
        try {
            // Try to load the Vertica JDBC driver class
            Class.forName(jdbcDriverClass);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
