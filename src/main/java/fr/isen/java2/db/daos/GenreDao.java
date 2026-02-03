package fr.isen.java2.db.daos;

import java.net.CookieHandler;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import fr.isen.java2.db.entities.Genre;


public class GenreDao {

	public List<Genre> listGenres() {
		List<Genre> listOfGenres = new ArrayList<Genre>();
		try(Connection connection = DriverManager.getConnection("jdbc:sqlite:sqlite.db")){
			try(Statement statement = connection.createStatement()){
				try(ResultSet results = statement.executeQuery("SELECT * FROM genre")){
					while(results.next()){
						Genre genre = new Genre(
								results.getInt("idgenre"),
								results.getString("name")
						);
						listOfGenres.add(genre);
					}
				}
			}
			return listOfGenres;
		}catch(SQLException e){
			throw new RuntimeException("DB error occurred",e);
		}
	}

	public Optional<Genre> getGenre(String name) {
		try(Connection connection = DriverManager.getConnection("jdbc:sqlite:sqlite.db")){
			try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM genre WHERE name=?")){
				statement.setString(1, name);
				try(ResultSet results = statement.executeQuery()){
					if(results.next()){
						Genre genre = new Genre(
								results.getInt("idgenre"),
								results.getString("name")
						);
						return Optional.of(genre);
					}
				}
			}
		}catch(SQLException e){
			throw new RuntimeException("DB error occurred",e);
		}
		return Optional.empty();
	}

	public void addGenre(String name) {
		try(Connection connection = DriverManager.getConnection("jdbc:sqlite:sqlite.db")){
			try(PreparedStatement statement = connection.prepareStatement("INSERT INTO genre(name) VALUES(?)")){
				statement.setString(1, name);
				statement.executeUpdate();


			}
		}catch(SQLException e){
			throw new RuntimeException("DB error occurred",e);
		}
	}
}
