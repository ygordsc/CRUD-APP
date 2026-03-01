package org.infnet.crudapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CrudAppApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void testaMetodoMain() {
        CrudAppApplication.main(new String[]{});
    }

}