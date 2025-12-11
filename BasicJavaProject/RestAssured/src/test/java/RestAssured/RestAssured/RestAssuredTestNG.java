package RestAssured.RestAssured;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class RestAssuredTestNG {
  @Test(priority = 1)
  public void Get() {
	  int a=GetRequest.GET();
	  assertEquals(a,200);
  }
  @Test(priority = 2)
  public void create() {
	  int a=GetRequest.POST();
	  assertEquals(a,201);
  }
  @Test (priority = 3)
  public void Delete() {
	  int a=GetRequest.Delete();
	  assertEquals(a,204);
  }
  @Test(priority = 4)
  public void BasicAuthTest() {
	  int a=GetRequest.BaseAuthToken();
	  assertEquals(a,200);
  }
}
