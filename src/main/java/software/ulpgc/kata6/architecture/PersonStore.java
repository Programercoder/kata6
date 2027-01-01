package software.ulpgc.kata6.architecture;

import java.io.Closeable;
import java.util.List;

public interface PersonStore extends Closeable {
    List<Person> loadAll() throws Exception;
    void add (Person person) throws Exception;

}
