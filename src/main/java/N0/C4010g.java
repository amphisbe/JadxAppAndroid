package n0;

import J9.A;
import K9.F;
import P9.j;
import W9.p;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4010g extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f34866c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4010g(p pVar, N9.d dVar) {
        super(2, dVar);
        this.f34866c = (j) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4010g c4010g = new C4010g(this.f34866c, dVar);
        c4010g.f34865b = obj;
        return c4010g;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4010g) create((C4005b) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [P9.j, W9.p] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f34864a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4005b c4005b = (C4005b) this.f34865b;
            I4.d.u(obj);
            return c4005b;
        }
        I4.d.u(obj);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(((C4005b) this.f34865b).f34857a);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(preferencesMap)");
        C4005b c4005b2 = new C4005b(F.K(mapUnmodifiableMap), false);
        this.f34865b = c4005b2;
        this.f34864a = 1;
        return this.f34866c.invoke(c4005b2, this) == aVar ? aVar : c4005b2;
    }
}
