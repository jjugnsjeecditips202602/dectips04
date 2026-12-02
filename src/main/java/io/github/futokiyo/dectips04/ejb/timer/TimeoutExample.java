package io.github.futokiyo.dectips04.ejb.timer;

import java.util.concurrent.atomic.AtomicBoolean;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.ejb.ConcurrencyManagement;
import jakarta.ejb.ConcurrencyManagementType;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.Timeout;
import jakarta.ejb.Timer;
import jakarta.ejb.TimerConfig;
import jakarta.ejb.TimerService;

/**
 * Demonstrates how to use the EJB's @Timeout.
 *
 */
@Singleton
@Startup
//状態チェックのメソッドがタイマー実行中のロックに巻き込まれないようBEAN管理にする
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class TimeoutExample {

	
    @Resource
    private TimerService timerService;
    
    // 初回実行が開始（または完了）したかを保持するフラグ
    private final AtomicBoolean firstExecutionStarted = new AtomicBoolean(false);

    @Timeout
    public void timeout(Timer timer) {
    	// 初回実行が開始されたことを記録
    	firstExecutionStarted.set(true);
    	
        TimeoutHandler.INSTANCE.accept(timer);
    }

    @PostConstruct
    public void initialize() {
    	
    	// 永続化しない設定（再起動時に重複生成されるのを防ぐため推奨）
    	TimerConfig config = new TimerConfig("DelayedTimer", false);
    	
    	long initialDuration =300_000L;  // 初回実行までの遅延時間（例: 300秒 = 300,000ミリ秒）
    	long intervalDuration = 60_000L; // 2回目以降の実行間隔（例: 60秒)
    	
    	// 定期実行する
    	timerService.createIntervalTimer(initialDuration, intervalDuration, config);

    }
    
    
    public void ensureTimerStarted() {
    	if (!firstExecutionStarted.get()) {
    		throw new IllegalStateException("EJBタイマーの初回実行がまだ開始されていません（初期化遅延中）。");
    	}
    }
    
    public boolean isFirstExecutionStarted() {
    	return firstExecutionStarted.get();
    }
}
