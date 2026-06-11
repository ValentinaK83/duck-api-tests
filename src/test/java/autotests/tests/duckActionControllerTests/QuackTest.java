package autotests.tests.duckActionControllerTests;

import autotests.clients.DuckClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/quack")
public class QuackTest extends DuckClient {

    //    Баг: параметр repetitionCount – это количество звуков, а не количество повторений, параметр soundCount – это количество повторений
    @Test(description = "Проверка того, что уточка c нечётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackOddId(@Optional @CitrusResource TestCaseRunner runner) {
        duckQuack(runner, "1", "2", "3");
        validateResponseQuackOddIdString(runner, "responseMessage");
    }

    //    Баг: параметр repetitionCount – это количество звуков, а не количество повторений, параметр soundCount – это количество повторений, а не количество звуков, вместо звука quack звук moo
    @Test(description = "Проверка того, что уточка c чётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackEvenId(@Optional @CitrusResource TestCaseRunner runner) {
        duckQuack(runner, "2", "3", "2");
        validateResponseQuackEvenIdString(runner, "responseMessage");
    }
}
