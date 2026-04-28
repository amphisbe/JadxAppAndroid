package p3;

import J9.A;
import android.net.Uri;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f35952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnumC4197e f35954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Uri uri, MainActivity mainActivity, EnumC4197e enumC4197e, N9.d dVar) {
        super(2, dVar);
        this.f35952c = uri;
        this.f35953d = mainActivity;
        this.f35954e = enumC4197e;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        j jVar = new j(this.f35952c, this.f35953d, this.f35954e, dVar);
        jVar.f35951b = obj;
        return jVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r8.f35950a
            J9.A r2 = J9.A.f4453a
            r3 = 2
            r4 = 1
            com.chuckerteam.chucker.internal.ui.MainActivity r5 = r8.f35953d
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            I4.d.u(r9)
            goto L63
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            I4.d.u(r9)     // Catch: java.lang.Throwable -> L20
            goto L34
        L20:
            r9 = move-exception
            goto L37
        L22:
            I4.d.u(r9)
            java.lang.Object r9 = r8.f35951b
            ob.A r9 = (ob.InterfaceC4131A) r9
            p3.e r9 = r8.f35954e
            r8.f35950a = r4     // Catch: java.lang.Throwable -> L20
            java.lang.Object r9 = com.chuckerteam.chucker.internal.ui.MainActivity.i(r5, r9, r8)     // Catch: java.lang.Throwable -> L20
            if (r9 != r0) goto L34
            return r0
        L34:
            dc.J r9 = (dc.J) r9     // Catch: java.lang.Throwable -> L20
            goto L3b
        L37:
            J9.k r9 = I4.d.e(r9)
        L3b:
            boolean r1 = r9 instanceof J9.k
            r4 = 0
            if (r1 == 0) goto L41
            r9 = r4
        L41:
            dc.J r9 = (dc.J) r9
            if (r9 != 0) goto L46
            return r2
        L46:
            android.content.ContentResolver r1 = r5.getContentResolver()
            java.lang.String r6 = "getContentResolver(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            r8.f35950a = r3
            vb.e r3 = ob.M.f35587a
            vb.d r3 = vb.ExecutorC4544d.f38378a
            o3.g r6 = new o3.g
            android.net.Uri r7 = r8.f35952c
            r6.<init>(r1, r7, r9, r4)
            java.lang.Object r9 = ob.AbstractC4133C.G(r3, r6, r8)
            if (r9 != r0) goto L63
            return r0
        L63:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L6f
            r9 = 2131886200(0x7f120078, float:1.9406972E38)
            goto L72
        L6f:
            r9 = 2131886198(0x7f120076, float:1.9406968E38)
        L72:
            android.content.Context r0 = r5.getApplicationContext()
            r1 = 0
            android.widget.Toast r9 = android.widget.Toast.makeText(r0, r9, r1)
            r9.show()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
