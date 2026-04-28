package f4;

import E4.C0405c;
import androidx.view.MutableLiveData;
import com.example.shortsky.Config;
import com.example.shortsky.model.VideoModel;
import java.util.List;

/* JADX INFO: renamed from: f4.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3444J extends P3.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VideoModel f31829d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31831f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f31834i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J9.n f31828c = C8.a.l(new C0405c(27));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f31830e = new MutableLiveData();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f31832g = Config.INSTANCE.getWatchHelper();
    public final List j = K9.p.f0(Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.0f));
    public int k = 1;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.example.shortsky.model.UnlockModel d(int r14) {
        /*
            r13 = this;
            com.example.shortsky.model.VideoModel r0 = r13.f31829d
            if (r0 == 0) goto L76
            java.lang.String r3 = r0.getCover()
            com.example.shortsky.model.VideoModel r1 = r13.f31829d
            r2 = 1
            r4 = 0
            if (r1 == 0) goto L16
            boolean r1 = r1.isNeedBlock(r14)
            if (r1 != r2) goto L16
            r5 = r2
            goto L17
        L16:
            r5 = r4
        L17:
            int r6 = r0.getAdType()
            com.example.shortsky.data.ZiXunInfo r1 = r0.getZiXunInfo()
            if (r1 == 0) goto L2a
            java.lang.String r1 = r1.getTaskDetail()
            if (r1 != 0) goto L28
            goto L2a
        L28:
            r7 = r1
            goto L2d
        L2a:
            java.lang.String r1 = ""
            goto L28
        L2d:
            int r1 = r0.getAdType()
            if (r1 != 0) goto L37
            int r1 = r13.f31831f
        L35:
            r8 = r1
            goto L43
        L37:
            com.example.shortsky.data.ZiXunInfo r1 = r0.getZiXunInfo()
            if (r1 == 0) goto L42
            int r1 = r1.getCompleteCount()
            goto L35
        L42:
            r8 = r4
        L43:
            int r1 = r0.getAdType()
            if (r1 != 0) goto L4f
            int r1 = r0.getAdNum()
        L4d:
            r9 = r1
            goto L5b
        L4f:
            com.example.shortsky.data.ZiXunInfo r1 = r0.getZiXunInfo()
            if (r1 == 0) goto L5a
            int r1 = r1.getCount()
            goto L4d
        L5a:
            r9 = r4
        L5b:
            int r1 = r0.getAdRemain()
            if (r1 <= 0) goto L63
            r10 = r2
            goto L64
        L63:
            r10 = r4
        L64:
            java.lang.String r0 = r0.getTodayUnlockedStr()
            boolean r11 = r13.f31833h
            com.example.shortsky.model.UnlockModel r12 = new com.example.shortsky.model.UnlockModel
            r1 = r12
            r2 = r14
            r4 = r7
            r7 = r9
            r9 = r10
            r10 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L77
        L76:
            r12 = 0
        L77:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3444J.d(int):com.example.shortsky.model.UnlockModel");
    }

    public final String e() {
        return this.j.get(this.k) + "X";
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0110 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(boolean r18, P9.c r19) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3444J.f(boolean, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(long r7, P9.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof f4.C3443I
            if (r0 == 0) goto L13
            r0 = r9
            f4.I r0 = (f4.C3443I) r0
            int r1 = r0.f31827d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31827d = r1
            goto L18
        L13:
            f4.I r0 = new f4.I
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f31825b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f31827d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            f4.J r7 = r0.f31824a
            I4.d.u(r9)
            goto L57
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            I4.d.u(r9)
            ob.A r9 = androidx.view.ViewModelKt.getViewModelScope(r6)
            f4.G r2 = new f4.G
            r2.<init>(r7, r6, r3)
            r5 = 3
            ob.AbstractC4133C.w(r9, r3, r3, r2, r5)
            E4.l0 r9 = E4.l0.f2293a
            A4.a r2 = new A4.a
            r5 = 13
            r2.<init>(r6, r5)
            r0.f31824a = r6
            r0.f31827d = r4
            java.lang.Object r9 = r9.e(r7, r2, r0)
            if (r9 != r1) goto L56
            return r1
        L56:
            r7 = r6
        L57:
            com.example.shortsky.model.VideoModel r9 = (com.example.shortsky.model.VideoModel) r9
            if (r9 == 0) goto L5e
            r7.f31829d = r9
            r3 = r9
        L5e:
            if (r3 == 0) goto L61
            goto L62
        L61:
            r4 = 0
        L62:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3444J.g(long, P9.c):java.lang.Object");
    }
}
