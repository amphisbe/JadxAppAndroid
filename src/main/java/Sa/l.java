package Sa;

import ka.InterfaceC3800O;
import ka.InterfaceC3807b;
import kotlin.jvm.internal.Intrinsics;
import na.C4054J;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f7364b = new l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f7365c = new l(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f7366d = new l(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f7367e = new l(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7368a;

    public /* synthetic */ l(int i7) {
        this.f7368a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f7368a) {
            case 0:
                Ia.f it = (Ia.f) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.TRUE;
            case 1:
                C4054J selectMostSpecificInEachOverridableGroup = (C4054J) obj;
                Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            case 2:
                InterfaceC3800O selectMostSpecificInEachOverridableGroup2 = (InterfaceC3800O) obj;
                Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup2, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup2;
            default:
                InterfaceC3807b selectMostSpecificInEachOverridableGroup3 = (InterfaceC3807b) obj;
                Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup3, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup3;
        }
    }
}
