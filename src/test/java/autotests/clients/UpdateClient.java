package autotests.clients;

import com.consol.citrus.TestCaseRunner;
import org.springframework.http.MediaType;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class UpdateClient extends DuckClient {

    public void duckUpdate(TestCaseRunner runner, String duckId, String color, String height, String material, String sound, String wingsState) {
        String path = "/api/duck/update?id=" + duckId + "&color=" + color + "&height=" + height + "&material=" + material + "&sound=" + sound + "&wingsState=" + wingsState;
        runner.$(http()
                .client(duckService)
                .send()
                .put(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

}
