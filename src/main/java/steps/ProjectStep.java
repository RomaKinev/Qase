package steps;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import pages.ProjectPage;
import pages.ProjectsPage;

@Log4j2
public class ProjectStep {

    ProjectsPage projectsPage;
    ProjectPage projectPage;

    public ProjectStep() {
        projectsPage = new ProjectsPage();
        projectPage = new ProjectPage();
    }

    @Step("Creating project: {projectName}")
    public void createProject(String projectName) {
        log.info("Creating project: {}", projectName);
        projectsPage.openProjectsPage()
                .isPageOpened()
                .createProject(projectName);
    }

    @Step("Creating project: {projectName} and go to projects page")
    public void createProjectAndGoToProjects(String projectName) {
        log.info("Creating project: {}", projectName);
        projectsPage.openProjectsPage()
                .isPageOpened()
                .createProject(projectName);
        projectPage.isPageOpened(projectName);
        projectsPage.openProjectsPage()
                .isPageOpenedWithProjects();
    }

    @Step("Deleting project: {projectName}")
    public void deleteProject(String projectName) {
        log.info("Deleting project: {}", projectName);
        projectsPage.openProjectsPage()
                .isPageOpenedWithProjects()
                .deleteProject(projectName);
    }
}
