package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import x0.C4584b;

/* JADX INFO: renamed from: com.facebook.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2997d extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C2997d f19680c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19682b;

    public /* synthetic */ C2997d(Object obj, int i7) {
        this.f19681a = i7;
        this.f19682b = obj;
    }

    public static final /* synthetic */ C2997d a() {
        if (Y4.a.b(C2997d.class)) {
            return null;
        }
        try {
            return f19680c;
        } catch (Throwable th) {
            Y4.a.a(C2997d.class, th);
            return null;
        }
    }

    public void finalize() throws Throwable {
        switch (this.f19681a) {
            case 0:
                if (!Y4.a.b(this)) {
                    try {
                        if (!Y4.a.b(this)) {
                            try {
                                C4584b c4584bA = C4584b.a((Context) this.f19682b);
                                Intrinsics.checkNotNullExpressionValue(c4584bA, "getInstance(applicationContext)");
                                c4584bA.d(this);
                            } catch (Throwable th) {
                                Y4.a.a(this, th);
                                return;
                            }
                            break;
                        }
                    } catch (Throwable th2) {
                        Y4.a.a(this, th2);
                        return;
                    }
                }
                break;
            default:
                super.finalize();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0127  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceive(android.content.Context r14, android.content.Intent r15) {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.C2997d.onReceive(android.content.Context, android.content.Intent):void");
    }

    public C2997d(Context context) {
        this.f19681a = 0;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f19682b = applicationContext;
    }
}
