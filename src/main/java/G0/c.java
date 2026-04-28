package G0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements A0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3142a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3145d;

    public /* synthetic */ c(x xVar, int i7, long j) {
        this.f3143b = xVar;
        this.f3145d = i7;
        this.f3144c = j;
    }

    @Override // A0.k
    public final void invoke(Object obj) {
        switch (this.f3142a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                int i7 = this.f3145d;
                long j = this.f3144c;
                x xVar = this.f3143b;
                ((y) null).L();
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                long j9 = this.f3144c;
                int i9 = this.f3145d;
                x xVar2 = this.f3143b;
                ((y) null).y();
                return;
        }
    }

    public /* synthetic */ c(x xVar, long j, int i7) {
        this.f3143b = xVar;
        this.f3144c = j;
        this.f3145d = i7;
    }
}
