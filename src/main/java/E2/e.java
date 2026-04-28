package E2;

import B.L;

/* JADX INFO: loaded from: classes.dex */
public final class e extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2098b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i7) {
        super(2);
        this.f2098b = i7;
    }

    public final h D0() {
        switch (this.f2098b) {
            case 0:
                return new d(this);
            default:
                return new j(this);
        }
    }
}
