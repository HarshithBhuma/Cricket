package com.serv;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Player extends HttpServlet {

	Connection conn = null;
	PreparedStatement ps = null;

	public void init(ServletConfig config) {
		try {
			conn = DatabaseConnection.getConnection();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String playerName = request.getParameter("Player");
		int age = Integer.parseInt(request.getParameter("age"));
		int runs = Integer.parseInt(request.getParameter("runs"));

		PrintWriter pw = response.getWriter();

		String sql = "insert into Player(player_name,age,runs) values(?,?,?)";

		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, playerName);
			ps.setInt(2, age);
			ps.setInt(3, runs);
			int ex = ps.executeUpdate();

			if (ex != 0) {
				pw.println("<html><body bgcolor = 'red'><h1 align='center'> Added </h1> </body> </html>");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void destroy() {
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
