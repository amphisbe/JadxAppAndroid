package fa;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fa.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3478B implements InterfaceC3487g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3478B f31936a = new C3478B();

    @Override // fa.InterfaceC3487g
    public final List a() {
        return K9.w.f4882a;
    }

    @Override // fa.InterfaceC3487g
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // fa.InterfaceC3487g
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
        return TYPE;
    }
}
