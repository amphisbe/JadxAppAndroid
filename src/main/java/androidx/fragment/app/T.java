package androidx.fragment.app;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class T extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f9970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f9971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f9972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0768j0 f9973d;

    public T(N context) {
        Intrinsics.checkNotNullParameter(context, "activity");
        Handler handler = new Handler();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f9970a = context;
        this.f9971b = context;
        this.f9972c = handler;
        this.f9973d = new C0768j0();
    }
}
