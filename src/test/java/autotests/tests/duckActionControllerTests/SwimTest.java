package autotests.tests.duckActionControllerTests;

import autotests.clients.SwimClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class SwimTest extends SwimClient {

    //    баг: уточка с существующим id не находится
    @Test(description = "Проверка того, что уточка с существующим id поплыла")
    @CitrusTest
    public void successfulSwimRealId(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("Paws are not found ((((");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckSwim(runner, id);
//        validateResponseString(runner, HttpStatus.NOT_FOUND, "{\n" + " \"message\": \"Paws are not found ((((\"\n" + "}");
        validateResponsePayload(runner, HttpStatus.NOT_FOUND, expectedResponse);
        duckDelete(runner, id);
    }


    @Test(description = "Проверка того, что уточка с несуществующим id не поплыла")
    @CitrusTest
    public void successfulSwimUnrealId(@Optional @CitrusResource TestCaseRunner runner) {
//        DuckMessageResponse expectedResponse = new DuckMessageResponse()
//                .message("Paws are not found ((((");
        duckSwim(runner, "9999");
//        validateResponseString(runner, HttpStatus.NOT_FOUND, "{\n" + " \"message\": \"Paws are not found ((((\"\n" + "}");
//        validateResponsePayload(runner, HttpStatus.NOT_FOUND, expectedResponse);
        validateResponseResources(runner, HttpStatus.NOT_FOUND, "swimTest/DuckMessageSwimResponse.json");
    }
}
