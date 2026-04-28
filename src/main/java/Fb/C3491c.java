package fb;

import Za.G;
import Za.P;
import Za.S;
import Za.U;
import Za.f0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3491c extends S {
    @Override // Za.S
    public final U h(P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Ma.b bVar = key instanceof Ma.b ? (Ma.b) key : null;
        if (bVar == null) {
            return null;
        }
        if (bVar.a().c()) {
            return new G(bVar.a().b(), f0.f8986e);
        }
        return bVar.a();
    }
}
