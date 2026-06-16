package dibimbing.core;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    protected static Properties config;

    @BeforeTest
    public void setUp() throws IOException {

        config = new Properties();

        FileInputStream fis = new FileInputStream(
                "src/test/resources/config/config.properties"
        );

        config.load(fis);

        DriverManager.initDriver();
    }

    @AfterTest
    public void setDown() {
        DriverManager.quitDriver();
    }
}
