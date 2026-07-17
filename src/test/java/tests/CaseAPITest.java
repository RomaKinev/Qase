package tests;

import adapters.CaseAdapter;
import models.cases.CaseRq;
import models.cases.CaseRs;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class CaseAPITest {

    private final String CODE = "TP";
    private Long caseId;

    @Test
    public void checkCreateCase() {
        CaseRq rq = CaseRq.builder()
                .title("Test Case from API1")
                .description("This is a test case")
                .priority(1)
                .build();
        CaseRs rs = CaseAdapter.createCase(CODE, rq);
        Assert.assertTrue(rs.status);
        Assert.assertNotNull(rs.result.id);
        caseId = rs.result.id;
    }

    @AfterMethod
    public void deleteCase() {
        if (caseId != null) {
            CaseAdapter.deleteCase(CODE, caseId);
        }
    }
}
