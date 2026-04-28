package tb;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: tb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4465c implements InterfaceC4131A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N9.i f37649a;

    public C4465c(N9.i iVar) {
        this.f37649a = iVar;
    }

    @Override // ob.InterfaceC4131A
    public final N9.i getCoroutineContext() {
        return this.f37649a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f37649a + ')';
    }
}
