package com.bytedance.bdtracker;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/applog/exposure/task/ThrottleCheckExposureStrategy;", "Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "Ljava/lang/Runnable;", "checkTask", "<init>", "(Ljava/lang/Runnable;)V", "LJ9/A;", "check", "()V", "Ljava/lang/Runnable;", "", "isCheckFinish", "Z", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class y0 extends w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f18068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f18069c;

    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            y0.this.f18069c.run();
            y0.this.f18068b = true;
        }
    }

    public y0(Runnable checkTask) {
        Intrinsics.checkParameterIsNotNull(checkTask, "checkTask");
        this.f18069c = checkTask;
        this.f18068b = true;
    }

    @Override // com.bytedance.bdtracker.w0
    public void a() {
        if (this.f18068b) {
            this.f18068b = false;
            this.f18039a.removeCallbacks(this.f18069c);
            this.f18039a.postDelayed(new a(), 500L);
        }
    }
}
