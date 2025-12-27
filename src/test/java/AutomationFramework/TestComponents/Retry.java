package AutomationFramework.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer{
	
	int count = 0;
	int maxTry = 1;

	@Override
	public boolean retry(ITestResult result) {
		// if you really want to rerun test, then write logic here
		if(count<maxTry) 
		{
			count++;
			return true;
		}
		return false;
	}

}
