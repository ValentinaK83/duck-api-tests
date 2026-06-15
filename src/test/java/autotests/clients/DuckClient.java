package autotests.clients;

import autotests.EndpointConfig;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import io.qameta.allure.Step;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.test.context.ContextConfiguration;

import static com.consol.citrus.actions.ExecuteSQLAction.Builder.sql;
import static com.consol.citrus.actions.ExecuteSQLQueryAction.Builder.query;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;
import static com.consol.citrus.validation.DelegatingPayloadVariableExtractor.Builder.fromBody;

@ContextConfiguration(classes = {EndpointConfig.class})
public class DuckClient extends TestNGCitrusSpringSupport {
    @Autowired
    protected HttpClient duckService;
    @Autowired
    protected SingleConnectionDataSource testDb;

    @Step("Создаём или обновляем,или удаляем уточку через БД")
    public void updateDatabase(TestCaseRunner runner, String query) {
        runner.$(sql(testDb).statement(query));
    }

    @Step("Валидируем, что внесены изменния об уточке через БД")
    public void validateDataInDataBase(TestCaseRunner runner,
                                       String id,
                                       String color,
                                       String height,
                                       String material,
                                       String sound,
                                       String wingsState) {
        String sqlQuery = "select color, height, material, sound, wings_state from duck where id = " + id;
        runner.$(query(testDb)
                .statement(sqlQuery)
                .validate("color", color)
                .validate("height", height)
                .validate("material", material)
                .validate("sound", sound)
                .validate("wings_state", wingsState));
    }

    @Step("Валидируем, что уточка удалена из БД через БД")
    public void validateDeleteInDataBase(TestCaseRunner runner,
                                         String id) {
        String sqlQuery = "select count(*) as quantity from duck where id = " + id;
        runner.$(query(testDb)
                .statement(sqlQuery)
                .validate("quantity", "0"));
    }


    @Step("Извлекаем id уточки")
    public String getDuckId(TestCaseRunner runner) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response()
                .message()
                .extract(fromBody().expression("$.id", "duckId")));
        return "${duckId}";
    }

}

