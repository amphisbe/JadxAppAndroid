package gb;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3545i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.f f32427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mb.j f32428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Collection f32429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W9.l f32430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC3541e[] f32431e;

    public C3545i(Ia.f fVar, mb.j jVar, Collection collection, W9.l lVar, InterfaceC3541e... interfaceC3541eArr) {
        this.f32427a = fVar;
        this.f32428b = jVar;
        this.f32429c = collection;
        this.f32430d = lVar;
        this.f32431e = interfaceC3541eArr;
    }

    public /* synthetic */ C3545i(Ia.f fVar, InterfaceC3541e[] interfaceC3541eArr) {
        this(fVar, interfaceC3541eArr, C3544h.f32418b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3545i(Ia.f name, InterfaceC3541e[] checks, W9.l additionalChecks) {
        this(name, null, null, additionalChecks, (InterfaceC3541e[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C3545i(Set set, InterfaceC3541e[] interfaceC3541eArr) {
        this(set, interfaceC3541eArr, C3544h.f32420d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3545i(Collection nameList, InterfaceC3541e[] checks, W9.l additionalChecks) {
        this(null, null, nameList, additionalChecks, (InterfaceC3541e[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }
}
