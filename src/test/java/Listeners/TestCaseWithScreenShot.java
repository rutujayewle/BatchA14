package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import basics.DwsLogin;

public class TestCaseWithScreenShot extends DwsLogin {
	@Test(priority=0)
	public void main1() {
		System.out.println("Iam main1");
		
	}
@Test(priority=1)
public void main2() {
	System.out.println("Iam main2");
	fail();
}
@Test(priority=2,dependsOnMethods="main2")
public void main3() {
	System.out.println("Iam main3");
}
}
