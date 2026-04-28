package k2;

import J9.A;
import W9.p;
import f2.C3429c;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: k2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3754g extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3756i f33756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2.h f33757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2.l f33759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3429c f33760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n2.b f33761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C3759l f33762h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3754g(C3756i c3756i, p2.h hVar, Object obj, p2.l lVar, C3429c c3429c, n2.b bVar, C3759l c3759l, N9.d dVar) {
        super(2, dVar);
        this.f33756b = c3756i;
        this.f33757c = hVar;
        this.f33758d = obj;
        this.f33759e = lVar;
        this.f33760f = c3429c;
        this.f33761g = bVar;
        this.f33762h = c3759l;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3754g(this.f33756b, this.f33757c, this.f33758d, this.f33759e, this.f33760f, this.f33761g, this.f33762h, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3754g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            r14 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r14.f33755a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            I4.d.u(r15)
            goto L2c
        Ld:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L15:
            I4.d.u(r15)
            r14.f33755a = r2
            p2.l r6 = r14.f33759e
            f2.c r7 = r14.f33760f
            k2.i r3 = r14.f33756b
            p2.h r4 = r14.f33757c
            java.lang.Object r5 = r14.f33758d
            r8 = r14
            java.lang.Object r15 = k2.C3756i.b(r3, r4, r5, r6, r7, r8)
            if (r15 != r0) goto L2c
            return r0
        L2c:
            k2.a r15 = (k2.C3748a) r15
            k2.i r0 = r14.f33756b
            Z6.a r0 = r0.f33775c
            p2.h r1 = r14.f33757c
            int r1 = r1.f35891z
            boolean r1 = m.AbstractC3879d.d(r1)
            r3 = 0
            r4 = 0
            n2.b r5 = r14.f33761g
            if (r1 != 0) goto L42
        L40:
            r0 = r3
            goto L96
        L42:
            java.lang.Object r0 = r0.f8862b
            f2.k r0 = (f2.k) r0
            J9.n r0 = r0.f31768c
            java.lang.Object r0 = r0.getValue()
            n2.d r0 = (n2.d) r0
            if (r0 == 0) goto L40
            if (r5 != 0) goto L53
            goto L40
        L53:
            android.graphics.drawable.Drawable r1 = r15.f33711a
            boolean r6 = r1 instanceof android.graphics.drawable.BitmapDrawable
            if (r6 == 0) goto L5c
            android.graphics.drawable.BitmapDrawable r1 = (android.graphics.drawable.BitmapDrawable) r1
            goto L5d
        L5c:
            r1 = r4
        L5d:
            if (r1 == 0) goto L40
            android.graphics.Bitmap r1 = r1.getBitmap()
            if (r1 != 0) goto L66
            goto L40
        L66:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            boolean r7 = r15.f33712b
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "coil#is_sampled"
            r6.put(r8, r7)
            java.lang.String r7 = r15.f33714d
            if (r7 == 0) goto L7f
            java.lang.String r8 = "coil#disk_cache_key"
            r6.put(r8, r7)
        L7f:
            java.util.Map r7 = r5.f34878b
            java.util.Map r7 = U8.b.U(r7)
            n2.b r8 = new n2.b
            java.lang.String r9 = r5.f34877a
            r8.<init>(r9, r7)
            java.util.Map r6 = U8.b.U(r6)
            n2.h r0 = r0.f34881a
            r0.d(r8, r1, r6)
            r0 = r2
        L96:
            android.graphics.drawable.Drawable r7 = r15.f33711a
            if (r0 == 0) goto L9c
            r10 = r5
            goto L9d
        L9c:
            r10 = r4
        L9d:
            android.graphics.Bitmap$Config[] r0 = u2.g.f37762a
            k2.l r0 = r14.f33762h
            if (r0 == 0) goto La9
            boolean r0 = r0.f33787g
            if (r0 == 0) goto La9
            r13 = r2
            goto Laa
        La9:
            r13 = r3
        Laa:
            p2.o r0 = new p2.o
            java.lang.String r11 = r15.f33714d
            boolean r12 = r15.f33712b
            p2.h r8 = r14.f33757c
            int r9 = r15.f33713c
            r6 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C3754g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
