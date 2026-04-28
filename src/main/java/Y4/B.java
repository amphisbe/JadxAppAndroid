package y4;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.N;
import androidx.view.MutableLiveData;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.SignModel;
import com.example.shortsky.model.WDReward;
import f4.S;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends P3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f39325c = new MutableLiveData();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f39326d = new MutableLiveData();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f39327e = new MutableLiveData();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f39328f = new MutableLiveData();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f39329g = new MutableLiveData();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f39330h = new MutableLiveData();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f39331i = new MutableLiveData();
    public final MutableLiveData j = new MutableLiveData();
    public final MutableLiveData k = new MutableLiveData();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f39332l = new MutableLiveData();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f39333m = new MutableLiveData();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MutableLiveData f39334n = new MutableLiveData();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SignModel f39335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WDReward f39336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WDReward f39337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f39338r;

    public static Object i(B b8, P9.c cVar) {
        b8.getClass();
        int i7 = S.f31842b;
        return b8.h(S.f(), cVar);
    }

    public final void d(N context, RewardTaskModel model) {
        String url;
        String str;
        Intrinsics.checkNotNullParameter(context, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Map<String, String> peiZhi = model.getPeiZhi();
        if (peiZhi == null || (url = peiZhi.get("url")) == null) {
            url = "";
        }
        Map<String, String> peiZhi2 = model.getPeiZhi();
        this.f39338r = (((long) ((peiZhi2 == null || (str = peiZhi2.get("seconds")) == null) ? 30 : Integer.parseInt(str))) * 1000) + System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        y2.t.f39290g.f39293b.add(new v(this, context, model));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r11, W9.a r12, P9.c r13) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r13 instanceof y4.w
            if (r2 == 0) goto L15
            r2 = r13
            y4.w r2 = (y4.w) r2
            int r3 = r2.f39399e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f39399e = r3
            goto L1a
        L15:
            y4.w r2 = new y4.w
            r2.<init>(r10, r13)
        L1a:
            java.lang.Object r13 = r2.f39397c
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f39399e
            J9.A r5 = J9.A.f4453a
            r6 = 2
            if (r4 == 0) goto L3e
            if (r4 == r1) goto L36
            if (r4 != r6) goto L2e
            I4.d.u(r13)
            goto Lb9
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            W9.a r12 = r2.f39396b
            y4.B r11 = r2.f39395a
            I4.d.u(r13)
            goto La4
        L3e:
            I4.d.u(r13)
            J9.j r13 = new J9.j
            java.lang.String r4 = "renwu_id"
            r13.<init>(r4, r11)
            java.util.Map r11 = K9.F.B(r13)
            K9.w r13 = K9.w.f4882a
            nc.a r4 = V3.b.b()
            W3.c r7 = W3.c.f8090a
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r9 = "/mobile.renwu/wancheng"
            tc.f r11 = w1.AbstractC4549a.l(r9, r8, r1, r4, r11)
            java.lang.String r4 = ""
            java.lang.Class<com.example.shortsky.data.TaskCompleteData> r8 = com.example.shortsky.data.TaskCompleteData.class
            java.lang.String r9 = "type"
            java.lang.reflect.Type r13 = com.applovin.impl.N.p(r11, r4, r13, r8, r9)
            java.lang.reflect.Type r4 = wc.d.c(r13)
            if (r4 != 0) goto L6d
            r4 = r13
        L6d:
            V3.a r8 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r9)
            java.lang.reflect.Type[] r9 = new java.lang.reflect.Type[r1]
            r9[r0] = r4
            r8.<init>(r9)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r13)
            if (r13 == 0) goto L80
            goto L87
        L80:
            pa.c r13 = new pa.c
            r0 = 6
            r13.<init>(r8, r0)
            r8 = r13
        L87:
            Za.J r11 = P4.f.J(r11, r8)
            r8 = 2
            h1.c r11 = M4.l.z(r11, r8)
            W3.b r13 = new W3.b
            r13.<init>(r1, r7)
            r2.f39395a = r10
            r2.f39396b = r12
            r2.f39399e = r1
            java.lang.Object r13 = M4.l.J(r11, r13, r2)
            if (r13 != r3) goto La3
            return r3
        La3:
            r11 = r10
        La4:
            com.example.shortsky.data.TaskCompleteData r13 = (com.example.shortsky.data.TaskCompleteData) r13
            if (r13 == 0) goto Lb9
            r12.invoke()
            r12 = 0
            r2.f39395a = r12
            r2.f39396b = r12
            r2.f39399e = r6
            java.lang.Object r11 = i(r11, r2)
            if (r11 != r3) goto Lb9
            return r3
        Lb9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.B.e(java.lang.String, W9.a, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r17, P9.c r18) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.B.f(java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.lang.String r10, W9.a r11, P9.c r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.B.g(java.lang.String, W9.a, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(int r33, N9.d r34) {
        /*
            Method dump skipped, instruction units count: 1063
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.B.h(int, N9.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(P9.c r13) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.B.j(P9.c):java.lang.Object");
    }
}
