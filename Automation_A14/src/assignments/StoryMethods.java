package assignments;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class StoryMethods {
		@Test
	    public void addStory() {
	       Reporter.log("addStory",true);
		}
		@Test
	    public void mentionStory() {
	       Reporter.log("mentionStory",true);
		}
		@Test(dependsOnMethods="addStory")
	    public void deleteStory() {
	       Reporter.log("deleteStory",true);
		}

	}


