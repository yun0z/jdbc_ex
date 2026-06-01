package org.scoula.jdbc_ex;

import org.junit.jupiter.api.Test;
import org.scoula.jdbc_ex.common.JDBCUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class ConnectionTest {

    //db 연결 테스트 메소드 정의해주면 됨
    //메소드 단위로 기능을 테스트 해볼 수 있음 (junit 라이브러리 사용)
    @Test
    public void testConnection () throws ClassNotFoundException, SQLException {
        // jdbc 단계 별로 테스트
        // 1. jdbc 드라이버 새팅(로딩), jdbc connecter
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("1. jdbc 세팅 성공");
        String url ="jdbc:mysql://127.0.0.1:3306/jdbc_ex";
        String id = "scoula";
        String password = "1234";
        Connection conn = DriverManager.getConnection(url , id, password);
        System.out.println("2. DB 연결 성공");
        conn.close();

    }
    @Test
    public void testConnection2() throws SQLException {
        Connection con = JDBCUtil.getConnection();
        JDBCUtil.close();
    }
}
