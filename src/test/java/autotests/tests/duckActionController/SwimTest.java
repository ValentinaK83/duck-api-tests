package autotests.tests.duckActionController;

import autotests.clients.SwimClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class SwimTest extends SwimClient {

    @Test(description = "Проверка того, что уточка с существующим id поплыла")
    @CitrusTest
    public void successfulSwimTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "FIXED");
        String id = getDuckId(runner);
        duckSwim(runner, id);
        validateResponseTestOne(runner, "{\n" + " \"message\": \"I'm swimming\"\n" + "}");
    }

    @Test(description = "Проверка того, что уточка с несуществующим id не поплыла")
    @CitrusTest
    public void successfulSwimTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        duckSwim(runner, "9999");
        validateResponseTestTwo(runner, "{\n" + " \"message\": \"Paws are not found ((((\"\n" + "}");
    }
}
