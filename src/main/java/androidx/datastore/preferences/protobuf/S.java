package androidx.datastore.preferences.protobuf;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class S implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0743u f9769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f9770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0736m f9771c;

    public S(i0 i0Var, C0736m c0736m, AbstractC0743u abstractC0743u) {
        this.f9770b = i0Var;
        c0736m.getClass();
        this.f9771c = c0736m;
        this.f9769a = abstractC0743u;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void a(Object obj, I i7) {
        this.f9771c.getClass();
        AbstractC4549a.o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final int b(AbstractC0724a abstractC0724a) {
        this.f9770b.getClass();
        h0 h0Var = ((AbstractC0743u) abstractC0724a).unknownFields;
        int i7 = h0Var.f9819d;
        if (i7 != -1) {
            return i7;
        }
        int iT = 0;
        for (int i9 = 0; i9 < h0Var.f9816a; i9++) {
            int i10 = h0Var.f9817b[i9] >>> 3;
            iT += C0732i.t(3, (C0729f) h0Var.f9818c[i9]) + C0732i.L(2, i10) + (C0732i.K(1) * 2);
        }
        h0Var.f9819d = iT;
        return iT;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void c(Object obj, E5.h hVar, C0735l c0735l) {
        this.f9770b.getClass();
        AbstractC0743u abstractC0743u = (AbstractC0743u) obj;
        if (abstractC0743u.unknownFields == h0.f9815f) {
            abstractC0743u.unknownFields = h0.b();
        }
        this.f9771c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final boolean d(AbstractC0743u abstractC0743u, Object obj) {
        this.f9770b.getClass();
        return abstractC0743u.unknownFields.equals(((AbstractC0743u) obj).unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void e(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2) {
        b0.B(this.f9770b, abstractC0743u, abstractC0743u2);
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final int f(AbstractC0743u abstractC0743u) {
        this.f9770b.getClass();
        return abstractC0743u.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final boolean isInitialized(Object obj) {
        this.f9771c.getClass();
        AbstractC4549a.o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void makeImmutable(Object obj) {
        this.f9770b.getClass();
        ((AbstractC0743u) obj).unknownFields.f9820e = false;
        this.f9771c.getClass();
        AbstractC4549a.o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final Object newInstance() {
        return ((AbstractC0741s) this.f9769a.d(5)).b();
    }
}
