package tests;

import adapters.ProjectAdapter;
import models.project.ProjectRq;
import models.project.ProjectRs;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class ProjectAPITest {

    private final String CODE = "TP";

    @Test
    public void checkCreateProject() {
        ProjectRq rq = ProjectRq.builder()
                .title("Test Project")
                .code(CODE)
                .description("This is a test project")
                .access("all")
                .group("QA")
                .build();
        ProjectRs rs = ProjectAdapter.createProject(rq);
        Assert.assertTrue(rs.status);
        Assert.assertEquals(rs.result.code, CODE);
    }

    public void deleteProject() {
        ProjectAdapter.deleteProject(CODE);
    }
}
