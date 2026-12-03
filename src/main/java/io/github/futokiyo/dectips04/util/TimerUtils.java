package io.github.futokiyo.dectips04.util;

import java.util.function.Supplier;

import io.github.futokiyo.dectips04.ejb.timer.TimeoutExample;

public class TimerUtils {

	
	private static Supplier<String> tcsCallerFn;
	
	private static TimeoutExample toExample;
	
	public static void setTimeCheckServiceCallerFn(Supplier<String> timerCheckerServiceCallerFn) {
		tcsCallerFn = timerCheckerServiceCallerFn;
	}
	
	public static void setTimeoutExample(TimeoutExample timeoutExample) {
		toExample = timeoutExample;
	}
	
	public static boolean isSetTimeoutExample() {
		return toExample != null;
	}
	
	public static String makeNoSense() {
		if(tcsCallerFn!=null) {
			return tcsCallerFn.get();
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
