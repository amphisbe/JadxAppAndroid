package ia;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.c f33254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33255b;

    public k(Ia.c packageFqName, String classNamePrefix) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(classNamePrefix, "classNamePrefix");
        this.f33254a = packageFqName;
        this.f33255b = classNamePrefix;
    }

    public final Ia.f a(int i7) {
        Ia.f fVarE = Ia.f.e(this.f33255b + i7);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return fVarE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33254a);
        sb2.append('.');
        return N.n(sb2, this.f33255b, 'N');
    }
}
