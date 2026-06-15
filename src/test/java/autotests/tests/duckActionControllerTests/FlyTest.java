package autotests.tests.duckActionControllerTests;

import autotests.clients.FlyClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class FlyTest extends FlyClient {

    //    Баг: согласно требованиям сообщение должно быть следующего содержания:  “I’m flying”
    @Test(description = "Проверка того, что уточка с существующим id с активными крыльями полетит")
    @CitrusTest
    public void successfulFlyWingsStateActive(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
//        DuckMessageResponse expectedResponse = new DuckMessageResponse()
//                .message("I am flying :)");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckFly(runner, id);
        validateResponseString(runner, HttpStatus.OK, "{\n" + " \"message\": \"I am flying :)\"\n" + "}");
//        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
        duckDelete(runner, id);
    }

    //    Баг: согласно требованиям сообщение должно быть следующего содержания:  “I can’t fly”
    @Test(description = "Проверка того, что уточка с существующим id со связанными крыльями не может летать")
    @CitrusTest
    public void successfulFlyWingsStateFixed(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("I can not fly :C");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckFly(runner, id);
//        validateResponseString(runner, HttpStatus.OK, "{\n" + " \"message\": \"I can not fly :C\"\n" + "}");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
        duckDelete(runner, id);
    }

    //    Баг: согласно требованиям у параметра wingsState нет состояния UNDEFINED
    @Test(description = "Проверка того, что у уточки с существующим id с крыльями в неопределенном состоянии крылья не будут обнаружены")
    @CitrusTest
    public void successfulFlyWingsStateUndefined(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("UNDEFINED");
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("Wings are not detected :(");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckFly(runner, id);
//        validateResponseString(runner, HttpStatus.OK, "{\n" + " \"message\": \"Wings are not detected :(\"\n" + "}");
//        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
        validateResponseResources(runner, HttpStatus.OK, "flyTest/DuckMessageFlyResponse.json");
        duckDelete(runner, id);
    }
}
