package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void parsesQueryString() {
        Map<String, String> q = App.query("marks=75&name=ali");
        assertEquals("75", q.get("marks"));
        assertEquals("ali", q.get("name"));
    }

    @Test
    void emptyQueryGivesEmptyMap() {
        assertTrue(App.query(null).isEmpty());
    }
}
