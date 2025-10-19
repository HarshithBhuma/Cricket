package com.serv;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class OdiRuns extends HttpServlet {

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

		String playerName = request.getParameter("playerName");
		String sql = "select * from player where player_name =?";

		PrintWriter pw = response.getWriter();
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, playerName);
			ResultSet rs = ps.executeQuery();

			if (rs.next())
				response.sendRedirect("./index.html?msg=record exists");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
