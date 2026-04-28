package Ja;

import androidx.datastore.preferences.protobuf.c0;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class F implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4509b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f4511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f4512e;

    public /* synthetic */ F(AbstractMap abstractMap, int i7) {
        this.f4508a = i7;
        this.f4512e = abstractMap;
    }

    public final Iterator a() {
        switch (this.f4508a) {
            case 0:
                if (this.f4511d == null) {
                    this.f4511d = ((A) this.f4512e).f4500c.entrySet().iterator();
                }
                break;
            default:
                if (this.f4511d == null) {
                    this.f4511d = ((c0) this.f4512e).f9794c.entrySet().iterator();
                }
                break;
        }
        return this.f4511d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4508a) {
            case 0:
                if (this.f4509b + 1 < ((A) this.f4512e).f4499b.size() || a().hasNext()) {
                }
                break;
            default:
                int i7 = this.f4509b + 1;
                c0 c0Var = (c0) this.f4512e;
                if (i7 >= c0Var.f9793b.size()) {
                    if (c0Var.f9794c.isEmpty() || !a().hasNext()) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4508a) {
            case 0:
                this.f4510c = true;
                int i7 = this.f4509b + 1;
                this.f4509b = i7;
                A a3 = (A) this.f4512e;
                if (i7 >= a3.f4499b.size()) {
                }
                break;
            default:
                this.f4510c = true;
                int i9 = this.f4509b + 1;
                this.f4509b = i9;
                c0 c0Var = (c0) this.f4512e;
                if (i9 >= c0Var.f9793b.size()) {
                }
                break;
        }
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractMap abstractMap = this.f4512e;
        switch (this.f4508a) {
            case 0:
                if (!this.f4510c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f4510c = false;
                int i7 = A.f4497f;
                A a3 = (A) abstractMap;
                a3.b();
                if (this.f4509b >= a3.f4499b.size()) {
                    a().remove();
                    return;
                }
                int i9 = this.f4509b;
                this.f4509b = i9 - 1;
                a3.g(i9);
                return;
            default:
                if (!this.f4510c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f4510c = false;
                int i10 = c0.f9791g;
                c0 c0Var = (c0) abstractMap;
                c0Var.b();
                if (this.f4509b >= c0Var.f9793b.size()) {
                    a().remove();
                    return;
                }
                int i11 = this.f4509b;
                this.f4509b = i11 - 1;
                c0Var.h(i11);
                return;
        }
    }
}
