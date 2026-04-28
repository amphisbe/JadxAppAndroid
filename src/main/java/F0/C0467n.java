package F0;

import u5.C4501f;
import w5.InterfaceC4564b;

/* JADX INFO: renamed from: F0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0467n implements A0.k, InterfaceC4564b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2830d;

    public /* synthetic */ C0467n(Object obj, int i7, int i9, Object obj2) {
        this.f2827a = i9;
        this.f2829c = obj;
        this.f2830d = obj2;
        this.f2828b = i7;
    }

    @Override // w5.InterfaceC4564b
    public Object execute() {
        ((C4501f) this.f2829c).f37835d.a((o5.i) this.f2830d, this.f2828b + 1, false);
        return null;
    }

    @Override // A0.k
    public void invoke(Object obj) {
        switch (this.f2827a) {
            case 0:
                y0.M m3 = (y0.M) obj;
                int i7 = this.f2828b;
                m3.onPositionDiscontinuity(i7);
                m3.onPositionDiscontinuity((y0.O) this.f2829c, (y0.O) this.f2830d, i7);
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                int i9 = this.f2828b;
                ((G0.y) null).T();
                return;
        }
    }

    public /* synthetic */ C0467n(y0.O o9, y0.O o10, int i7) {
        this.f2827a = 0;
        this.f2828b = i7;
        this.f2829c = o9;
        this.f2830d = o10;
    }
}
