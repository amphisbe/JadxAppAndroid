package F4;

import J9.A;
import W9.p;
import android.app.Activity;
import com.example.shortsky.modules.launch.LaunchActivity;
import java.util.Iterator;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f2926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f2927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f2930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LaunchActivity launchActivity, N9.d dVar) {
        super(2, dVar);
        this.f2930e = launchActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        c cVar = new c(this.f2930e, dVar);
        cVar.f2929d = obj;
        return cVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0053 -> B:14:0x0056). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r7.f2928c
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.util.Iterator r1 = r7.f2927b
            android.app.Activity r3 = r7.f2926a
            java.lang.Object r4 = r7.f2929d
            ob.A r4 = (ob.InterfaceC4131A) r4
            I4.d.u(r8)
            goto L56
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            I4.d.u(r8)
            java.lang.Object r8 = r7.f2929d
            ob.A r8 = (ob.InterfaceC4131A) r8
            java.util.List r1 = F4.e.f2933a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            com.example.shortsky.modules.launch.LaunchActivity r3 = r7.f2930e
            r4 = r8
        L2f:
            boolean r8 = r1.hasNext()
            r5 = 0
            if (r8 == 0) goto L5b
            java.lang.Object r8 = r1.next()
            F4.f r8 = (F4.f) r8
            F4.b r6 = new F4.b
            r6.<init>(r8, r3, r5)
            ob.G r8 = ob.AbstractC4133C.g(r4, r6)
            r7.f2929d = r4
            r7.f2926a = r3
            r7.f2927b = r1
            r7.f2928c = r2
            java.lang.Object r8 = r8.s(r7)
            O9.a r5 = O9.a.f6161a
            if (r8 != r0) goto L56
            return r0
        L56:
            F4.k r8 = (F4.k) r8
            if (r8 == 0) goto L2f
            return r8
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F4.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
