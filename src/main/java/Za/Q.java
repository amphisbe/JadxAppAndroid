package Za;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Q extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f8954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f8955d;

    public Q(Map map, boolean z3) {
        this.f8954c = map;
        this.f8955d = z3;
    }

    @Override // Za.X
    public final boolean a() {
        return this.f8955d;
    }

    @Override // Za.X
    public final boolean f() {
        return this.f8954c.isEmpty();
    }

    @Override // Za.S
    public final U h(P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (U) this.f8954c.get(key);
    }
}
