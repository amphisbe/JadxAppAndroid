package y3;

import J9.A;
import P9.j;
import W9.p;
import ob.InterfaceC4131A;
import qb.C4294d;

/* JADX INFO: renamed from: y3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4671a extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4294d f39298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f39300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f39301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4671a(f fVar, long j, N9.d dVar) {
        super(2, dVar);
        this.f39300c = fVar;
        this.f39301d = j;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4671a(this.f39300c, this.f39301d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4671a) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0071 -> B:16:0x0074). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.C4671a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
