package G0;

import F0.C0459f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0459f f3164c;

    public /* synthetic */ i(x xVar, C0459f c0459f, int i7) {
        this.f3162a = i7;
        this.f3163b = xVar;
        this.f3164c = c0459f;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3162a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onVideoEnabled$16(this.f3163b, this.f3164c, null);
                return;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onVideoDisabled$21(this.f3163b, this.f3164c, null);
                return;
            case 2:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onAudioEnabled$3(this.f3163b, this.f3164c, null);
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onAudioDisabled$9(this.f3163b, this.f3164c, null);
                return;
        }
    }
}
