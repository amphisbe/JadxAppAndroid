package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f19948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f19950i;
    public static final N6.e j = new N6.e(21);
    public static final Parcelable.Creator<t> CREATOR = new C0827b(20);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t(int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Object r8, com.facebook.p r9, boolean r10) {
        /*
            r0 = this;
            r0.<init>()
            r0.f19942a = r1
            r0.f19943b = r2
            r0.f19944c = r3
            r0.f19945d = r4
            r0.f19946e = r6
            r0.f19947f = r7
            r0.f19948g = r8
            r0.f19949h = r5
            N6.e r1 = com.facebook.t.j
            com.facebook.s r4 = com.facebook.s.f19939b
            if (r9 == 0) goto L1d
            r0.f19950i = r9
            goto La4
        L1d:
            com.facebook.x r5 = new com.facebook.x
            java.lang.String r6 = r0.a()
            r5.<init>(r0, r6)
            r0.f19950i = r5
            com.facebook.internal.n r5 = r1.i()
            com.facebook.s r6 = com.facebook.s.f19940c
            if (r10 == 0) goto L33
        L30:
            r4 = r6
            goto La4
        L33:
            java.util.HashMap r7 = r5.f19699a
            if (r7 == 0) goto L58
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            boolean r8 = r7.containsKey(r8)
            if (r8 == 0) goto L58
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r8)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto La4
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L58
            goto La4
        L58:
            java.util.HashMap r7 = r5.f19701c
            if (r7 == 0) goto L7f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            boolean r8 = r7.containsKey(r8)
            if (r8 == 0) goto L7f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r8)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto L7c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L7f
        L7c:
            com.facebook.s r4 = com.facebook.s.f19938a
            goto La4
        L7f:
            java.util.HashMap r5 = r5.f19700b
            if (r5 == 0) goto La4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            boolean r7 = r5.containsKey(r7)
            if (r7 == 0) goto La4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r5.get(r2)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L30
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto La4
            goto L30
        La4:
            r1.i()
            int[] r1 = com.facebook.internal.AbstractC3006m.f19696a
            int r2 = r4.ordinal()
            r1 = r1[r2]
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.t.<init>(int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, com.facebook.p, boolean):void");
    }

    public final String a() {
        String str = this.f19949h;
        if (str != null) {
            return str;
        }
        p pVar = this.f19950i;
        if (pVar == null) {
            return null;
        }
        return pVar.getLocalizedMessage();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = "{HttpStatus: " + this.f19942a + ", errorCode: " + this.f19943b + ", subErrorCode: " + this.f19944c + ", errorType: " + this.f19945d + ", errorMessage: " + a() + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder(\"{HttpStatus: \")\n        .append(requestStatusCode)\n        .append(\", errorCode: \")\n        .append(errorCode)\n        .append(\", subErrorCode: \")\n        .append(subErrorCode)\n        .append(\", errorType: \")\n        .append(errorType)\n        .append(\", errorMessage: \")\n        .append(errorMessage)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i7) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.f19942a);
        out.writeInt(this.f19943b);
        out.writeInt(this.f19944c);
        out.writeString(this.f19945d);
        out.writeString(a());
        out.writeString(this.f19946e);
        out.writeString(this.f19947f);
    }

    public t(Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, exc instanceof p ? (p) exc : new p(exc), false);
    }

    public t(int i7, String str, String str2) {
        this(-1, i7, -1, str, str2, null, null, null, null, false);
    }
}
