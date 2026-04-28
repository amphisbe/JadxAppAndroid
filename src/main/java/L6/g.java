package L6;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements I6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5354a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5355b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I6.c f5356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f5357d;

    public g(e eVar) {
        this.f5357d = eVar;
    }

    @Override // I6.g
    public final I6.g f(String str) {
        if (this.f5354a) {
            throw new I6.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5354a = true;
        this.f5357d.h(this.f5356c, str, this.f5355b);
        return this;
    }

    @Override // I6.g
    public final I6.g g(boolean z3) {
        if (this.f5354a) {
            throw new I6.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5354a = true;
        this.f5357d.g(this.f5356c, z3 ? 1 : 0, this.f5355b);
        return this;
    }
}
