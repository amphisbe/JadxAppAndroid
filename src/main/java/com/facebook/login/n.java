package com.facebook.login;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.C1135a;
import com.facebook.C2992h;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends B {
    public static final Parcelable.Creator<n> CREATOR = new C3017b(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f19869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f19870d = "get_token";
    }

    @Override // com.facebook.login.B
    public final void b() {
        m mVar = this.f19869c;
        if (mVar == null) {
            return;
        }
        mVar.f19863d = false;
        mVar.f19862c = null;
        this.f19869c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.B
    public final String e() {
        return this.f19870d;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049 A[Catch: all -> 0x0095, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x001b, B:12:0x0024, B:24:0x0049, B:27:0x0055, B:18:0x0040, B:15:0x0032), top: B:49:0x001b, inners: #1 }] */
    @Override // com.facebook.login.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int r(com.facebook.login.r r7) {
        /*
            r6 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.facebook.login.m r0 = new com.facebook.login.m
            com.facebook.login.u r1 = r6.d()
            androidx.fragment.app.N r1 = r1.e()
            if (r1 != 0) goto L15
            android.content.Context r1 = com.facebook.v.a()
        L15:
            r0.<init>(r1, r7)
            r6.f19869c = r0
            monitor-enter(r0)
            boolean r1 = r0.f19863d     // Catch: java.lang.Throwable -> L95
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L24
            monitor-exit(r0)
        L22:
            r1 = r2
            goto L5e
        L24:
            com.facebook.internal.G r1 = com.facebook.internal.G.f19629a     // Catch: java.lang.Throwable -> L95
            int r1 = r0.f19868i     // Catch: java.lang.Throwable -> L95
            java.lang.Class<com.facebook.internal.G> r4 = com.facebook.internal.G.class
            boolean r5 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L32
        L30:
            r1 = r2
            goto L44
        L32:
            com.facebook.internal.G r5 = com.facebook.internal.G.f19629a     // Catch: java.lang.Throwable -> L3f
            int[] r1 = new int[]{r1}     // Catch: java.lang.Throwable -> L3f
            androidx.work.r r1 = r5.g(r1)     // Catch: java.lang.Throwable -> L3f
            int r1 = r1.f10429a     // Catch: java.lang.Throwable -> L3f
            goto L44
        L3f:
            r1 = move-exception
            Y4.a.a(r4, r1)     // Catch: java.lang.Throwable -> L95
            goto L30
        L44:
            r4 = -1
            if (r1 != r4) goto L49
            monitor-exit(r0)
            goto L22
        L49:
            com.facebook.internal.G r1 = com.facebook.internal.G.f19629a     // Catch: java.lang.Throwable -> L95
            android.content.Context r1 = r0.f19860a     // Catch: java.lang.Throwable -> L95
            android.content.Intent r1 = com.facebook.internal.G.d(r1)     // Catch: java.lang.Throwable -> L95
            if (r1 != 0) goto L55
            r1 = r2
            goto L5d
        L55:
            r0.f19863d = r3     // Catch: java.lang.Throwable -> L95
            android.content.Context r4 = r0.f19860a     // Catch: java.lang.Throwable -> L95
            r4.bindService(r1, r0, r3)     // Catch: java.lang.Throwable -> L95
            r1 = r3
        L5d:
            monitor-exit(r0)
        L5e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6b
            return r2
        L6b:
            com.facebook.login.u r0 = r6.d()
            Z6.a r0 = r0.f19915e
            if (r0 != 0) goto L74
            goto L7f
        L74:
            java.lang.Object r0 = r0.f8862b
            com.facebook.login.v r0 = (com.facebook.login.v) r0
            android.view.View r0 = r0.f19924I
            if (r0 == 0) goto L8e
            r0.setVisibility(r2)
        L7f:
            F0.q r0 = new F0.q
            r1 = 16
            r0.<init>(r1, r6, r7)
            com.facebook.login.m r7 = r6.f19869c
            if (r7 != 0) goto L8b
            goto L8d
        L8b:
            r7.f19862c = r0
        L8d:
            return r3
        L8e:
            java.lang.String r7 = "progressBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r7 = 0
            throw r7
        L95:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.n.r(com.facebook.login.r):int");
    }

    public final void t(r request, Bundle bundle) {
        t tVar;
        C2992h c2992h;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(bundle, "result");
        try {
            C1135a c1135aF = com.facebook.appevents.g.f(bundle, request.f19885d);
            String str = request.f19894o;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                c2992h = null;
            } else {
                try {
                    c2992h = new C2992h(string, str);
                } catch (Exception e2) {
                    throw new com.facebook.p(e2.getMessage());
                }
            }
            tVar = new t(request, s.SUCCESS, c1135aF, c2992h, null, null);
        } catch (com.facebook.p e10) {
            r rVar = d().f19917g;
            String message = e10.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            tVar = new t(rVar, s.ERROR, null, TextUtils.join(": ", arrayList), null);
        }
        d().d(tVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f19870d = "get_token";
    }
}
