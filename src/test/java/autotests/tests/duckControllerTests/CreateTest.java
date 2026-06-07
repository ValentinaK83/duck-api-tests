package autotests.tests.duckControllerTests;

import autotests.clients.CreateClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckPropertiesResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class CreateTest extends CreateClient {

    @Test(description = "Создание уточки с material = rubber")
    @CitrusTest

    public void successfulCreateMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
//                DuckPropertiesResponse expectedResponse = new DuckPropertiesResponse()
//                .color("yellow")
//                .height(0.03)
//                .id(0L)
//                .material("rubber")
//                .sound("quack")
//                .wingsState("FIXED");
        createDuck(runner, properties);
        validateResponseString(runner, "@isNumber()@", "yellow", 0.03, "rubber", "quack", "FIXED");
//        validateResponsePayload(runner, expectedResponse);
        duckDelete(runner, "${duckId}");
    }

    @Test(description = "Создание уточки с material = wood")
    @CitrusTest
    public void successfulCreateMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("wood")
                .sound("quack")
                .wingsState("FIXED");
//        DuckPropertiesResponse expectedResponse = new DuckPropertiesResponse()
//                .color("yellow")
//                .height(0.03)
//                .id(0L)
//                .material("wood")
//                .sound("quack")
//                .wingsState("FIXED");
        createDuck(runner, properties);
//        validateResponseString(runner, "@isNumber()@", "yellow", 0.03, "wood", "quack", "FIXED");
//        validateResponsePayload(runner, expectedResponse);
        validateResponseResources(runner, "createTest/DuckPropertiesResponse.json");
        duckDelete(runner, "${duckId}");
    }
}