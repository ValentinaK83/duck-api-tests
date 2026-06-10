package autotests.clients;

import autotests.EndpointConfig;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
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

    @Step("Создаём или обновдяем,или удаляем уточку через БД")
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

    @Step("Создаём уточку через сервис")
    public void createDuck(TestCaseRunner runner, Object userData) {
        String path = "/api/duck/create";
        runner.$(http()
                .client(duckService)
                .send()
                .post(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .type(MessageType.JSON)
                .body(new ObjectMappingPayloadBuilder(userData, new ObjectMapper())));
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

    @Step("Удаляем уточку через сервис")
    public void duckDelete(TestCaseRunner runner, String duckId) {
        String path = "/api/duck/delete?id=" + duckId;
        runner.$(http()
                .client(duckService)
                .send()
                .delete(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }
}

