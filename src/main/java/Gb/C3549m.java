package gb;

import kotlin.jvm.internal.Intrinsics;
import va.C4538e;

/* JADX INFO: renamed from: gb.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3549m extends AbstractC3550n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3549m f32436d = new C3549m("must be a member function", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3549m f32437e = new C3549m("must be a member or an extension function", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32438c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3549m(String str, int i7) {
        super(str, 0);
        this.f32438c = i7;
    }

    @Override // gb.InterfaceC3541e
    public final boolean a(C4538e functionDescriptor) {
        switch (this.f32438c) {
            case 0:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                return functionDescriptor.j != null;
            default:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                return (functionDescriptor.j == null && functionDescriptor.f35161i == null) ? false : true;
        }
    }
}
