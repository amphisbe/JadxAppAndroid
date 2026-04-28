package bb;

import java.util.Collection;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3826u;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.AbstractC4081s;
import na.C4054J;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends C4054J {
    @Override // na.AbstractC4081s, ka.InterfaceC3809d
    public final /* bridge */ /* synthetic */ InterfaceC3809d G(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        G(interfaceC3811f, enumC3786A, c3821p);
        return this;
    }

    @Override // na.AbstractC4081s
    /* JADX INFO: renamed from: G0 */
    public final C4054J G(InterfaceC3811f newOwner, EnumC3786A modality, C3821p visibility) {
        EnumC3808c kind = EnumC3808c.f33991b;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return this;
    }

    @Override // na.C4054J, na.AbstractC4081s
    public final AbstractC4081s H0(Ia.f fVar, EnumC3808c kind, InterfaceC3817l newOwner, InterfaceC3827v interfaceC3827v, InterfaceC3803S source, InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        return this;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3807b
    public final Object V(InterfaceC3806a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public final boolean isSuspend() {
        return false;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3809d
    public final void l0(Collection overriddenDescriptors) {
        Intrinsics.checkNotNullParameter(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // na.C4054J, na.AbstractC4081s, ka.InterfaceC3827v
    public final InterfaceC3826u p0() {
        return new Z6.a(this, 2);
    }
}
