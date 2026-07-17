package adapters;

import models.cases.CaseRq;
import models.cases.CaseRs;

import static io.restassured.RestAssured.given;

public class CaseAdapter extends BasaAdapter{

    public static CaseRs createCase(String code ,CaseRq rq) {
        return given()
                .spec(spec)
                .body(gson.toJson(rq))
                .when()
                .post("/case/{code}", code)
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(CaseRs.class);
    }

    public static void deleteCase (String code, Long id) {
        given()
                .spec(spec)
                .body(gson.toJson(id))
                .when()
                .delete("/case/{code}/{id}", code, id)
                .then()
                .log().all()
                .spec(ok200);
    }
}
