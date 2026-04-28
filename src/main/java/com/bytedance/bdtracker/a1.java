package com.bytedance.bdtracker;

import android.app.Activity;
import com.bytedance.applog.exposure.ViewExposureManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/bytedance/applog/exposure/task/ViewExposureTask;", "", "Lcom/bytedance/applog/exposure/ViewExposureManager;", "manager", "<init>", "(Lcom/bytedance/applog/exposure/ViewExposureManager;)V", "LJ9/A;", "check", "()V", "Lcom/bytedance/applog/exposure/ExposureCheckType;", "exposureCheckType", "updateExposureCheckStrategy", "(Lcom/bytedance/applog/exposure/ExposureCheckType;)V", "Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "checkStrategy", "Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "getCheckStrategy", "()Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "setCheckStrategy", "(Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;)V", "Ljava/lang/Runnable;", "checkTask", "Ljava/lang/Runnable;", "Lcom/bytedance/applog/exposure/ViewExposureManager;", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f17391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w0 f17392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewExposureManager f17393c;

    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Activity currActivity = a1.this.f17393c.getCurrActivity();
            if (currActivity != null) {
                a1.this.f17393c.checkViewExposureFromActivity$agent_liteGlobalRelease(currActivity);
            }
        }
    }

    public a1(ViewExposureManager manager) {
        Intrinsics.checkParameterIsNotNull(manager, "manager");
        this.f17393c = manager;
        a aVar = new a();
        this.f17391a = aVar;
        this.f17392b = new x0(aVar);
    }

    public final void a(r0 r0Var) {
        this.f17392b = (r0Var != null && z0.f18083a[r0Var.ordinal()] == 1) ? new y0(this.f17391a) : new x0(this.f17391a);
    }
}
