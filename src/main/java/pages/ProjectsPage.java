package pages;

import dict.Elements;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

@Log4j2
public class ProjectsPage {


    public ProjectsPage openProjectsPage() {
        log.info("Open projects page");
        open("/projects");
        return this;
    }

    public ProjectsPage isPageOpened() {
        log.info("Check that page is opened");
        $(byText(Elements.PROJECTS_MESSAGE)).shouldBe(visible);
        return this;
    }

    public ProjectsPage isPageOpenedWithProjects() {
        log.info("Check that page is opened with projects");
        $("a[href^='/project/']").shouldBe(visible);
        return this;
    }

    public ProjectsPage createProject(String projectName) {
        log.info("Create project");
        $(byText("Create new project")).click();
        $("#project-name").setValue(projectName);
        $("#project-code").setValue(projectName);
        $(byText("Create project")).click();
        //$("h2").shouldBe(visible).shouldHave(text(projectName));
        //open("/projects");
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
