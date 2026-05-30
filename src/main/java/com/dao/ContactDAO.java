package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.ContactRequest;

public class ContactDAO {

	public boolean saveContact(ContactRequest contact) {

		String sql = "INSERT INTO contact_requests(name, email, message) VALUES(?,?,?)";

		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, contact.getName());
			ps.setString(2, contact.getEmail());
			ps.setString(3, contact.getMessage());

			int rows = ps.executeUpdate();

			conn.close();

			if (rows > 0) {
				return true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	public List<ContactRequest> getActiveRequests() {

		List<ContactRequest> list = new ArrayList<>();

		String sql = "SELECT * FROM contact_requests WHERE is_archived = false ORDER BY id DESC";

		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				ContactRequest contact = new ContactRequest();

				contact.setId(rs.getInt("id"));
				contact.setName(rs.getString("name"));
				contact.setEmail(rs.getString("email"));
				contact.setMessage(rs.getString("message"));
				contact.setArchived(rs.getBoolean("is_archived"));

				list.add(contact);
			}

			conn.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public List<ContactRequest> getArchivedRequests() {

		List<ContactRequest> list = new ArrayList<>();

		String sql = "SELECT * FROM contact_requests WHERE is_archived = true ORDER BY id DESC";

		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				ContactRequest contact = new ContactRequest();

				contact.setId(rs.getInt("id"));
				contact.setName(rs.getString("name"));
				contact.setEmail(rs.getString("email"));
				contact.setMessage(rs.getString("message"));
				contact.setArchived(rs.getBoolean("is_archived"));

				list.add(contact);
			}

			conn.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public boolean archiveRequest(int id) {

		String sql = "UPDATE contact_requests SET is_archived = true WHERE id = ?";

		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			conn.close();

			if (rows > 0) {
				return true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}
}