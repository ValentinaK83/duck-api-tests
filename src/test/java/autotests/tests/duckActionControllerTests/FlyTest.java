package autotests.tests.duckActionControllerTests;

import autotests.clients.FlyClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class FlyTest extends FlyClient {

    //    Баг: согласно требованиям сообщение должно быть следующего содержания:  “I’m flying”
    @Test(description = "Проверка того, что уточка с существующим id с активными крыльями полетит")
    @CitrusTest
    public void successfulFlyWingsStateActive(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "2");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'ACTIVE');";
        updateDatabase(runner, sqlInsert);
        duckFly(runner, id);
        validateResponseString(runner, "{\n" + " \"message\": \"I am flying :)\"\n" + "}");
        duckDelete(runner, id);
    }

    //    Баг: согласно требованиям сообщение должно быть следующего содержания:  “I can’t fly”
    @Test(description = "Проверка того, что уточка с существующим id со связанными крыльями не может летать")
    @CitrusTest
    public void successfulFlyWingsStateFixed(@Optional @CitrusResource TestCaseRunner runner) {
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("I can not fly :C");
        String id = runner.variable("duckId", "3");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'FIXED');";
        updateDatabase(runner, sqlInsert);
        duckFly(runner, id);
        validateResponsePayload(runner, expectedResponse);
        duckDelete(runner, id);
    }

    //    Баг: согласно требованиям у параметра wingsState нет состояния UNDEFINED
    @Test(description = "Проверка того, что у уточки с существующим id с крыльями в неопределенном состоянии крылья не будут обнаружены")
    @CitrusTest
    public void successfulFlyWingsStateUndefined(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "4");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'UNDEFINED');";
        updateDatabase(runner, sqlInsert);
        duckFly(runner, id);
        validateResponseResources(runner, "flyTest/DuckMessageFlyResponse.json");
        duckDelete(runner, id);
    }
}
