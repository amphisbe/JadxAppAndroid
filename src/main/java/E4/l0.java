package E4;

import androidx.view.MutableLiveData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.example.shortsky.Config;
import com.example.shortsky.data.VideoIndexData;
import com.example.shortsky.model.VideoType;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.C4155k;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f2293a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J9.n f2294b = C8.a.l(new C0405c(3));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f2295c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MutableLiveData f2296d = new MutableLiveData();

    static {
        Config.INSTANCE.setSupportState(false);
    }

    public static Object c(l0 l0Var, VideoType videoType, int i7, int i9, ArrayList arrayList, List list, P9.c frame, int i10) {
        if ((i10 & 4) != 0) {
            i9 = 20;
        }
        if ((i10 & 32) != 0) {
            arrayList = null;
        }
        if ((i10 & 64) != 0) {
            list = null;
        }
        l0Var.getClass();
        y2.g.a("getData: videoType=" + videoType + " index=" + i7 + " count=" + i9 + " categoryIds=" + arrayList + " shortPlayIds=" + list);
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        g0 g0Var = new g0(videoType, c4155k);
        int i11 = c0.f2237a[videoType.ordinal()];
        if (i11 == 1) {
            PSSDK.requestFeedList(i7, i9, g0Var);
        } else if (i11 == 2) {
            PSSDK.requestPopularDrama(i7, i9, g0Var);
        } else if (i11 == 3) {
            PSSDK.requestNewDrama(i7, i9, g0Var);
        } else if (i11 == 4) {
            PSSDK.requestFeedListByCategoryIds(arrayList, list, i7, i9, g0Var);
        } else {
            if (i11 != 5) {
                throw new A0.f();
            }
            PSSDK.searchDrama("", true, i7, i9, g0Var);
        }
        Object objR = c4155k.r();
        if (objR == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public static VideoIndexData d(long j) {
        MMKV mmkv = AbstractC0416n.f2299a;
        String key = "video_save_inde_prefix" + j;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(VideoIndexData.class, "tClass");
        VideoIndexData videoIndexData = (VideoIndexData) AbstractC0416n.f2299a.d(VideoIndexData.class, key);
        return videoIndexData == null ? new VideoIndexData(0, null, 3, null) : videoIndexData;
    }

    public static void f(long j, String dramaName, int i7, String factory, String errorCode, String errorMsg, String position, int i9) {
        Intrinsics.checkNotNullParameter(dramaName, "dramaName");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(position, "position");
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new k0(j, dramaName, i7, factory, errorCode, errorMsg, position, i9, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.util.ArrayList r11, P9.c r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r12 instanceof E4.d0
            if (r2 == 0) goto L15
            r2 = r12
            E4.d0 r2 = (E4.d0) r2
            int r3 = r2.f2244c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f2244c = r3
            goto L1a
        L15:
            E4.d0 r2 = new E4.d0
            r2.<init>(r10, r12)
        L1a:
            java.lang.Object r12 = r2.f2242a
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f2244c
            if (r4 == 0) goto L31
            if (r4 != r1) goto L29
            I4.d.u(r12)
            goto L9f
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            I4.d.u(r12)
            A4.e r8 = new A4.e
            r12 = 16
            r8.<init>(r12)
            r6 = 0
            r7 = 0
            java.lang.String r5 = ","
            r9 = 30
            r4 = r11
            java.lang.String r11 = K9.t.J0(r4, r5, r6, r7, r8, r9)
            java.lang.String r12 = "dramaIds"
            java.util.Map r11 = Z1.a.t(r12, r11)
            K9.w r12 = K9.w.f4882a
            nc.a r4 = V3.b.b()
            W3.c r5 = W3.c.f8090a
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.String r7 = "/v1.drama/collectDel"
            tc.f r11 = w1.AbstractC4549a.l(r7, r6, r1, r4, r11)
            java.lang.String r4 = ""
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            java.lang.String r7 = "type"
            java.lang.reflect.Type r12 = com.applovin.impl.N.p(r11, r4, r12, r6, r7)
            java.lang.reflect.Type r4 = wc.d.c(r12)
            if (r4 != 0) goto L6d
            r4 = r12
        L6d:
            V3.a r6 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            java.lang.reflect.Type[] r7 = new java.lang.reflect.Type[r1]
            r7[r0] = r4
            r6.<init>(r7)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r12)
            if (r12 == 0) goto L80
            goto L87
        L80:
            pa.c r12 = new pa.c
            r4 = 6
            r12.<init>(r6, r4)
            r6 = r12
        L87:
            Za.J r11 = P4.f.J(r11, r6)
            r6 = 2
            h1.c r11 = M4.l.z(r11, r6)
            W3.b r12 = new W3.b
            r12.<init>(r1, r5)
            r2.f2244c = r1
            java.lang.Object r12 = M4.l.J(r11, r12, r2)
            if (r12 != r3) goto L9f
            return r3
        L9f:
            if (r12 == 0) goto La2
            r0 = r1
        La2:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.l0.a(java.util.ArrayList, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.util.ArrayList r11, P9.c r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r12 instanceof E4.e0
            if (r2 == 0) goto L15
            r2 = r12
            E4.e0 r2 = (E4.e0) r2
            int r3 = r2.f2249c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f2249c = r3
            goto L1a
        L15:
            E4.e0 r2 = new E4.e0
            r2.<init>(r10, r12)
        L1a:
            java.lang.Object r12 = r2.f2247a
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f2249c
            if (r4 == 0) goto L31
            if (r4 != r1) goto L29
            I4.d.u(r12)
            goto L9f
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            I4.d.u(r12)
            A4.e r8 = new A4.e
            r12 = 15
            r8.<init>(r12)
            r6 = 0
            r7 = 0
            java.lang.String r5 = ","
            r9 = 30
            r4 = r11
            java.lang.String r11 = K9.t.J0(r4, r5, r6, r7, r8, r9)
            java.lang.String r12 = "dramaIds"
            java.util.Map r11 = Z1.a.t(r12, r11)
            K9.w r12 = K9.w.f4882a
            nc.a r4 = V3.b.b()
            W3.c r5 = W3.c.f8090a
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.String r7 = "/v1.drama/playDel"
            tc.f r11 = w1.AbstractC4549a.l(r7, r6, r1, r4, r11)
            java.lang.String r4 = ""
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            java.lang.String r7 = "type"
            java.lang.reflect.Type r12 = com.applovin.impl.N.p(r11, r4, r12, r6, r7)
            java.lang.reflect.Type r4 = wc.d.c(r12)
            if (r4 != 0) goto L6d
            r4 = r12
        L6d:
            V3.a r6 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            java.lang.reflect.Type[] r7 = new java.lang.reflect.Type[r1]
            r7[r0] = r4
            r6.<init>(r7)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r12)
            if (r12 == 0) goto L80
            goto L87
        L80:
            pa.c r12 = new pa.c
            r4 = 6
            r12.<init>(r6, r4)
            r6 = r12
        L87:
            Za.J r11 = P4.f.J(r11, r6)
            r6 = 2
            h1.c r11 = M4.l.z(r11, r6)
            W3.b r12 = new W3.b
            r12.<init>(r1, r5)
            r2.f2249c = r1
            java.lang.Object r12 = M4.l.J(r11, r12, r2)
            if (r12 != r3) goto L9f
            return r3
        L9f:
            if (r12 == 0) goto La2
            r0 = r1
        La2:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.l0.b(java.util.ArrayList, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(long r12, W9.l r14, P9.c r15) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.l0.e(long, W9.l, P9.c):java.lang.Object");
    }
}
