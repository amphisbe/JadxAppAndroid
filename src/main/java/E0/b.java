package E0;

import A0.A;
import android.media.MediaCodec;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f2050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f2052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f2053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f2057i;
    public final C4015c j;

    public b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f2057i = cryptoInfo;
        this.j = A.f7a >= 24 ? new C4015c(cryptoInfo) : null;
    }
}
