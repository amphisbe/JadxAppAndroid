package p6;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements O6.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f36070c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f36071a = f36070c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile O6.b f36072b;

    public m(O6.b bVar) {
        this.f36072b = bVar;
    }

    @Override // O6.b
    public final Object get() {
        Object obj = this.f36071a;
        Object obj2 = f36070c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f36071a;
                    if (obj == obj2) {
                        obj = this.f36072b.get();
                        this.f36071a = obj;
                        this.f36072b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
