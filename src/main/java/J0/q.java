package J0;

import A0.A;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f4309b = new q(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4310a;

    public /* synthetic */ q(int i7) {
        this.f4310a = i7;
    }

    @Override // J0.v
    public int e(Object obj) {
        n nVar = (n) obj;
        switch (this.f4310a) {
            case 1:
                String str = nVar.f4230a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (A.f7a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return nVar.f4230a.startsWith("OMX.google") ? 1 : 0;
        }
    }
}
