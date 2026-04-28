package r4;

import W9.l;
import com.example.shortsky.modules.launch.LaunchActivity;

/* JADX INFO: renamed from: r4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4340a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f36925b;

    public /* synthetic */ C4340a(LaunchActivity launchActivity, int i7) {
        this.f36924a = i7;
        this.f36925b = launchActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    @Override // W9.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 3
            r1 = 0
            J9.A r2 = J9.A.f4453a
            com.example.shortsky.modules.launch.LaunchActivity r3 = r7.f36925b
            int r4 = r7.f36924a
            switch(r4) {
                case 0: goto L31;
                case 1: goto L2b;
                case 2: goto L14;
                default: goto Lb;
            }
        Lb:
            t8.f r8 = (t8.f) r8
            r8.c()
            r3.t()
            return r2
        L14:
            t8.f r8 = (t8.f) r8
            r8.c()
            int r8 = com.example.shortsky.modules.launch.LaunchActivity.f19337i
            r3.getClass()
            androidx.lifecycle.LifecycleCoroutineScope r8 = androidx.view.LifecycleOwnerKt.getLifecycleScope(r3)
            r4.b r4 = new r4.b
            r4.<init>(r3, r1)
            ob.AbstractC4133C.w(r8, r1, r1, r4, r0)
            return r2
        L2b:
            t8.f r8 = (t8.f) r8
            r3.t()
            return r2
        L31:
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            int r4 = com.example.shortsky.modules.launch.LaunchActivity.f19337i
            java.lang.String r4 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
            r4 = -1
            java.lang.String r5 = "runnable"
            java.lang.String r6 = "handler"
            if (r8 == r4) goto L71
            r4 = 2
            if (r8 == r4) goto L4b
            if (r8 == r0) goto L71
            goto L88
        L4b:
            boolean r8 = r3.f19338d
            if (r8 != 0) goto L88
            boolean r8 = r3.isDestroyed()
            if (r8 != 0) goto L88
            boolean r8 = r3.isFinishing()
            if (r8 == 0) goto L5c
            goto L88
        L5c:
            android.os.Handler r8 = r3.f19339e
            if (r8 != 0) goto L64
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r8 = r1
        L64:
            d6.w r0 = r3.f19340f
            if (r0 != 0) goto L6c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            goto L6d
        L6c:
            r1 = r0
        L6d:
            r8.removeCallbacks(r1)
            goto L88
        L71:
            android.os.Handler r8 = r3.f19339e
            if (r8 != 0) goto L79
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r8 = r1
        L79:
            d6.w r0 = r3.f19340f
            if (r0 != 0) goto L81
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            goto L82
        L81:
            r1 = r0
        L82:
            r8.removeCallbacks(r1)
            r3.s()
        L88:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.C4340a.invoke(java.lang.Object):java.lang.Object");
    }
}
