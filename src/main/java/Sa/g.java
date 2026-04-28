package Sa;

import java.util.ArrayList;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends C8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f7355c;

    public g(ArrayList arrayList, h hVar) {
        this.f7354b = arrayList;
        this.f7355c = hVar;
    }

    @Override // C8.a
    public final void a(InterfaceC3809d fakeOverride) {
        Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
        La.n.r(fakeOverride, null);
        this.f7354b.add(fakeOverride);
    }

    @Override // C8.a
    public final void f(InterfaceC3809d fromSuper, InterfaceC3809d fromCurrent) {
        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f7355c.f7357b + ": " + fromSuper + " vs " + fromCurrent).toString());
    }
}
