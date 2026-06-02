package autotests.tests.duckController;

import autotests.clients.CreateClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class CreateTest extends CreateClient {

    @Test(description = "Создание уточки с material = rubber")
    @CitrusTest
    public void successfulCreateTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "FIXED");
        validateResponse(runner, "{\n" +
                "\"id\": \"" + "@isNumber()@" + "\",\n" +
                "\"color\": \"" + "yellow" + "\",\n" +
                "\"height\": " + 0.03 + ",\n" +
                "\"material\": \"" + "rubber" + "\",\n" +
                "\"sound\": \"" + "quack" + "\",\n" +
                "\"wingsState\": \"" + "FIXED" + "\"\n" + "}");
    }

    @Test(description = "Создание уточки с material = wood")
    @CitrusTest
    public void successfulCreateTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "wood", "quack", "FIXED");
        validateResponse(runner, "{\n" +
                "\"id\": \"" + "@isNumber()@" + "\",\n" +
                "\"color\": \"" + "yellow" + "\",\n" +
                "\"height\": " + 0.03 + ",\n" +
                "\"material\": \"" + "wood" + "\",\n" +
                "\"sound\": \"" + "quack" + "\",\n" +
                "\"wingsState\": \"" + "FIXED" + "\"\n" + "}");
    }
}