package software.ulpgc.kata6;

import software.ulpgc.kata6.architecture.Person;
import software.ulpgc.kata6.architecture.PersonStore;
import software.ulpgc.kata6.infrastructure.RandomPersonStore;
import software.ulpgc.kata6.infrastructure.SqlitePersonStore;

import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    static void main() throws Exception {
        try (PersonStore source = new RandomPersonStore(5);
             PersonStore target= SqlitePersonStore.createWith(new File("db/sqlite/people.db"));
        ){
            for (Person person : source.loadAll()){
                target.add(person);
            }
            for (Person person :target.loadAll()){
                System.out.println(person);
            }
        }
    }

    private static Person toPerson(ResultSet resultSet) throws SQLException {
        return new Person(
                resultSet.getInt("id"),
                resultSet.getString("name")
        );
    }
}
