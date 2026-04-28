package com.jeremyliao.liveeventbus.core;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableConfig {
    Boolean lifecycleObserverAlwaysActive = null;
    Boolean autoClear = null;

    public ObservableConfig autoClear(boolean z3) {
        this.autoClear = Boolean.valueOf(z3);
        return this;
    }

    public ObservableConfig lifecycleObserverAlwaysActive(boolean z3) {
        this.lifecycleObserverAlwaysActive = Boolean.valueOf(z3);
        return this;
    }
}
