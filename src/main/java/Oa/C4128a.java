package oa;

import L9.g;
import ka.e0;
import ka.f0;
import ka.g0;
import ka.j0;
import ka.k0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: oa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4128a extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4128a f35547c = new C4128a("package", false);

    @Override // ka.k0
    public final Integer a(k0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        g gVar = j0.f34012a;
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == e0.f34000c || visibility == f0.f34001c ? 1 : -1;
    }

    @Override // ka.k0
    public final String b() {
        return "public/*package*/";
    }

    @Override // ka.k0
    public final k0 c() {
        return g0.f34009c;
    }
}
