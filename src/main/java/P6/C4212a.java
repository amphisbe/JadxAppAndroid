package p6;

import java.util.Collections;
import java.util.HashSet;
import k6.AbstractC3777b;

/* JADX INFO: renamed from: p6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4212a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f36037a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f36038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f36039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC4215d f36042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f36043g;

    public C4212a(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f36038b = hashSet;
        this.f36039c = new HashSet();
        this.f36040d = 0;
        this.f36041e = 0;
        this.f36043g = new HashSet();
        hashSet.add(q.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC3777b.f(cls2, "Null interface");
            this.f36038b.add(q.a(cls2));
        }
    }

    public final void a(C4220i c4220i) {
        if (this.f36038b.contains(c4220i.f36065a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        this.f36039c.add(c4220i);
    }

    public final C4213b b() {
        if (this.f36042f != null) {
            return new C4213b(this.f36037a, new HashSet(this.f36038b), new HashSet(this.f36039c), this.f36040d, this.f36041e, this.f36042f, this.f36043g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public final void c() {
        if (!(this.f36040d == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        this.f36040d = 2;
    }

    public C4212a(q qVar, q[] qVarArr) {
        HashSet hashSet = new HashSet();
        this.f36038b = hashSet;
        this.f36039c = new HashSet();
        this.f36040d = 0;
        this.f36041e = 0;
        this.f36043g = new HashSet();
        hashSet.add(qVar);
        for (q qVar2 : qVarArr) {
            AbstractC3777b.f(qVar2, "Null interface");
        }
        Collections.addAll(this.f36038b, qVarArr);
    }
}
