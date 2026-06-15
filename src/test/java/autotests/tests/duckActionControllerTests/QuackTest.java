package autotests.tests.duckActionControllerTests;

import autotests.clients.QuackClient;
import autotests.payloads.response.DuckSoundResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/quack")
public class QuackTest extends QuackClient {

    //    Баг: параметр repetitionCount – это количество звуков, а не количество повторений, параметр soundCount – это количество повторений
    @Test(description = "Проверка того, что уточка c нечётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackOddId(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "3");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckQuack(runner, id, "2", "3");
        validateResponseResources(runner, "quackTest/DuckCorrectSoundResponse.json");
    }

    //    Баг: параметр repetitionCount – это количество звуков, а не количество повторений, параметр soundCount – это количество повторений, а не количество звуков, вместо звука quack звук moo
    @Test(description = "Проверка того, что уточка c чётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackEvenId(@Optional @CitrusResource TestCaseRunner runner) {
        DuckSoundResponse expectedResponse = new DuckSoundResponse()
                .sound("moo-moo-moo, moo-moo-moo");
        String id = runner.variable("duckId", "4");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'wood', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckQuack(runner, id, "3", "2");
        validateResponsePayload(runner, expectedResponse);
    }
}
