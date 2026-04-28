package ta;

import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4074l;

/* JADX INFO: renamed from: ta.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4457f extends H {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f37572l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC3827v a(InterfaceC3827v functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        Ia.f name = ((AbstractC4074l) functionDescriptor).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (b(name)) {
            return (InterfaceC3827v) Pa.e.b(functionDescriptor, C4452a.f37545c);
        }
        return null;
    }

    public static boolean b(Ia.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return H.f37539e.contains(fVar);
    }
}
