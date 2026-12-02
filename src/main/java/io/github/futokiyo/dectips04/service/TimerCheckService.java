package io.github.futokiyo.dectips04.service;

import java.io.Serializable;

import io.github.futokiyo.dectips04.ejb.timer.ScheduleExample;
import io.github.futokiyo.dectips04.ejb.timer.TimeoutExample;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TimerCheckService implements Serializable {

	private static final long serialVersionUID = 1577625545196574015L;

	
	private ScheduleExample scheduleExample;
	
	
	private TimeoutExample timeoutExample;
	
	public TimerCheckService() {
		
	}
	
	@Inject
	public TimerCheckService (ScheduleExample scheduleExample, TimeoutExample timeoutExample) {
		this.scheduleExample = scheduleExample;
		this.timeoutExample = timeoutExample;
		timeoutExample.ensureTimerStarted();
	}
	
	public boolean isFirstExecutionStarted() {
		return timeoutExample.isFirstExecutionStarted();
	}

	
	public String makeNoSense() {
		return this.scheduleExample.toString() + this.timeoutExample.toString();
	}
}
