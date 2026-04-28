package ma;

import Ia.f;
import K9.w;
import Xa.v;
import java.util.Collection;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ma.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3926a implements InterfaceC3927b, InterfaceC3929d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3926a f34517b = new C3926a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3926a f34518c = new C3926a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3926a f34519d = new C3926a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34520a;

    public /* synthetic */ C3926a(int i7) {
        this.f34520a = i7;
    }

    @Override // ma.InterfaceC3927b
    public Collection a(f name, InterfaceC3811f classDescriptor) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return w.f4882a;
    }

    @Override // ma.InterfaceC3927b
    public Collection b(InterfaceC3811f classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return w.f4882a;
    }

    @Override // ma.InterfaceC3927b
    public Collection c(InterfaceC3811f classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return w.f4882a;
    }

    @Override // ma.InterfaceC3929d
    public boolean d(InterfaceC3811f classDescriptor, v functionDescriptor) {
        switch (this.f34520a) {
            case 1:
                Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                return true;
            default:
                Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                return !functionDescriptor.getAnnotations().f(e.f34521a);
        }
    }

    @Override // ma.InterfaceC3927b
    public Collection e(InterfaceC3811f classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return w.f4882a;
    }
}
