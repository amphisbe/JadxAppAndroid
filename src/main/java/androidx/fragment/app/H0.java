package androidx.fragment.app;

import android.view.ViewGroup;
import d.C3281b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9928b;

    public boolean a() {
        return this instanceof C0765i;
    }

    public abstract void b(ViewGroup viewGroup);

    public abstract void c(ViewGroup viewGroup);

    public void d(C3281b backEvent, ViewGroup container) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public void e(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }
}
