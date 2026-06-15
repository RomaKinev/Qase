package pages;

import dict.Elements;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

@Log4j2
public class ProjectsPage {

    private final String PROJECTS_NAME = "a[href^='/project/']";
    private final String SET_PROJECTS_NAME = "#project-name";
    private final String SET_PROJECTS_CODE = "#project-code";

    public ProjectsPage openProjectsPage() {
        log.info("Open projects page");
        open("/projects");
        return this;
    }

    public ProjectsPage isPageOpened() {
        log.info("Check that page is opened");
        $(byText(PROJECTS_NAME)).shouldBe(visible);
        return this;
    }

    public ProjectsPage isPageOpenedWithProjects() {
        log.info("Check that page is opened with projects");
        $(PROJECTS_NAME).shouldBe(visible);
        return this;
    }

    public ProjectsPage createProject(String projectName) {
        log.info("Create project");
        $(byText(Elements.PROJECTS_CREATE)).click();
        $(SET_PROJECTS_NAME).setValue(projectName);
        $(SET_PROJECTS_CODE).setValue(projectName);
        $(byText(Elements.SET_PROJECTS_CREATE)).click();
        return this;
    }

    public boolean isProjectExists(String projectName) {
        return !$$("td").filterBy(text(projectName)).isEmpty();
    }

    public ProjectsPage deleteProject(String projectName) {
        log.info("Delete project");
        $(byText(projectName))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid=remove]").click();
        $x("//span[text()='Delete project']").click();
        return this;
    }
}
