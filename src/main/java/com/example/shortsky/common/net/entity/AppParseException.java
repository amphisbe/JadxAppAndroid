package com.example.shortsky.common.net.entity;

import Pb.X;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rc.b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/example/shortsky/common/net/entity/AppParseException;", "Lrc/b;", "", "errCode", "info", "LPb/X;", "response", "", "data", "<init>", "(Ljava/lang/String;Ljava/lang/String;LPb/X;Ljava/lang/Object;)V", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppParseException extends b {
    private final Object data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppParseException(String errCode, String str, X x3, Object data) {
        super(errCode, str, x3);
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public final Object getData() {
        return this.data;
    }
}
