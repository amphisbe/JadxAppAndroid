package gb;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import va.C4538e;

/* JADX INFO: renamed from: gb.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3560x extends AbstractC3550n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32470c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32471d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3560x(int i7) {
        StringBuilder sbQ = AbstractC3879d.q(i7, "must have at least ", " value parameter");
        sbQ.append(i7 > 1 ? com.kuaishou.weapon.p0.t.f21490g : "");
        super(sbQ.toString(), 1);
        this.f32471d = i7;
    }

    @Override // gb.InterfaceC3541e
    public final boolean a(C4538e functionDescriptor) {
        switch (this.f32470c) {
            case 0:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                if (functionDescriptor.w().size() >= this.f32471d) {
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
                if (functionDescriptor.w().size() == this.f32471d) {
                }
                break;
        }
        return false;
    }

    public C3560x() {
        super("must have exactly 2 value parameters", 1);
        this.f32471d = 2;
    }
}
