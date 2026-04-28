package q5;

/* JADX INFO: renamed from: q5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4271a implements I9.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f36345c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f36346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f36347b;

    public static I9.a a(b bVar) {
        if (bVar instanceof C4271a) {
            return bVar;
        }
        C4271a c4271a = new C4271a();
        c4271a.f36347b = f36345c;
        c4271a.f36346a = bVar;
        return c4271a;
    }

    @Override // I9.a
    public final Object get() {
        Object obj = this.f36347b;
        Object obj2 = f36345c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f36347b;
                    if (obj == obj2) {
                        obj = this.f36346a.get();
                        Object obj3 = this.f36347b;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f36347b = obj;
                        this.f36346a = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
