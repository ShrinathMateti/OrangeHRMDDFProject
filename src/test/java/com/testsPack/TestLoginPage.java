package com.testsPack;

import java.io.IOException;

import org.testng.annotations.Test;

import com.commonFunctionsPack.CommonFunctions;

public class TestLoginPage extends CommonFunctions {

	@Test(description="Verify Login",enabled=true)
	public void verfyLogin() throws IOException, InterruptedException {
		
		CommonFunctions.login();
		
	}
}
