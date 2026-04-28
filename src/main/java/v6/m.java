package v6;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f38255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D6.e f38256c;

    public /* synthetic */ m(p pVar, D6.e eVar, int i7) {
        this.f38254a = i7;
        this.f38255b = pVar;
        this.f38256c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38254a) {
            case 0:
                this.f38255b.a(this.f38256c);
                break;
            default:
                this.f38255b.a(this.f38256c);
                break;
        }
    }
}
