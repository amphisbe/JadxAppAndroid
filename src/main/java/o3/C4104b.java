package o3;

import J9.A;
import android.graphics.Bitmap;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: o3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4104b extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f35379a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4104b(Bitmap bitmap, N9.d dVar) {
        super(2, dVar);
        this.f35379a = bitmap;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4104b(this.f35379a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4104b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01d0  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.C4104b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
