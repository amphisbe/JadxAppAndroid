package com.ss.ttvideoengine.strategy;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StrategyManager f30782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f30783c;

    public /* synthetic */ d(StrategyManager strategyManager, List list, int i7) {
        this.f30781a = i7;
        this.f30782b = strategyManager;
        this.f30783c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30781a) {
            case 0:
                this.f30782b.lambda$addStrategySources$1(this.f30783c);
                break;
            default:
                this.f30782b.lambda$setStrategySources$0(this.f30783c);
                break;
        }
    }
}
