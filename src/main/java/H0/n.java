package H0;

import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class n extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4655q f3631b;

    public n(int i7, int i9, int i10, int i11, C4655q c4655q, boolean z3, RuntimeException runtimeException) {
        String str = z3 ? " (recoverable)" : "";
        StringBuilder sb2 = new StringBuilder(str.length() + 80);
        sb2.append("AudioTrack init failed ");
        sb2.append(i7);
        sb2.append(" Config(");
        sb2.append(i9);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        super(com.mbridge.msdk.video.bt.component.e.i(sb2, ")", str), runtimeException);
        this.f3630a = z3;
        this.f3631b = c4655q;
    }
}
