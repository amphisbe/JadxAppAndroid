package com.ss.ttvideoengine.preRender;

/* JADX INFO: loaded from: classes4.dex */
public interface Timer {

    public interface TimerListener {
        void trigger();
    }

    void addTimerListener(TimerListener timerListener);

    void removeTimerListener(TimerListener timerListener);

    void start();

    void stop();
}
