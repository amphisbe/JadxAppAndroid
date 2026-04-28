package n2;

import Za.J;
import r.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f34886a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i7, J j) {
        super(i7);
        this.f34886a = j;
    }

    @Override // r.j
    public final void entryRemoved(boolean z3, Object obj, Object obj2, Object obj3) {
        e eVar = (e) obj2;
        ((i) this.f34886a.f8936b).c((b) obj, eVar.f34883a, eVar.f34884b, eVar.f34885c);
    }

    @Override // r.j
    public final int sizeOf(Object obj, Object obj2) {
        return ((e) obj2).f34885c;
    }
}
