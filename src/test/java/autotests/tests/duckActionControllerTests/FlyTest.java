package autotests.tests.duckActionControllerTests;

import autotests.clients.FlyClient;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/fly")
public class FlyTest extends FlyClient {

    //    Баг: согласно требованиям сообщение должно быть следующего содержания:  “I’m flying”
    @Test(description = "Проверка того, что уточка с существующим id с активными крыльями полетит")
    @CitrusTest
    public void successfulFlyWingsStateActive(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "30");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckFly(runner, id);
        validateResponseString(runner, "{\n" + " \"message\": \"I am flying :)\"\n" + "}");
    }

    //    Баг: согласно требованиям сообщение должно быть следующего содержания:  “I can’t fly”
    @Test(description = "Проверка того, что уточка с существующим id со связанными крыльями не может летать")
    @CitrusTest
    public void successfulFlyWingsStateFixed(@Optional @CitrusResource TestCaseRunner runner) {
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("I can not fly :C");
        String id = runner.variable("duckId", "31");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'wood', 'quack', 'FIXED');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckFly(runner, id);
        validateResponsePayload(runner, expectedResponse);
    }

    //    Баг: согласно требованиям у параметра wingsState нет состояния UNDEFINED
    @Test(description = "Проверка того, что у уточки с существующим id с крыльями в неопределенном состоянии крылья не будут обнаружены")
    @CitrusTest
    public void successfulFlyWingsStateUndefined(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "32");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'UNDEFINED');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckFly(runner, id);
        validateResponseResources(runner, "flyTest/DuckMessageFlyResponse.json");
    }
}
