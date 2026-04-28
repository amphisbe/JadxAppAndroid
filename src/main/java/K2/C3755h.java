package k2;

import J9.A;
import W9.p;
import f2.C3429c;
import java.util.List;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: k2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3755h extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f33763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p2.l f33764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f33768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3756i f33769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C3748a f33770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p2.l f33771i;
    public final /* synthetic */ List j;
    public final /* synthetic */ C3429c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p2.h f33772l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3755h(C3756i c3756i, C3748a c3748a, p2.l lVar, List list, C3429c c3429c, p2.h hVar, N9.d dVar) {
        super(2, dVar);
        this.f33769g = c3756i;
        this.f33770h = c3748a;
        this.f33771i = lVar;
        this.j = list;
        this.k = c3429c;
        this.f33772l = hVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C3755h c3755h = new C3755h(this.f33769g, this.f33770h, this.f33771i, this.j, this.k, this.f33772l, dVar);
        c3755h.f33768f = obj;
        return c3755h;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3755h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Path cross not found for [B:16:0x004f, B:10:0x0037], limit reached: 24 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0089 -> B:22:0x008c). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r14.f33767e
            k2.a r2 = r14.f33770h
            f2.c r3 = r14.k
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 != r4) goto L20
            int r1 = r14.f33766d
            int r5 = r14.f33765c
            p2.l r6 = r14.f33764b
            java.util.List r7 = r14.f33763a
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r14.f33768f
            ob.A r8 = (ob.InterfaceC4131A) r8
            I4.d.u(r15)
            goto L8c
        L20:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L28:
            I4.d.u(r15)
            java.lang.Object r15 = r14.f33768f
            ob.A r15 = (ob.InterfaceC4131A) r15
            android.graphics.drawable.Drawable r1 = r2.f33711a
            boolean r5 = r1 instanceof android.graphics.drawable.BitmapDrawable
            p2.l r6 = r14.f33771i
            if (r5 == 0) goto L4f
            r5 = r1
            android.graphics.drawable.BitmapDrawable r5 = (android.graphics.drawable.BitmapDrawable) r5
            android.graphics.Bitmap r5 = r5.getBitmap()
            android.graphics.Bitmap$Config r7 = r5.getConfig()
            if (r7 != 0) goto L46
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
        L46:
            android.graphics.Bitmap$Config[] r8 = u2.g.f37762a
            boolean r7 = K9.AbstractC0528l.q0(r8, r7)
            if (r7 == 0) goto L4f
            goto L5b
        L4f:
            android.graphics.Bitmap$Config r5 = r6.f35895b
            q2.f r7 = r6.f35897d
            int r8 = r6.f35898e
            boolean r9 = r6.f35899f
            android.graphics.Bitmap r5 = a.AbstractC0687a.f(r1, r5, r7, r8, r9)
        L5b:
            r3.getClass()
            java.util.List r1 = r14.j
            int r7 = r1.size()
            r8 = 0
            r12 = r8
            r8 = r15
            r15 = r5
            r5 = r12
            r13 = r7
            r7 = r1
            r1 = r13
        L6c:
            if (r5 >= r1) goto L97
            java.lang.Object r9 = r7.get(r5)
            s2.c r9 = (s2.InterfaceC4409c) r9
            q2.f r10 = r6.f35897d
            r14.f33768f = r8
            r11 = r7
            java.util.List r11 = (java.util.List) r11
            r14.f33763a = r11
            r14.f33764b = r6
            r14.f33765c = r5
            r14.f33766d = r1
            r14.f33767e = r4
            android.graphics.Bitmap r15 = r9.a(r15, r10)
            if (r15 != r0) goto L8c
            return r0
        L8c:
            android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
            N9.i r9 = r8.getCoroutineContext()
            ob.AbstractC4133C.m(r9)
            int r5 = r5 + r4
            goto L6c
        L97:
            r3.getClass()
            p2.h r0 = r14.f33772l
            android.content.Context r0 = r0.f35868a
            android.content.res.Resources r0 = r0.getResources()
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            r1.<init>(r0, r15)
            k2.a r15 = new k2.a
            boolean r0 = r2.f33712b
            int r3 = r2.f33713c
            java.lang.String r2 = r2.f33714d
            r15.<init>(r1, r0, r3, r2)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C3755h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
