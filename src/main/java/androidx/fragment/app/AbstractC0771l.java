package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0771l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f10081a;

    public AbstractC0771l(I0 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.f10081a = operation;
    }

    public final boolean a() {
        K0 k02;
        I0 i02 = this.f10081a;
        View view = i02.f9932c.mView;
        K0 k0C = view != null ? fc.a.c(view) : null;
        K0 k03 = i02.f9930a;
        return k0C == k03 || !(k0C == (k02 = K0.f9949b) || k03 == k02);
    }
}
