package ob;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4141d implements InterfaceC4151i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4139c[] f35614a;

    public C4141d(C4139c[] c4139cArr) {
        this.f35614a = c4139cArr;
    }

    @Override // ob.InterfaceC4151i
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (C4139c c4139c : this.f35614a) {
            O o9 = c4139c.f35612f;
            if (o9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handle");
                o9 = null;
            }
            o9.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f35614a + ']';
    }
}
