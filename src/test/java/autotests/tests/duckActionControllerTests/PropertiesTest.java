package autotests.tests.duckActionControllerTests;

import autotests.clients.PropertiesClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/properties")
public class PropertiesTest extends PropertiesClient {

    //    Баг: при запросе характеристик уточки высота уточки увеличивается в 100 раз
    //    В свагере в моделе предусмотрено, что в ответ на запрос должно приходить пустое тело (ошибка в свагере)
    @Test(description = "Проверка того, что в БД есть уточка с нечетным id и материалом material = rubber")
    @CitrusTest
    public void successfulPropertiesOddIdMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "3");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'rubber', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckProperties(runner, id);
        validateResponseResources(runner, "propertiesTest/DuckPropertiesResponse.json");
    }

    //    Баг: при запросе характеристик уточки с материалом, отличным от 'rubber', характеристики уточки не выводятся
    @Test(description = "Проверка того, что в БД есть уточка с четным id и материалом material = wood")
    @CitrusTest
    public void successfulPropertiesEvenIdMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        String id = runner.variable("duckId", "4");
        String sqlInsert = "insert into duck (id, color, height, material, sound, wings_state)\n" +
                "values (" + id + ", 'yellow', 0.03, 'wood', 'quack', 'ACTIVE');";
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        updateDatabase(runner, sqlInsert);
        duckProperties(runner, id);
        validateResponseString(runner, "{" + "}");
    }
}
