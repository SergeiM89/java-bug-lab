package lab;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiRegressionTest {
    @Autowired MockMvc mvc;

    @Test
    void divideByZeroReturnsBadRequest() throws Exception {
        mvc.perform(get("/api/divide?a=12&b=0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void parseRejectsNonNumericValueWithBadRequest() throws Exception {
        mvc.perform(get("/api/parse?value=hello"))
                .andExpect(status().isBadRequest());
    }
}
