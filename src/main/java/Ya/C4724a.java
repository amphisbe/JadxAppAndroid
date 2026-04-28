package ya;

import Za.B;
import Za.a0;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ya.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4724a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f39807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC4725b f39808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f39811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f39812f;

    public /* synthetic */ C4724a(a0 a0Var, boolean z3, boolean z7, Set set, int i7) {
        this(a0Var, EnumC4725b.f39813a, (i7 & 4) != 0 ? false : z3, (i7 & 8) != 0 ? false : z7, (i7 & 16) != 0 ? null : set, null);
    }

    public static C4724a a(C4724a c4724a, EnumC4725b enumC4725b, boolean z3, Set set, B b8, int i7) {
        a0 howThisTypeIsUsed = c4724a.f39807a;
        if ((i7 & 2) != 0) {
            enumC4725b = c4724a.f39808b;
        }
        EnumC4725b flexibility = enumC4725b;
        if ((i7 & 4) != 0) {
            z3 = c4724a.f39809c;
        }
        boolean z7 = z3;
        boolean z10 = c4724a.f39810d;
        if ((i7 & 16) != 0) {
            set = c4724a.f39811e;
        }
        Set set2 = set;
        if ((i7 & 32) != 0) {
            b8 = c4724a.f39812f;
        }
        c4724a.getClass();
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return new C4724a(howThisTypeIsUsed, flexibility, z7, z10, set2, b8);
    }

    public final C4724a b(EnumC4725b flexibility) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return a(this, flexibility, false, null, null, 61);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4724a)) {
            return false;
        }
        C4724a c4724a = (C4724a) obj;
        return Intrinsics.areEqual(c4724a.f39812f, this.f39812f) && c4724a.f39807a == this.f39807a && c4724a.f39808b == this.f39808b && c4724a.f39809c == this.f39809c && c4724a.f39810d == this.f39810d;
    }

    public final int hashCode() {
        B b8 = this.f39812f;
        int iHashCode = b8 != null ? b8.hashCode() : 0;
        int iHashCode2 = this.f39807a.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.f39808b.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i7 = (iHashCode3 * 31) + (this.f39809c ? 1 : 0) + iHashCode3;
        return (i7 * 31) + (this.f39810d ? 1 : 0) + i7;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f39807a + ", flexibility=" + this.f39808b + ", isRaw=" + this.f39809c + ", isForAnnotationParameter=" + this.f39810d + ", visitedTypeParameters=" + this.f39811e + ", defaultType=" + this.f39812f + ')';
    }

    public C4724a(a0 howThisTypeIsUsed, EnumC4725b flexibility, boolean z3, boolean z7, Set set, B b8) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f39807a = howThisTypeIsUsed;
        this.f39808b = flexibility;
        this.f39809c = z3;
        this.f39810d = z7;
        this.f39811e = set;
        this.f39812f = b8;
    }
}
