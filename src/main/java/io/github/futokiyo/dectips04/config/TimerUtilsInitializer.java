package io.github.futokiyo.dectips04.config;

import java.io.Serializable;
import java.util.function.Supplier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.futokiyo.dectips04.ejb.timer.TimeoutExample;
import io.github.futokiyo.dectips04.service.TimerCheckService;
import io.github.futokiyo.dectips04.util.TimerUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;

@ApplicationScoped
public class TimerUtilsInitializer implements Serializable {
	
	private static Logger logger = LoggerFactory.getLogger(TimerUtilsInitializer.class);

	private static final long serialVersionUID = 3915149779377375557L;
	
	@Inject
	private TimeoutExample timeoutExample;
	
	
	
	public void handle(@Observes @Initialized(ApplicationScoped.class) Object event) {
		
		TimerUtils.setTimeoutExample(timeoutExample);
		//logger.info("******timerCheckService.isFirstExecutionStarted():" + makeNoSenseFn.get());
		TimerUtils.setTimeCheckServiceCallerFn(() -> {
			if(!timeoutExample.isFirstExecutionStarted()) {
				return "The initial execution of the EJB timer has not yet begun (initialization is delayed).";
			}
			
			return CDI.current().select(TimerCheckService.class).get().makeNoSense();
		});
		
	}

}
