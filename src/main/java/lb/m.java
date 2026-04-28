package lb;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m extends FunctionReferenceImpl implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f34251a = new m(1, i.class, "iterator", "iterator()Ljava/util/Iterator;", 0);

    @Override // W9.l
    public final Object invoke(Object obj) {
        i p02 = (i) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return p02.iterator();
    }
}
