package autotests.tests.duckActionController;

import autotests.clients.PropertiesClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class PropertiesTest extends PropertiesClient {

    @Test(description = "Проверка того, что в БД есть уточка с нечетным id и материалом material = rubber")
    @CitrusTest
    public void successfulPropertiesTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "17");
        validateResponse(runner, "{\n" +
                "\"color\": \"" + "yellow" + "\",\n" +
                "\"height\": " + 0.03 + ",\n" +
                "\"material\": \"" + "rubber" + "\",\n" +
                "\"sound\": \"" + "quack" + "\",\n" +
                "\"wingsState\": \"" + "ACTIVE" + "\"\n" + "}");
    }

    @Test(description = "Проверка того, что в БД есть уточка с четным id и материалом material = wood")
    @CitrusTest
    public void successfulPropertiesTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "18");
        validateResponse(runner, "{\n" +
                "\"color\": \"" + "yellow" + "\",\n" +
                "\"height\": " + 0.03 + ",\n" +
                "\"material\": \"" + "wood" + "\",\n" +
                "\"sound\": \"" + "quack" + "\",\n" +
                "\"wingsState\": \"" + "ACTIVE" + "\"\n" + "}");
    }
}
