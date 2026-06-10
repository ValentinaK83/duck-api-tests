package autotests.tests.duckControllerTests;

import autotests.clients.UpdateClient;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-controller")
@Feature("Эндпоинт /api/duck/update")
public class UpdateTest extends UpdateClient {

    @Test(description = "Проверка возможности изменения цвета и высоты уточки")
    @CitrusTest
    public void successfulUpdateColorHeight(@Optional @CitrusResource TestCaseRunner runner) {
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("Duck with id = ${duckId} is updated");
        String id = runner.variable("duckId", "7");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckUpdate(runner, id, "red", "1.2", "rubber", "quack", "ACTIVE");
        validateResponsePayload(runner, expectedResponse);
        validateDataInDataBase(runner, id, "red", "1.2", "rubber", "quack", "ACTIVE");
    }

    //    Баг: согласно требованиям параметр sound должен оставаться неизменным
    @Test(description = "Проверка возможности изменения цвета и звука уточки")
    @CitrusTest
    public void successfulUpdateColorSound(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "9");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'FIXED');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckUpdate(runner, id, "blue", "0.03", "rubber", "meow", "FIXED");
        validateResponseResources(runner, "updateTest/DuckMessageUpdateResponse.json");
        validateDataInDataBase(runner, id, "blue", "0.03", "rubber", "meow", "FIXED");
    }
}
