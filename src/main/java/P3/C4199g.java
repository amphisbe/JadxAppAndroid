package p3;

import J9.A;
import android.content.Context;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: p3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4199g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f35943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P9.j f35944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f35945e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4199g(MainActivity mainActivity, Context context, W9.p pVar, String str, N9.d dVar) {
        super(2, dVar);
        this.f35942b = mainActivity;
        this.f35943c = context;
        this.f35944d = (P9.j) pVar;
        this.f35945e = str;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4199g(this.f35942b, this.f35943c, this.f35944d, this.f35945e, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4199g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Type inference failed for: r1v2, types: [P9.j, W9.p] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r10.f35941a
            J9.A r2 = J9.A.f4453a
            java.lang.String r3 = "getString(...)"
            android.content.Context r4 = r10.f35943c
            r5 = 3
            r6 = 1
            r7 = 2
            com.chuckerteam.chucker.internal.ui.MainActivity r8 = r10.f35942b
            if (r1 == 0) goto L2b
            if (r1 == r6) goto L27
            if (r1 == r7) goto L23
            if (r1 != r5) goto L1b
            I4.d.u(r11)
            goto L7c
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L23:
            I4.d.u(r11)
            goto L65
        L27:
            I4.d.u(r11)
            goto L44
        L2b:
            I4.d.u(r11)
            int r11 = com.chuckerteam.chucker.internal.ui.MainActivity.f19134g
            androidx.lifecycle.ViewModelLazy r11 = r8.f19135a
            java.lang.Object r11 = r11.getValue()
            p3.p r11 = (p3.p) r11
            r10.f35941a = r6
            r11.getClass()
            java.lang.Object r11 = p3.p.a(r10)
            if (r11 != r0) goto L44
            return r0
        L44:
            java.util.List r11 = (java.util.List) r11
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L5a
            r11 = 2131886191(0x7f12006f, float:1.9406954E38)
            java.lang.String r11 = r4.getString(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r3)
            p3.AbstractActivityC4193a.h(r8, r11)
            return r2
        L5a:
            r10.f35941a = r7
            P9.j r1 = r10.f35944d
            java.lang.Object r11 = r1.invoke(r11, r10)
            if (r11 != r0) goto L65
            return r0
        L65:
            o3.p r11 = (o3.p) r11
            vb.e r1 = ob.M.f35587a
            vb.d r1 = vb.ExecutorC4544d.f38378a
            p3.f r6 = new p3.f
            java.lang.String r7 = r10.f35945e
            r9 = 0
            r6.<init>(r11, r8, r7, r9)
            r10.f35941a = r5
            java.lang.Object r11 = ob.AbstractC4133C.G(r1, r6, r10)
            if (r11 != r0) goto L7c
            return r0
        L7c:
            android.content.Intent r11 = (android.content.Intent) r11
            if (r11 == 0) goto L84
            r8.startActivity(r11)
            goto L91
        L84:
            r11 = 2131886193(0x7f120071, float:1.9406958E38)
            java.lang.String r11 = r4.getString(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r3)
            p3.AbstractActivityC4193a.h(r8, r11)
        L91:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.C4199g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
