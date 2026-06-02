package autotests.tests.duckActionController;

import autotests.clients.FlyClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class FlyTest extends FlyClient {

    @Test(description = "Проверка того, что уточка с существующим id с активными крыльями полетит")
    @CitrusTest
    public void successfulFlyTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "ACTIVE");
        String id = getDuckId(runner);
        duckFly(runner, id);
        validateResponse(runner, "{\n" + " \"message\": \"I am flying :)\"\n" + "}");
    }

    @Test(description = "Проверка того, что уточка с существующим id со связанными крыльями не может летать")
    @CitrusTest
    public void successfulFlyTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "FIXED");
        String id = getDuckId(runner);
        duckFly(runner, id);
        validateResponse(runner, "{\n" + " \"message\": \"I can not fly :C\"\n" + "}");
    }

    @Test(description = "Проверка того, что у уточки с существующим id с крыльями в неопределенном состоянии крылья не будут обнаружены")
    @CitrusTest
    public void successfulFlyTestThree(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "UNDEFINED");
        String id = getDuckId(runner);
        duckFly(runner, id);
        validateResponse(runner, "{\n" + " \"message\": \"Wings are not detected :(\"\n" + "}");
    }
}
