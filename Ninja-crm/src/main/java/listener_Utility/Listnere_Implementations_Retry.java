package listener_Utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Listnere_Implementations_Retry  implements IRetryAnalyzer {
	int count = 0;
	int initCount = 5;

	@Override
	public boolean retry(ITestResult result) {
		if (count < initCount) {
			count++;
			return true;
		}
		return false;
	}
}

