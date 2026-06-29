package com.miniuber.javaapp.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {

	private DatabaseUtility() {}

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}
	}

	public static Connection getConnection() {

		Connection connection = null;

		try {

			connection = DriverManager.getConnection(Constants.CONNECTION_URL, Constants.DB_USERNAME,
					Constants.DB_PASSWORD);

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return connection;
	}

	public static Statement createStatement(Connection connection) {

		Statement statement = null;

		try {

			statement = connection.createStatement();

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return statement;
	}

	public static int executeDml(Statement statement, String sqlQuery) {

		int rowsAffected = 0;

		try {

			rowsAffected = statement.executeUpdate(sqlQuery);

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return rowsAffected;
	}

	public static PreparedStatement createPreparedStatement(Connection connection, String sqlQuery) {

		PreparedStatement preparedStatement = null;

		try {

			preparedStatement = connection.prepareStatement(sqlQuery);

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return preparedStatement;
	}

	public static int executeDml(PreparedStatement preparedStatement) {

		int rowsAffected = 0;

		try {

			rowsAffected = preparedStatement.executeUpdate();

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return rowsAffected;
	}

	public static ResultSet createResultSet(Statement statement, String sqlQuery) {

		ResultSet resultSet = null;

		try {

			resultSet = statement.executeQuery(sqlQuery);

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return resultSet;
	}

	public static ResultSet createResultSet(PreparedStatement preparedStatement) {

		ResultSet resultSet = null;

		try {

			resultSet = preparedStatement.executeQuery();

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}

		return resultSet;
	}

	public static void closeResultSet(ResultSet resultSet) {

		try {

			if (resultSet != null) {
				resultSet.close();
			}

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}

	public static void closeStatement(Statement statement) {

		try {

			if (statement != null) {
				statement.close();
			}

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}

	public static void closePreparedStatement(PreparedStatement preparedStatement) {

		try {

			if (preparedStatement != null) {
				preparedStatement.close();
			}

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}

	public static void closeConnection(Connection connection) {

		try {

			if (connection != null) {
				connection.close();
			}

		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
}