package A1;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;
import com.google.android.gms.ads.MobileAds;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TopicsManager f94a;

    public g(TopicsManager mTopicsManager) {
        Intrinsics.checkNotNullParameter(mTopicsManager, "mTopicsManager");
        this.f94a = mTopicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object c(A1.g r7, A1.a r8, N9.d r9) {
        /*
            boolean r0 = r9 instanceof A1.f
            if (r0 == 0) goto L13
            r0 = r9
            A1.f r0 = (A1.f) r0
            int r1 = r0.f93d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f93d = r1
            goto L18
        L13:
            A1.f r0 = new A1.f
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f91b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f93d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            A1.g r7 = r0.f90a
            I4.d.u(r9)
            goto L66
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            I4.d.u(r9)
            android.adservices.topics.GetTopicsRequest r8 = r7.a(r8)
            r0.f90a = r7
            r0.f93d = r3
            ob.k r9 = new ob.k
            N9.d r2 = fc.a.t(r0)
            r9.<init>(r3, r2)
            r9.s()
            android.adservices.topics.TopicsManager r2 = r7.f94a
            T.c r3 = new T.c
            r4 = 0
            r3.<init>(r4)
            I.g r4 = new I.g
            r4.<init>(r9)
            A1.d.z(r2, r8, r3, r4)
            java.lang.Object r9 = r9.r()
            if (r9 != r1) goto L63
            java.lang.String r8 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r8)
        L63:
            if (r9 != r1) goto L66
            return r1
        L66:
            android.adservices.topics.GetTopicsResponse r8 = A1.d.g(r9)
            r7.getClass()
            java.lang.String r7 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r8 = A1.d.x(r8)
            java.util.Iterator r8 = r8.iterator()
        L7f:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto La3
            java.lang.Object r9 = r8.next()
            android.adservices.topics.Topic r9 = A1.d.h(r9)
            A1.c r6 = new A1.c
            long r1 = A1.d.b(r9)
            long r3 = A1.d.B(r9)
            int r5 = A1.d.a(r9)
            r0 = r6
            r0.<init>(r1, r3, r5)
            r7.add(r6)
            goto L7f
        La3:
            A1.b r8 = new A1.b
            r8.<init>(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.g.c(A1.g, A1.a, N9.d):java.lang.Object");
    }

    public GetTopicsRequest a(a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        GetTopicsRequest.Builder builderC = d.c();
        request.getClass();
        GetTopicsRequest getTopicsRequestBuild = builderC.setAdsSdkName(MobileAds.ERROR_DOMAIN).build();
        Intrinsics.checkNotNullExpressionValue(getTopicsRequestBuild, "Builder()\n            .s…ame)\n            .build()");
        return getTopicsRequestBuild;
    }

    public Object b(a aVar, N9.d dVar) {
        return c(this, aVar, dVar);
    }
}
