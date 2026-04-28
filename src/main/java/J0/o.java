package J0;

import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class o extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f4239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4240d;

    public o(C4655q c4655q, t tVar, boolean z3, int i7) {
        String strValueOf = String.valueOf(c4655q);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
        sb2.append("Decoder init failed: [");
        sb2.append(i7);
        sb2.append("], ");
        sb2.append(strValueOf);
        String string = sb2.toString();
        String str = c4655q.f39178l;
        String str2 = i7 < 0 ? "neg_" : "";
        int iAbs = Math.abs(i7);
        StringBuilder sb3 = new StringBuilder(str2.length() + 71);
        sb3.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
        sb3.append(str2);
        sb3.append(iAbs);
        this(string, tVar, str, z3, null, sb3.toString());
    }

    public o(String str, Throwable th, String str2, boolean z3, n nVar, String str3) {
        super(str, th);
        this.f4237a = str2;
        this.f4238b = z3;
        this.f4239c = nVar;
        this.f4240d = str3;
    }
}
