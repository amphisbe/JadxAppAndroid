package d;

import K9.C0525i;
import androidx.fragment.app.Z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y implements InterfaceC3282c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f30937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f30938b;

    public y(z zVar, Z onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.f30938b = zVar;
        this.f30937a = onBackPressedCallback;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [W9.a, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // d.InterfaceC3282c
    public final void cancel() {
        z zVar = this.f30938b;
        C0525i c0525i = zVar.f30940b;
        Z z3 = this.f30937a;
        c0525i.remove(z3);
        if (Intrinsics.areEqual(zVar.f30941c, z3)) {
            z3.a();
            zVar.f30941c = null;
        }
        z3.getClass();
        Intrinsics.checkNotNullParameter(this, "cancellable");
        z3.f9984b.remove(this);
        ?? r02 = z3.f9985c;
        if (r02 != 0) {
            r02.invoke();
        }
        z3.f9985c = null;
    }
}
