package com.bs.exp4.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {
    private static String dbUrl = "jdbc:mysql://localhost:3306/bs_exp4?useUnicode=true&characterEncoding=utf-8";
    private static String dbUser = "root";
    private static String dbPwd = "123456";
    private static String jdbcName = "com.mysql.cj.jdbc.Driver";

    private DbUtil() {
    }

    public static String getDbUrl() {
        return dbUrl;
    }

    public static void setDbUrl(String dbUrl) {
        DbUtil.dbUrl = dbUrl;
    }

    public static String getDbUser() {
        return dbUser;
    }

    public static void setDbUser(String dbUser) {
        DbUtil.dbUser = dbUser;
    }

    public static void setDbPwd(String dbPwd) {
        DbUtil.dbPwd = dbPwd;
    }

    public static String getJdbcName() {
        return jdbcName;
    }

    public static void setJdbcName(String jdbcName) {
        DbUtil.jdbcName = jdbcName;
    }

    // 获取数据库连接
    public static Connection getConn() throws ClassNotFoundException, SQLException {
        Class.forName(jdbcName);
        return DriverManager.getConnection(dbUrl, dbUser, dbPwd);
    }

    public static void closeCon(Connection con) throws Exception {
        try {
            if (con != null) {
                con.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("提示" + e);
        }
    }

}