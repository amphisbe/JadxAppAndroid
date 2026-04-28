package com.facebook;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends p {
    public static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19936b;

    public o(String str, int i7, String str2) {
        super(str);
        this.f19935a = i7;
        this.f19936b = str2;
    }

    @Override // com.facebook.p, java.lang.Throwable
    public final String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f19935a + ", message: " + getMessage() + ", url: " + this.f19936b + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        .append(\"{FacebookDialogException: \")\n        .append(\"errorCode: \")\n        .append(errorCode)\n        .append(\", message: \")\n        .append(message)\n        .append(\", url: \")\n        .append(failingUrl)\n        .append(\"}\")\n        .toString()");
        return str;
    }
}
