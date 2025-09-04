package tareas.fullstack.peliculas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

//  genero este ping para comprobar conexion con Bd Cloud
@Component
public class DbPing implements CommandLineRunner {

    private final JdbcTemplate jdbc;

    public DbPing(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void run(String... args) {
        String version = jdbc.queryForObject(
            "select banner from v$version where rownum = 1",
            String.class
        );
        System.out.println("✅ Conexión OK → " + version);
    }
}
