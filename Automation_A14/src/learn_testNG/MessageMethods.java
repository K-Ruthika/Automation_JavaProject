package learn_testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class MessageMethods {
	 @Test
     public void sendMessage() {
        Reporter.log("sendMessage",true);
	}
	 @Test(dependsOnMethods="sendMessage")
     public void editeMessage() {
        Reporter.log("editeMessage",true);
	}
	 @Test
     public void deleteMessage() {
        Reporter.log("deleteMessage",true);
	}

}
