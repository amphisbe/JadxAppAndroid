package zb;

import N9.g;
import N9.h;
import N9.i;
import W9.p;
import ob.InterfaceC4169y;

/* JADX INFO: renamed from: zb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4755b implements InterfaceC4169y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4754a f39951a = C4754a.f39949a;

    public final boolean equals(Object obj) {
        return (obj instanceof C4755b) || (obj instanceof C4754a);
    }

    @Override // N9.i
    public Object fold(Object obj, p pVar) {
        return this.f39951a.fold(obj, pVar);
    }

    @Override // N9.i
    public g get(h hVar) {
        return this.f39951a.get(hVar);
    }

    @Override // N9.g
    public h getKey() {
        return this.f39951a.getKey();
    }

    @Override // ob.InterfaceC4169y
    public void handleException(i iVar, Throwable th) {
        this.f39951a.getClass();
        synchronized (C4754a.f39950b) {
        }
    }

    public final int hashCode() {
        return C4754a.f39949a.hashCode();
    }

    @Override // N9.i
    public i minusKey(h hVar) {
        return this.f39951a.minusKey(hVar);
    }

    @Override // N9.i
    public i plus(i iVar) {
        return this.f39951a.plus(iVar);
    }
}
