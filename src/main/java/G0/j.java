package G0;

import F0.C0460g;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4655q f3167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0460g f3168d;

    public /* synthetic */ j(x xVar, C4655q c4655q, C0460g c0460g, int i7) {
        this.f3165a = i7;
        this.f3166b = xVar;
        this.f3167c = c4655q;
        this.f3168d = c0460g;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3165a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onVideoInputFormatChanged$18(this.f3166b, this.f3167c, this.f3168d, null);
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onAudioInputFormatChanged$5(this.f3166b, this.f3167c, this.f3168d, null);
                return;
        }
    }
}
