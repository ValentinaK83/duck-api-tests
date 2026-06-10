package autotests.tests.duckActionControllerTests;

import autotests.clients.SwimClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/swim")
public class SwimTest extends SwimClient {

    //    баг: уточка с существующим id не находится
    @Test(description = "Проверка того, что уточка с существующим id поплыла")
    @CitrusTest
    public void successfulSwimRealId(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "4");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'FIXED');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckSwim(runner, id);
        validateResponseString(runner, "{\n" + " \"message\": \"Paws are not found ((((\"\n" + "}");
    }


    @Test(description = "Проверка того, что уточка с несуществующим id не поплыла")
    @CitrusTest
    public void successfulSwimUnrealId(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "999");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'FIXED');";
        updateDatabase(runner, sqlInsert);
        updateDatabase(runner, "delete from duck where id = ${duckId}");
        duckSwim(runner, "999");
        validateResponseResources(runner, "swimTest/DuckMessageSwimResponse.json");
    }
}
