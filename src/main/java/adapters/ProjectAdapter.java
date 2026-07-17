package adapters;

import com.github.fge.jsonschema.main.JsonSchema;
import com.google.gson.Gson;
import io.restassured.http.ContentType;
import models.project.ProjectRq;
import models.project.ProjectRs;

import java.io.StringReader;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ProjectAdapter extends BasaAdapter{

   static Gson gson = new Gson();

    public static ProjectRs createProject(ProjectRq rq) {
        return given()
                .spec(spec)
                .body(gson.toJson(rq))
                .when()
                .post("/project")
                .then()
                .log().all()
                .body(matchesJsonSchemaInClasspath("schemas/create_project_schema.json"))
                .spec(ok200)
                .extract()
                .as(ProjectRs.class);
    }

    public static void deleteProject(String code) {
        given()
                .spec(spec)
                .body(gson.toJson(code))
                .when()
                .delete("/project/{code}", code)
                .then()
                .log().all()
                .spec(ok200);
    }
}
