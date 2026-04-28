package H2;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f3782e = new z(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final A f3783f = new A(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f3785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f3786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.applinks.a f3787d;

    public w(com.facebook.applinks.a aVar) {
        z zVar = f3782e;
        this.f3784a = new ArrayList();
        this.f3786c = new HashSet();
        this.f3787d = aVar;
        this.f3785b = zVar;
    }

    public final synchronized q a(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z3 = false;
            for (v vVar : this.f3784a) {
                if (this.f3786c.contains(vVar)) {
                    z3 = true;
                } else if (vVar.f3779a.isAssignableFrom(cls) && vVar.f3780b.isAssignableFrom(cls2)) {
                    this.f3786c.add(vVar);
                    arrayList.add(vVar.f3781c.q0(this));
                    this.f3786c.remove(vVar);
                }
            }
            if (arrayList.size() > 1) {
                z zVar = this.f3785b;
                com.facebook.applinks.a aVar = this.f3787d;
                zVar.getClass();
                return new C0489b(1, arrayList, aVar);
            }
            if (arrayList.size() == 1) {
                return (q) arrayList.get(0);
            }
            if (z3) {
                return f3783f;
            }
            throw new com.bumptech.glide.h("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            this.f3786c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList b(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (v vVar : this.f3784a) {
                if (!this.f3786c.contains(vVar) && vVar.f3779a.isAssignableFrom(cls)) {
                    this.f3786c.add(vVar);
                    arrayList.add(vVar.f3781c.q0(this));
                    this.f3786c.remove(vVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (v vVar : this.f3784a) {
            if (!arrayList.contains(vVar.f3780b) && vVar.f3779a.isAssignableFrom(cls)) {
                arrayList.add(vVar.f3780b);
            }
        }
        return arrayList;
    }
}
