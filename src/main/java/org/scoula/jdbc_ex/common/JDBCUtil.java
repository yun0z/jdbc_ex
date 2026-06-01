package org.scoula.jdbc_ex.common;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCUtil {
    // tdd 로 먼저 테스트 -> 나중에 정확한 코드로 구현하자 !
    // crud 할 때, jdbc 1-2단계는 항상 필요함
    static Connection con =null;
    static {
        Properties properties = new Properties();
        try {
            properties.load(JDBCUtil.class.getResourceAsStream("/application.properties"));
            String driver = properties.getProperty("driver");
            String url = properties.getProperty("url");
            String id = properties.getProperty("id");
            String password = properties.getProperty("password");
            Class.forName(driver);
            con = DriverManager.getConnection(url,id,password);
        } catch (IOException | SQLException | ClassNotFoundException e) {
            System.out.println("예외처리함");
        }
    }
    // 메서드를 new 로 객체 생성하지 않고,
    // 바로 호출해서 사용하고 싶으면
    // 메소드 리턴 앞에 static 을 붙여라
    // 원할 때 호출 가능
    public static Connection getConnection(){
        return con;
    }
    public static void close() throws SQLException {
        if(con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            con = null;
        }
    }

}
