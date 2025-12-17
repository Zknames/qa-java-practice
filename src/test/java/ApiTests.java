import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;


public class ApiTests {

    static class Post {
        public String title;
        public String body;
        public int userId;
        public int id;

        public Post(String title, String body, int userId) {
            this.title = title;
            this.body = body;
            this.userId = userId;
    }
        public Post() {}

    }

    @Test
    public void createPostTest() {

        Post myPost = new Post("Мій заголовок", "Тіло поста", 1);


        Response response = RestAssured
                .given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType(ContentType.JSON)
                .body(myPost)
                .when()
                .post("/posts");


        response.prettyPrint();
        System.out.println("Status Code: " + response.getStatusCode());


        Assert.assertEquals(response.getStatusCode(), 201, "Статус має бути 201 Created");


        Post responsePost = response.as(Post.class);


        Assert.assertEquals(responsePost.title, myPost.title, "Заголовки мають співпадати!");
        Assert.assertEquals(responsePost.body, myPost.body, "Тіло поста має співпадати!");

        System.out.println("Перевірено: " + responsePost.title);
    }


    @Test
    public void getPetTest() {

        Response response = RestAssured
                .given()
                .baseUri("https://petstore.swagger.io/v2")
                .when()
                .get("/pet/10");

        System.out.println("Status Code: " + response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 200, "Статус код має бути 200");

    }
}
