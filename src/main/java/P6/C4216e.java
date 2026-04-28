package p6;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import q6.ThreadFactoryC4272a;

/* JADX INFO: renamed from: p6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4216e implements O6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36051a;

    public /* synthetic */ C4216e(int i7) {
        this.f36051a = i7;
    }

    @Override // O6.b
    public final Object get() {
        switch (this.f36051a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            case 2:
                m mVar = ExecutorsRegistrar.f20498a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                builderDetectNetwork.detectUnbufferedIo();
                return new q6.g(Executors.newFixedThreadPool(4, new ThreadFactoryC4272a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f20501d.get());
            case 3:
                m mVar2 = ExecutorsRegistrar.f20498a;
                return new q6.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ThreadFactoryC4272a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f20501d.get());
            case 4:
                m mVar3 = ExecutorsRegistrar.f20498a;
                return new q6.g(Executors.newCachedThreadPool(new ThreadFactoryC4272a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f20501d.get());
            default:
                m mVar4 = ExecutorsRegistrar.f20498a;
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC4272a("Firebase Scheduler", 0, null));
        }
    }
}
