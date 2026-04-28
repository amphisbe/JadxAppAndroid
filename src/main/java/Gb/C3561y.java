package gb;

import kotlin.jvm.internal.Intrinsics;
import va.C4538e;

/* JADX INFO: renamed from: gb.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3561y extends AbstractC3550n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3561y f32472d = new C3561y("must have no value parameters", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3561y f32473e = new C3561y("must have a single value parameter", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32474c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3561y(String str, int i7) {
        super(str, 1);
        this.f32474c = i7;
    }

    @Override // gb.InterfaceC3541e
    public final boolean a(C4538e functionDescriptor) {
        switch (this.f32474c) {
            case 0:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                return functionDescriptor.w().isEmpty();
            default:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                return functionDescriptor.w().size() == 1;
        }
    }
}
