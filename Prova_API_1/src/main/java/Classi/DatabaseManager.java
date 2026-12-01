package Classi;

import com.google.gson.Gson;

import java.io.IOException;
import java.sql.*;
import java.sql.Types;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class DatabaseManager {
    private String url = "jdbc:sqlite:PokeDatabase.db";
    private Connection connection;

    public DatabaseManager() {
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.err.println("Errore: " + e.getMessage());
            return;
        }

        println("Database creato con successo!");

        creaTabellaPokemonSeNonEsiste();
    }

    private void creaTabellaPokemonSeNonEsiste() {
        String sql = """
                CREATE TABLE IF NOT EXISTS Pokemon(
                id INTEGER PRIMARY KEY,
                nome TEXT NOT NULL,
                types TEXT
                );
                """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            System.err.println("Errore: " + e.getMessage());
        }
    }

    public void inserisciPokemon(String nome) {
        String sql = """
                SELECT *
                FROM Pokemon p
                WHERE p.nome = ?;
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nome);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                println("Pokemon presente nella cache!");
                return;
            }
        } catch (Exception e) {
            System.err.println("Errore: " + e.getMessage());
        }

        API api = new API();
        Pokemon pokemon;
        try {
            pokemon = api.getPokemonByName(nome);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String sql2 = """
                INSERT INTO Pokemon (id, nome, type1, type2)
                VALUES (?,?,?,?);
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql2))
        {
            ps.setInt(1,pokemon.id());
            ps.setString(2,pokemon.name());
            ps.setString(3,pokemon.types().getFirst().type().name());
            if(pokemon.types().size() > 1 )
                ps.setString(4,pokemon.types().getLast().type().name());
            else
                ps.setNull(4, Types.VARCHAR);
            ps.executeUpdate();
        } catch (Exception e) {
            System.err.println("Erorre: " + e.getMessage());
        }
    }
}