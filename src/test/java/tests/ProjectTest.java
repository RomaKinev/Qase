package tests;

import org.testng.annotations.Test;
import utils.Retry;

import static org.testng.Assert.assertTrue;

public class ProjectTest extends BaseTest {

    @Test(retryAnalyzer = Retry.class)
    public void checkCreateProject() {
        loginStep.auth("romakinev1+1@gmail.com", "qazwsx777qaz");
        projectStep.createProjectAndGoToProjects("TMS01");
        assertTrue(projectsPage.isProjectExists("TMS01"),
                "Project 'TMS01' should be visible in the list");
        projectStep.deleteProject("TMS01");
    }


}
