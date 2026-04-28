package k0;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3735a extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3735a(String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
