package com.ss.ttvideoengine.strategy;

import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.preload.PreloadTaskFactory;
import com.ss.ttvideoengine.strategy.preload.StrategyPreloadConfig;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30794c;

    public /* synthetic */ h(int i7, Object obj, Object obj2) {
        this.f30792a = i7;
        this.f30793b = obj;
        this.f30794c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30792a) {
            case 0:
                ((StrategyManager.AnonymousClass2) this.f30793b).lambda$onCacheEnd$0((TTVideoEngine) this.f30794c);
                break;
            case 1:
                ((StrategyManager) this.f30793b).lambda$setPreloadTaskFactory$9((PreloadTaskFactory) this.f30794c);
                break;
            case 2:
                ((StrategyManager) this.f30793b).lambda$onPrepared$14((TTVideoEngineInterface) this.f30794c);
                break;
            default:
                ((StrategyManager) this.f30793b).lambda$setCustomPreloadConfig$10((StrategyPreloadConfig) this.f30794c);
                break;
        }
    }
}
