package androidx.fragment.app;

import android.transition.Transition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC0771l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(I0 operation, boolean z3, boolean z7) {
        super(operation);
        Intrinsics.checkNotNullParameter(operation, "operation");
        K0 k02 = operation.f9930a;
        K0 k03 = K0.f9949b;
        Fragment fragment = operation.f9932c;
        this.f10130b = k02 == k03 ? z3 ? fragment.getReenterTransition() : fragment.getEnterTransition() : z3 ? fragment.getReturnTransition() : fragment.getExitTransition();
        this.f10131c = operation.f9930a == k03 ? z3 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
        this.f10132d = z7 ? z3 ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
    }

    public final D0 b() {
        Object obj = this.f10130b;
        D0 d0C = c(obj);
        Object obj2 = this.f10132d;
        D0 d0C2 = c(obj2);
        if (d0C == null || d0C2 == null || d0C == d0C2) {
            return d0C == null ? d0C2 : d0C;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f10081a.f9932c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    public final D0 c(Object obj) {
        if (obj == null) {
            return null;
        }
        B0 b02 = w0.f10177a;
        if (obj instanceof Transition) {
            return b02;
        }
        D0 d02 = w0.f10178b;
        if (d02 != null && d02.g(obj)) {
            return d02;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f10081a.f9932c + " is not a valid framework Transition or AndroidX Transition");
    }
}
