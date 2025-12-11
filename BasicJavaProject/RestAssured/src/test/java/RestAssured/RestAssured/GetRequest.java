package RestAssured.RestAssured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetRequest {
	// token -> is removed here to push into github as it throws error while uploading in github repo 
    
    public static int Delete() {
    	RestAssured.baseURI = "https://api.github.com";
        String Endpoint = "/repos/imkamal097/RestAssured";
   	Response response2 = RestAssured
   			.given()
   			.contentType(ContentType.JSON)
   			.relaxedHTTPSValidation()
   			.header("Authorization","Bearer "+token)
   			.when()
   	       	.delete(Endpoint)     // delete() => delete the existing repository
		    .then()
		    .extract()
		    .response();
   	System.out.println(response2.getStatusCode());
   	return response2.getStatusCode();
    }
    
   
    
    public static int POST() {
    	 RestAssured.baseURI = "https://api.github.com";
         String Endpoint = "/user/repos";
         String repobody ="{\"name\" : \"RestAssured\"}";
    	Response response1 = RestAssured
    			.given()
    			.contentType(ContentType.JSON)
    			.relaxedHTTPSValidation()
    			.header("Authorization","Bearer "+token)
    			.body(repobody)
    			.when()
    	       	.post(Endpoint)     // post() => create the new repo
		        .then()
		        .extract()
		        .response();
    	
    	System.out.println(response1.getStatusCode()+" "+response1.getStatusLine());
    	return response1.getStatusCode();
    	        
    }
    public static int GET() {
        RestAssured.baseURI = "https://api.github.com";
        String Endpoint = "/user";
        token = 0;   //put the token here
        
        Response response = RestAssured
       		            .given()
       		            .relaxedHTTPSValidation()
                           .header("Authorization","Bearer "+token)
                           .when()
                           .get(Endpoint)         // get() => get the existing repo
                           .then()
                           .extract()
                           .response();
//        System.out.println("Status code: " +response.statusCode());
//          System.out.println(response.statusLine());
//          System.out.println(response.getStatusCode());   		     //.statuscode and .getstatuscode are same
//          System.out.println(response.getStatusLine());        	//.getstatusline and .statusline are same
//          System.out.println(response.asPrettyString());
        return response.getStatusCode();
    }
    public static int BaseAuthToken() {
    	RestAssured.baseURI="https://reqres.in";
		String Endp="api/users";
		String apiKey="reqres-free-v1";
		Response response=RestAssured
				.given()
				.relaxedHTTPSValidation()
				.header("Authorization","Bearer "+apiKey)
				.when()
				.get(Endp)
				.then()
				.extract()
				.response();
		//System.out.println(response.getStatusLine());
      return response.getStatusCode(); 
    }
	public static void main(String[] args) {
           GET();
           POST();
           Delete();
           BaseAuthToken();
	}
	
	
}
