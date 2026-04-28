package com.facebook;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f19937a;

    public q(F f5, String str) {
        super(str);
        this.f19937a = f5;
    }

    @Override // com.facebook.p, java.lang.Throwable
    public final String toString() {
        F f5 = this.f19937a;
        t tVar = f5 == null ? null : f5.f19417c;
        StringBuilder sb2 = new StringBuilder("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb2.append(message);
            sb2.append(" ");
        }
        if (tVar != null) {
            sb2.append("httpResponseCode: ");
            sb2.append(tVar.f19942a);
            sb2.append(", facebookErrorCode: ");
            sb2.append(tVar.f19943b);
            sb2.append(", facebookErrorType: ");
            sb2.append(tVar.f19945d);
            sb2.append(", message: ");
            sb2.append(tVar.a());
            sb2.append("}");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "errorStringBuilder.toString()");
        return string;
    }
}
