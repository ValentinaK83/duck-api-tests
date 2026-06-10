package autotests.tests.duckControllerTests;

import autotests.clients.DeleteClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-controller")
@Feature("Эндпоинт /api/duck/delete")
public class DeleteTest extends DeleteClient {

    @Test(description = "Проверка удаления уточки")
    @CitrusTest
    public void successfulDelete(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "6");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckDelete(runner, id);
        validateResponseResources(runner, "deleteTest/DuckMessageDeleteResponse.json");
        validateDeleteInDataBase(runner, id);
    }
}
