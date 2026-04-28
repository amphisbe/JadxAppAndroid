package com.ss.ttvideoengine.preRender;

import com.kwai.network.a.B;
import com.ss.ttvideoengine.preRender.Timer;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class TimerDefault implements Timer {
    private ScheduledExecutorService mExecutor;
    private int mInternal;
    private final CopyOnWriteArrayList<Timer.TimerListener> mListeners;

    public static class Holder {
        private static final TimerDefault TIMER_DEFAULT = new TimerDefault();

        private Holder() {
        }
    }

    public static TimerDefault instance() {
        return Holder.TIMER_DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        for (Timer.TimerListener timerListener : this.mListeners) {
            if (timerListener != null) {
                timerListener.trigger();
            }
        }
    }

    @Override // com.ss.ttvideoengine.preRender.Timer
    public synchronized void addTimerListener(Timer.TimerListener timerListener) {
        if (timerListener == null) {
            return;
        }
        this.mListeners.addIfAbsent(timerListener);
    }

    @Override // com.ss.ttvideoengine.preRender.Timer
    public synchronized void removeTimerListener(Timer.TimerListener timerListener) {
        this.mListeners.remove(timerListener);
        if (this.mListeners.isEmpty()) {
            stopTimer();
        }
    }

    public void setInternal(int i7) {
        this.mInternal = i7;
    }

    @Override // com.ss.ttvideoengine.preRender.Timer
    public synchronized void start() {
        if (this.mListeners.isEmpty()) {
            stopTimer();
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this.mExecutor;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            this.mExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new B(this, 13), 0L, this.mInternal, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.ss.ttvideoengine.preRender.Timer
    public synchronized void stop() {
    }

    public void stopTimer() {
        ScheduledExecutorService scheduledExecutorService = this.mExecutor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.mExecutor = null;
        }
    }

    private TimerDefault() {
        this.mInternal = 300;
        this.mListeners = new CopyOnWriteArrayList<>();
    }
}
