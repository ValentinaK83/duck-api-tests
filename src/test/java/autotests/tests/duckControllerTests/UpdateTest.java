package autotests.tests.duckControllerTests;

import autotests.clients.UpdateClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class UpdateTest extends UpdateClient {

    @Test(description = "Проверка возможности изменения цвета и высоты уточки")
    @CitrusTest
    public void successfulUpdateColorHeight(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("Duck with id = ${duckId} is updated");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckUpdate(runner, id, "red", "1.2", "rubber", "quack", "ACTIVE");
//        validateResponseString(runner, HttpStatus.OK, "{\n" + " \"message\": \"Duck with id = ${duckId} is updated\"\n" + "}");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
//        validateResponseResources(runner, HttpStatus.OK, "updateTest/DuckMessageUpdateResponse.json");
        duckDelete(runner, id);
    }

    //    Баг: согласно требованиям параметр sound должен оставаться неизменным
    @Test(description = "Проверка возможности изменения цвета и звука уточки")
    @CitrusTest
    public void successfulUpdateColorSound(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
//        DuckMessageResponse expectedResponse = new DuckMessageResponse()
//                .message("Duck with id = ${duckId} is updated");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckUpdate(runner, id, "blue", "0.03", "rubber", "meow", "FIXED");
//        validateResponseString(runner, HttpStatus.OK, "{\n" + " \"message\": \"Duck with id = ${duckId} is updated\"\n" + "}");
//        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
        validateResponseResources(runner, HttpStatus.OK, "updateTest/DuckMessageUpdateResponse.json");
        duckDelete(runner, id);
    }
}
