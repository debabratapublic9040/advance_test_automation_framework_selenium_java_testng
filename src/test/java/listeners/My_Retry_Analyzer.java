package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import utility.Json_Reader;

public class My_Retry_Analyzer implements IRetryAnalyzer {

    private int retryCount = 1;

    private static final int MAX_RETRY_COUNT = 
            Json_Reader.read_json().getMAX_NUM_OF_ATTEMPTS();

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount <= MAX_RETRY_COUNT) {

            retryCount++;

            return true;
        }

        return false;
    }
}