package autotests.clients;

import com.consol.citrus.TestCaseRunner;
import org.springframework.http.MediaType;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class SwimClient extends DuckClient {

    public void duckSwim(TestCaseRunner runner, String duckId) {
        String path = "/api/duck/action/swim?id=" + duckId;
        runner.$(http()
                .client(duckService)
                .send()
                .get(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

}
