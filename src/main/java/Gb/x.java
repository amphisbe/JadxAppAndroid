package Gb;

import Eb.q0;
import Eb.t0;
import Eb.w0;
import Eb.z0;
import K9.AbstractC0528l;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3476a;

    static {
        Intrinsics.checkNotNullParameter(J9.s.f4487b, "<this>");
        Intrinsics.checkNotNullParameter(J9.u.f4490b, "<this>");
        Intrinsics.checkNotNullParameter(J9.q.f4484b, "<this>");
        Intrinsics.checkNotNullParameter(J9.x.f4494b, "<this>");
        Cb.g[] elements = {t0.f2543b, w0.f2557b, q0.f2534b, z0.f2570b};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f3476a = AbstractC0528l.H0(elements);
    }

    public static final boolean a(Cb.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return gVar.isInline() && f3476a.contains(gVar);
    }
}
