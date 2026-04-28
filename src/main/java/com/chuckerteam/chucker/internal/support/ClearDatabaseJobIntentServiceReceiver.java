package com.chuckerteam.chucker.internal.support;

import B.AbstractServiceC0340q;
import B.C0339p;
import android.app.job.JobWorkItem;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/chuckerteam/chucker/internal/support/ClearDatabaseJobIntentServiceReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClearDatabaseJobIntentServiceReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent work) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(work, "intent");
        int i7 = ClearDatabaseService.f19132f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(work, "work");
        ComponentName componentName = new ComponentName(context, (Class<?>) ClearDatabaseService.class);
        if (work == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (AbstractServiceC0340q.f412c) {
            HashMap map = AbstractServiceC0340q.f413d;
            C0339p c0339p = (C0339p) map.get(componentName);
            if (c0339p == null) {
                c0339p = new C0339p(context, componentName);
                map.put(componentName, c0339p);
            }
            c0339p.a();
            c0339p.f411d.enqueue(c0339p.f410c, new JobWorkItem(work));
        }
    }
}
