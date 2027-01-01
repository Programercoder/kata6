package software.ulpgc.kata6;

import software.ulpgc.kata6.architecture.Person;
import software.ulpgc.kata6.architecture.PersonStore;
import software.ulpgc.kata6.infrastructure.MySqlPersonStore;
import software.ulpgc.kata6.infrastructure.RandomPersonStore;
import software.ulpgc.kata6.infrastructure.SqlitePersonStore;

import java.io.File;
import java.sql.*;

public class Main {
    static void main() throws Exception {
        try (PersonStore source = new RandomPersonStore(3);
             PersonStore target = MySqlPersonStore.createWith("//localhost:3306/people", "user", "1234");)
        {
            for (Person person : source.loadAll()) {
                target.add(person);
            }
            for (Person person :target.loadAll()){
                System.out.println(person);
            }
        }
    }

}