package Za;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0684x implements P, db.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0685y f9018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f9019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9020c;

    public C0684x(AbstractCollection typesToIntersect) {
        Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f9019b = linkedHashSet;
        this.f9020c = linkedHashSet.hashCode();
    }

    public final B b() {
        K.f8938b.getClass();
        return AbstractC0664c.x(K.f8939c, this, K9.w.f4882a, false, android.support.v4.media.session.a.l("member scope for intersection type", this.f9019b), new Aa.b(this, 12));
    }

    @Override // Za.P
    public final ha.i c() {
        ha.i iVarC = ((AbstractC0685y) this.f9019b.iterator().next()).h0().c();
        Intrinsics.checkNotNullExpressionValue(iVarC, "getBuiltIns(...)");
        return iVarC;
    }

    @Override // Za.P
    public final InterfaceC3814i d() {
        return null;
    }

    @Override // Za.P
    public final Collection e() {
        return this.f9019b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0684x) {
            return Intrinsics.areEqual(this.f9019b, ((C0684x) obj).f9019b);
        }
        return false;
    }

    @Override // Za.P
    public final boolean f() {
        return false;
    }

    public final String g(W9.l getProperTypeRelatedToStringify) {
        Intrinsics.checkNotNullParameter(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return K9.t.J0(K9.t.Y0(new E9.l(getProperTypeRelatedToStringify, 2), this.f9019b), " & ", "{", "}", new W3.b(2, getProperTypeRelatedToStringify), 24);
    }

    @Override // Za.P
    public final List getParameters() {
        return K9.w.f4882a;
    }

    public final int hashCode() {
        return this.f9020c;
    }

    public final String toString() {
        return g(C0668g.f8991c);
    }
}
