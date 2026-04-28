package gb;

import a5.AbstractC0702b;
import kotlin.jvm.internal.Intrinsics;
import va.C4538e;

/* JADX INFO: renamed from: gb.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3559w implements InterfaceC3541e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W9.l f32468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32469b;

    public AbstractC3559w(String str, W9.l lVar) {
        this.f32468a = lVar;
        this.f32469b = "must return ".concat(str);
    }

    @Override // gb.InterfaceC3541e
    public final boolean a(C4538e functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return Intrinsics.areEqual(functionDescriptor.f35159g, this.f32468a.invoke(Pa.e.e(functionDescriptor)));
    }

    @Override // gb.InterfaceC3541e
    public final String b(C4538e c4538e) {
        return AbstractC0702b.v(this, c4538e);
    }

    @Override // gb.InterfaceC3541e
    public final String getDescription() {
        return this.f32469b;
    }
}
