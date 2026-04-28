package Gb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Ab.m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String message, int i7) {
        super(message);
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(message, "message");
                super(message);
                break;
            default:
                Intrinsics.checkNotNullParameter(message, "message");
                break;
        }
    }
}
