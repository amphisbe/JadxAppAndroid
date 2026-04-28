package ka;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ka.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3828w extends X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.f f34038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final db.e f34039b;

    public C3828w(Ia.f underlyingPropertyName, db.e underlyingType) {
        Intrinsics.checkNotNullParameter(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        this.f34038a = underlyingPropertyName;
        this.f34039b = underlyingType;
    }

    @Override // ka.X
    public final boolean a(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(this.f34038a, name);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f34038a + ", underlyingType=" + this.f34039b + ')';
    }
}
