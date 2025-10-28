import de.bitbright.respify.Respify;
import de.bitbright.respify.RespifyBuilder;
import de.bitbright.respify.TimeStampFormat;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ResponseTest {
    @Test
    public void codeShouldBe200() {
        ResponseEntity<Respify> okayResponse = new RespifyBuilder().ok()
                .message("Okay Response")
                .timestamp(TimeStampFormat.DMY)
                .data(null)
                .build();

        assertEquals(200, okayResponse.getStatusCode().value());
    }

    @Test
    public void codeShouldBe201() {
        ResponseEntity<Respify> createdResponse = new RespifyBuilder().created()
                .message("Created Response")
                .timestamp(TimeStampFormat.DMY)
                .data(Arrays.asList("1", "2", "3"))
                .build();

        assertEquals(201, createdResponse.getStatusCode().value());
    }

    @Test
    public void checkForDMYTimestamp() {
        ResponseEntity<Respify> dmyResponse = new RespifyBuilder().ok()
                .message("Response Okayy")
                .timestamp(TimeStampFormat.DMY)
                .data(null)
                .build();

        boolean isDmy = dmyResponse.getBody().getTimestamp().matches("(\\d{2}\\.\\d{2}\\.\\d{4} - \\d{2}:\\d{2}:\\d{2})");

        assertTrue(isDmy);
    }
}