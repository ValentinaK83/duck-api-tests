package autotests.tests.duckControllerTests;

import autotests.clients.DuckClient;
import autotests.payloads.request.DuckProperties;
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
public class CreateTest extends DuckClient {

    @Test(description = "Создание уточки с material = rubber")
    @CitrusTest
    public void successfulCreateMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        createDuck(runner, properties);
        validateResponseCreateString(runner, "@isNumber()@", "yellow", 0.03, "rubber", "quack", "FIXED");
        validateDataInDataBase(runner, "${duckId}", "yellow", "0.03", "rubber", "quack", "FIXED");
    }

    @Test(description = "Создание уточки с material = wood")
    @CitrusTest
    public void successfulCreateMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("wood")
                .sound("quack")
                .wingsState("FIXED");
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        createDuck(runner, properties);
        validateResponseCreateString(runner, "@isNumber()@", "yellow", 0.03, "wood", "quack", "FIXED");
        validateDataInDataBase(runner, "${duckId}", "yellow", "0.03", "wood", "quack", "FIXED");
    }
}