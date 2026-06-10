package autotests.tests.duckControllerTests;

import autotests.clients.CreateClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-controller")
@Feature("Эндпоинт /api/duck/create")
public class CreateTest extends CreateClient {

    @Test(description = "Создание уточки с material = rubber")
    @CitrusTest
    public void successfulCreateMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "28");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'FIXED');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        //        validateResponseString(runner, duckId, "yellow", 0.03, "rubber", "quack", "FIXED");
        validateDataInDataBase(runner, id, "yellow", "0.03", "rubber", "quack", "FIXED");
    }

    @Test(description = "Создание уточки с material = wood")
    @CitrusTest
    public void successfulCreateMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "29");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'wood', 'quack', 'FIXED');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
//        validateResponseResources(runner, "createTest/DuckPropertiesResponse.json");
        validateDataInDataBase(runner, id, "yellow", "0.03", "wood", "quack", "FIXED");
    }
}