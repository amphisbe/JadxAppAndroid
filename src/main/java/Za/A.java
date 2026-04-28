package Za;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class A extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8921c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(int i7, B b8, boolean z3) {
        super(b8);
        this.f8921c = i7;
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B delegate) {
        switch (this.f8921c) {
            case 0:
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                return new A(delegate, 0);
            default:
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                return new A(delegate, 1);
        }
    }

    @Override // Za.AbstractC0678q, Za.AbstractC0685y
    public final boolean m0() {
        switch (this.f8921c) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B delegate, int i7) {
        super(delegate);
        this.f8921c = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                super(delegate);
                break;
            default:
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                break;
        }
    }
}
