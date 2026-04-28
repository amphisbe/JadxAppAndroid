package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0741s implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0743u f9856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0743u f9857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9858c = false;

    public AbstractC0741s(AbstractC0743u abstractC0743u) {
        this.f9856a = abstractC0743u;
        this.f9857b = (AbstractC0743u) abstractC0743u.d(4);
    }

    public static void d(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2) {
        X x3 = X.f9774c;
        x3.getClass();
        x3.a(abstractC0743u.getClass()).e(abstractC0743u, abstractC0743u2);
    }

    public final AbstractC0743u a() {
        AbstractC0743u abstractC0743uB = b();
        if (abstractC0743uB.g()) {
            return abstractC0743uB;
        }
        throw new g0();
    }

    public final AbstractC0743u b() {
        if (this.f9858c) {
            return this.f9857b;
        }
        AbstractC0743u abstractC0743u = this.f9857b;
        abstractC0743u.getClass();
        X x3 = X.f9774c;
        x3.getClass();
        x3.a(abstractC0743u.getClass()).makeImmutable(abstractC0743u);
        this.f9858c = true;
        return this.f9857b;
    }

    public final void c() {
        if (this.f9858c) {
            AbstractC0743u abstractC0743u = (AbstractC0743u) this.f9857b.d(4);
            d(abstractC0743u, this.f9857b);
            this.f9857b = abstractC0743u;
            this.f9858c = false;
        }
    }

    public final Object clone() {
        AbstractC0741s abstractC0741s = (AbstractC0741s) this.f9856a.d(5);
        AbstractC0743u abstractC0743uB = b();
        abstractC0741s.c();
        d(abstractC0741s.f9857b, abstractC0743uB);
        return abstractC0741s;
    }
}
