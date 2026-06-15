package listeners;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Attachment;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.concurrent.TimeUnit;

@Log4j2
public class TestListener implements ITestListener {

    // Вызывается когда тест стартует
    @Override
    public void onTestStart(ITestResult result) {
        log.info("======== STARTING TEST: {} ========",
                result.getName());
    }

    // Вызывается когда тест прошёл успешно
    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("======== PASSED TEST: {} | Duration: {}s ========",
                result.getName(),
                getExecutionTime(result));
    }

    // Вызывается когда тест упал — самый важный метод
    @Override
    public void onTestFailure(ITestResult result) {
        log.error("======== FAILED TEST: {} | Duration: {}s ========",
                result.getName(),
                getExecutionTime(result));
        takeScreenshot();
    }

    // Делает скриншот и прикрепляет его к Allure отчёту
    @Attachment(value = "Screenshot on failure", type = "image/png")
    private byte[] takeScreenshot() {
        return ((TakesScreenshot) WebDriverRunner.getWebDriver())
                .getScreenshotAs(OutputType.BYTES);
    }


    // Вызывается когда тест пропущен (например, из-за зависимости)
    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("======== SKIPPED TEST: {} ========",
                result.getName());
    }

    // Вспомогательный метод — считает время выполнения в секундах
    private long getExecutionTime(ITestResult result) {
        return TimeUnit.MILLISECONDS.toSeconds(
                result.getEndMillis() - result.getStartMillis()
        );
    }

    // Остальные методы интерфейса — пока пустые, но должны быть
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult r) {}
    @Override public void onStart(ITestContext ctx) {}
    @Override public void onFinish(ITestContext ctx) {}
}