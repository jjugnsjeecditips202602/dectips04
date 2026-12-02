package io.github.futokiyo.dectips04.util;

import io.github.futokiyo.dectips04.ejb.timer.TimeoutExample;
import io.github.futokiyo.dectips04.service.TimerCheckService;

public class TimerUtils {

	
	private static TimerCheckService tcs;
	
	private static TimeoutExample toExample;
	
	public static void setTodoCheckerService(TimerCheckService todoCheckerService) {
		tcs = todoCheckerService;
	}
	
	public static void setTimeoutExample(TimeoutExample timeoutExample) {
		toExample = timeoutExample;
	}
	
	public static boolean isSetTimeoutExample() {
		return toExample != null;
	}
	
	public static String makeNoSense() {
		if(tcs!=null) {
			return tcs.makeNoSense();
		}
		return null;
	}
	
	public static boolean isFirstExecutionStarted() {
		if(toExample!=null) {
			return toExample.isFirstExecutionStarted();
		}
		
		return false;
	}
	
	private TimerUtils() {}
}
