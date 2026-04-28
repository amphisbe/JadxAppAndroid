package H0;

/* JADX INFO: renamed from: H0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0482c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0482c f3599e = new C0482c(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3603d;

    public C0482c(int i7, int i9, int i10) {
        this.f3600a = i7;
        this.f3601b = i9;
        this.f3602c = i10;
        this.f3603d = A0.A.t(i10) ? A0.A.p(i10, i9) : -1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(83);
        sb2.append("AudioFormat[sampleRate=");
        sb2.append(this.f3600a);
        sb2.append(", channelCount=");
        sb2.append(this.f3601b);
        sb2.append(", encoding=");
        sb2.append(this.f3602c);
        sb2.append(']');
        return sb2.toString();
    }
}
