package ea;

import a5.AbstractC0702b;
import ba.InterfaceC1012q;
import java.lang.reflect.Method;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3388e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31544a;

    public /* synthetic */ C3388e(int i7) {
        this.f31544a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f31544a) {
            case 0:
                return AbstractC0702b.i(((Method) obj).getName(), ((Method) obj2).getName());
            case 1:
                return AbstractC0702b.i(((Y) ((InterfaceC1012q) obj)).getName(), ((Y) ((InterfaceC1012q) obj2)).getName());
            default:
                C tmp0 = C.f31477a;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Number) tmp0.invoke(obj, obj2)).intValue();
        }
    }
}
