package utils;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class LoggerUtil {

    private final Logger logger;

    public LoggerUtil(Class<?> clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }


    public void info(String message) {
        logger.info(message);
        logToAllureStep(message);
    }

    public void warn(String message) {
        logger.warn(message);
        logToAllureStep("[WARN] " + message);
    }

    public void error(String message) {
        logger.error(message);
        logToAllureStep("[ERROR] " + message);
    }

    public void debug(String message) {
        logger.debug(message);
        logToAllureStep("[DEBUG] " + message);
    }


    @Step("{message}")
    private void logToAllureStep(String message) {
        // Body is not needed. Content is defined by Allure itself

    }


    public void attachAsText(String name, String message) {
        Allure.addAttachment(name, "text/plain", new ByteArrayInputStream(message.getBytes(StandardCharsets.UTF_8)), ".txt");
    }
}
