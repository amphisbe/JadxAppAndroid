package com.facebook;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends p {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f19969a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(t requestError, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(requestError, "requestError");
        this.f19969a = requestError;
    }

    @Override // com.facebook.p, java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{FacebookServiceException: httpResponseCode: ");
        t tVar = this.f19969a;
        sb2.append(tVar.f19942a);
        sb2.append(", facebookErrorCode: ");
        sb2.append(tVar.f19943b);
        sb2.append(", facebookErrorType: ");
        sb2.append(tVar.f19945d);
        sb2.append(", message: ");
        sb2.append(tVar.a());
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder()\n        .append(\"{FacebookServiceException: \")\n        .append(\"httpResponseCode: \")\n        .append(requestError.requestStatusCode)\n        .append(\", facebookErrorCode: \")\n        .append(requestError.errorCode)\n        .append(\", facebookErrorType: \")\n        .append(requestError.errorType)\n        .append(\", message: \")\n        .append(requestError.errorMessage)\n        .append(\"}\")\n        .toString()");
        return string;
    }
}
