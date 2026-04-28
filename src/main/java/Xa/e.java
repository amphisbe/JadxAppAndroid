package Xa;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8502b;

    public /* synthetic */ e(int i7, ArrayList arrayList) {
        this.f8501a = i7;
        this.f8502b = arrayList;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f8501a) {
            case 0:
                ArrayList it = this.f8502b;
                Intrinsics.checkNotNullParameter(it, "$it");
                return it;
            case 1:
                ArrayList supertypes = this.f8502b;
                Intrinsics.checkNotNullParameter(supertypes, "$supertypes");
                return supertypes;
            default:
                ArrayList supertypes2 = this.f8502b;
                Intrinsics.checkNotNullParameter(supertypes2, "$supertypes");
                return supertypes2;
        }
    }
}
