package J0;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4312b;

    public /* synthetic */ r(Object obj, int i7) {
        this.f4311a = i7;
        this.f4312b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4311a) {
            case 0:
                v vVar = (v) this.f4312b;
                return vVar.e(obj2) - vVar.e(obj);
            case 1:
                B4.d tmp0 = (B4.d) this.f4312b;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Number) tmp0.invoke(obj, obj2)).intValue();
            default:
                B4.d tmp02 = (B4.d) this.f4312b;
                Intrinsics.checkNotNullParameter(tmp02, "$tmp0");
                return ((Number) tmp02.invoke(obj, obj2)).intValue();
        }
    }
}
