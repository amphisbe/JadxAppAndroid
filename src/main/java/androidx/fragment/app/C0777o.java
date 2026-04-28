package androidx.fragment.app;

import android.view.ViewGroup;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0777o extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10094e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0779q f10095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10097h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0777o(C0779q c0779q, ViewGroup viewGroup, Object obj) {
        super(0);
        this.f10095f = c0779q;
        this.f10097h = viewGroup;
        this.f10096g = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    @Override // W9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r6 = this;
            int r0 = r6.f10094e
            switch(r0) {
                case 0: goto L75;
                default: goto L5;
            }
        L5:
            androidx.fragment.app.q r0 = r6.f10095f
            java.util.ArrayList r1 = r0.f10116c
            androidx.fragment.app.D0 r2 = r0.f10119f
            boolean r3 = r1.isEmpty()
            r4 = 2
            java.lang.String r5 = "FragmentManager"
            if (r3 == 0) goto L15
            goto L57
        L15:
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L57
            java.lang.Object r3 = r1.next()
            androidx.fragment.app.r r3 = (androidx.fragment.app.r) r3
            androidx.fragment.app.I0 r3 = r3.f10081a
            boolean r3 = r3.f9936g
            if (r3 != 0) goto L19
            boolean r1 = android.util.Log.isLoggable(r5, r4)
            if (r1 == 0) goto L36
            java.lang.String r1 = "Completing animating immediately"
            android.util.Log.v(r5, r1)
        L36:
            I.e r1 = new I.e
            r1.<init>()
            java.util.ArrayList r3 = r0.f10116c
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            androidx.fragment.app.r r3 = (androidx.fragment.app.r) r3
            androidx.fragment.app.I0 r3 = r3.f10081a
            androidx.fragment.app.Fragment r3 = r3.f9932c
            androidx.fragment.app.m r4 = new androidx.fragment.app.m
            r5 = 2
            r4.<init>(r0, r5)
            java.lang.Object r0 = r6.f10096g
            r2.u(r3, r0, r1, r4)
            r1.c()
            goto L72
        L57:
            boolean r1 = android.util.Log.isLoggable(r5, r4)
            if (r1 == 0) goto L62
            java.lang.String r1 = "Animating to start"
            android.util.Log.v(r5, r1)
        L62:
            java.lang.Object r1 = r0.f10128q
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.fragment.app.d r3 = new androidx.fragment.app.d
            android.view.ViewGroup r4 = r6.f10097h
            r5 = 1
            r3.<init>(r5, r0, r4)
            r2.d(r1, r3)
        L72:
            J9.A r0 = J9.A.f4453a
            return r0
        L75:
            androidx.fragment.app.q r0 = r6.f10095f
            androidx.fragment.app.D0 r0 = r0.f10119f
            android.view.ViewGroup r1 = r6.f10097h
            java.lang.Object r2 = r6.f10096g
            r0.e(r1, r2)
            J9.A r0 = J9.A.f4453a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0777o.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0777o(C0779q c0779q, Object obj, ViewGroup viewGroup) {
        super(0);
        this.f10095f = c0779q;
        this.f10096g = obj;
        this.f10097h = viewGroup;
    }
}
