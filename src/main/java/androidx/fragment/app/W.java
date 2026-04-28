package androidx.fragment.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.appevents.n f9977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9978b;

    public W(com.facebook.appevents.n callback, boolean z3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f9977a = callback;
        this.f9978b = z3;
    }
}
