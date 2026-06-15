package autotests.clients;

import com.consol.citrus.TestCaseRunner;
import org.springframework.http.MediaType;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class QuackClient extends DuckClient {

    public void duckQuack(TestCaseRunner runner, String duckId, String repetitionCount, String soundCount) {
        String path = "/api/duck/action/quack?id=" + duckId + "&repetitionCount=" + repetitionCount + "&soundCount=" + soundCount;
        runner.$(http()
                .client(duckService)
                .send()
                .get(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

}

