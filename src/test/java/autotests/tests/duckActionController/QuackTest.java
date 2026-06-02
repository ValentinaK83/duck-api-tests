package autotests.tests.duckActionController;

import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class QuackTest extends TestNGCitrusSpringSupport {

    @Test(description = "Проверка того, что уточка c нечётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        duckQuack(runner, "39", "2", "3");
        validateResponse(runner, "{\n" + " \"sound\": \"quack-quack, quack-quack, quack-quack\"\n" + "}");
    }

    @Test(description = "Проверка того, что уточка c чётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        duckQuack(runner, "40", "3", "2");
        validateResponse(runner, "{\n" + " \"sound\": \"quack-quack-quack, quack-quack-quack\"\n" + "}");
    }

    public void duckQuack(TestCaseRunner runner, String id, String repetitionCount, String soundCount) {
        runner.$(
                http()
                        .client("http://localhost:2222")
                        .send()
                        .get("/api/duck/action/quack")
                        .queryParam("id", id)
                        .queryParam("repetitionCount", repetitionCount)
                        .queryParam("soundCount", soundCount));
    }

    public void validateResponse(TestCaseRunner runner, String responseMessage) {
        runner.$(
                http()
                        .client("http://localhost:2222")
                        .receive()
                        .response(HttpStatus.OK)
                        .message()
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .body(responseMessage));
    }
}
