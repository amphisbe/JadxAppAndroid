package ka;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ka.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3788C extends X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f33968b;

    public C3788C(ArrayList underlyingPropertyNamesToTypes) {
        Intrinsics.checkNotNullParameter(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f33967a = underlyingPropertyNamesToTypes;
        Map mapH = K9.F.H(underlyingPropertyNamesToTypes);
        if (mapH.size() != underlyingPropertyNamesToTypes.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f33968b = mapH;
    }

    @Override // ka.X
    public final boolean a(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f33968b.containsKey(name);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f33967a + ')';
    }
}
