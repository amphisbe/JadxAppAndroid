package N9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i[] f5967a;

    public b(i[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f5967a = elements;
    }

    private final Object readResolve() {
        i iVarPlus = j.f5971a;
        for (i iVar : this.f5967a) {
            iVarPlus = iVarPlus.plus(iVar);
        }
        return iVarPlus;
    }
}
