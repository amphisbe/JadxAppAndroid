package Ub;

import Pb.O;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f7896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7898c;

    public h(O protocol, int i7, String message) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        this.f7896a = protocol;
        this.f7897b = i7;
        this.f7898c = message;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f7896a == O.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f7897b);
        sb2.append(' ');
        sb2.append(this.f7898c);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
