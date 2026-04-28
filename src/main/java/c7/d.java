package C7;

import a5.AbstractC0702b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Serializable f989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f992i;
    public boolean j;

    public d(int i7) {
        switch (i7) {
            case 1:
                this.f984a = new HashMap();
                this.f985b = new HashMap();
                this.f986c = new HashMap();
                this.f987d = new HashSet();
                this.f988e = new HashSet();
                this.f989f = new HashSet();
                this.f990g = new HashMap();
                this.f991h = new HashSet();
                this.f992i = new WeakHashMap();
                break;
            default:
                this.f984a = new HashMap();
                this.f985b = new HashMap();
                this.f986c = new HashMap();
                this.f987d = new HashSet();
                this.f988e = new HashSet();
                this.f989f = new HashSet();
                this.f990g = new HashMap();
                this.f991h = new HashSet();
                this.f992i = new WeakHashMap();
                break;
        }
    }

    public void a() {
        D9.c cVar = (D9.c) this.f991h;
        if (cVar != null) {
            ArrayList arrayList = (ArrayList) this.f985b;
            cVar.a();
            cVar.f1531e = true;
            E9.b bVar = (E9.b) cVar.k.f1536a;
            bVar.l(9);
            bVar.b(1, cVar.f1529c);
            int i7 = cVar.f1530d;
            if (i7 != 0) {
                bVar.b(5, i7);
            }
            int i9 = cVar.f1528b;
            if (i9 != 0) {
                bVar.b(6, i9);
            }
            int i10 = cVar.f1533g;
            if (i10 != 0) {
                bVar.d(0, AbstractC0702b.l(bVar, i10, cVar.f1534h));
            }
            int i11 = cVar.f1535i;
            if (i11 != 0) {
                bVar.d(4, AbstractC0702b.l(bVar, i11, cVar.j));
            }
            short s3 = (short) cVar.f1527a;
            if (bVar.f2386l || s3 != 0) {
                bVar.c(s3);
                bVar.k(2);
            }
            int i12 = cVar.f1532f;
            if (i12 != 0) {
                bVar.a(3, i12);
            }
            arrayList.add(Integer.valueOf(bVar.f()));
            this.f991h = null;
        }
    }

    public void b() {
        if (this.j) {
            throw new IllegalStateException("Already finished");
        }
    }

    public D9.c c(int i7, String str) {
        b();
        a();
        D9.c cVar = new D9.c((D9.d) this.f992i, str, i7);
        this.f991h = cVar;
        return cVar;
    }

    public d(D9.d dVar) {
        this.f992i = dVar;
        this.f985b = new ArrayList();
        this.f986c = new ArrayList();
        this.f984a = "MockData";
    }
}
