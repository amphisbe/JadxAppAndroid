package oa;

import L9.g;
import ka.b0;
import ka.e0;
import ka.f0;
import ka.g0;
import ka.j0;
import ka.k0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: oa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4129b extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4129b f35548c = new C4129b("protected_and_package", true);

    @Override // ka.k0
    public final Integer a(k0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        if (Intrinsics.areEqual(this, visibility)) {
            return 0;
        }
        if (visibility == b0.f33989c) {
            return null;
        }
        g gVar = j0.f34012a;
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == e0.f34000c || visibility == f0.f34001c ? 1 : -1;
    }

    @Override // ka.k0
    public final String b() {
        return "protected/*protected and package*/";
    }

    @Override // ka.k0
    public final k0 c() {
        return g0.f34009c;
    }
}
