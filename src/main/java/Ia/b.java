package Ia;

import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4104c;

    public b(c packageFqName, c relativeClassName, boolean z3) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        this.f4102a = packageFqName;
        this.f4103b = relativeClassName;
        this.f4104c = z3;
        relativeClassName.d();
    }

    public static final String c(c cVar) {
        String strB = cVar.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        return u.G(strB, '/') ? com.mbridge.msdk.video.bt.component.e.f('`', "`", strB) : strB;
    }

    public final c a() {
        c cVar = this.f4102a;
        boolean zD = cVar.d();
        c cVar2 = this.f4103b;
        if (zD) {
            return cVar2;
        }
        return new c(cVar.b() + '.' + cVar2.b());
    }

    public final String b() {
        c cVar = this.f4102a;
        boolean zD = cVar.d();
        c cVar2 = this.f4103b;
        if (zD) {
            return c(cVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        String strB = cVar.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        sb2.append(u.Z(strB, '.', '/'));
        sb2.append("/");
        sb2.append(c(cVar2));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final b d(f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        c cVarC = this.f4103b.c(name);
        Intrinsics.checkNotNullExpressionValue(cVarC, "child(...)");
        return new b(this.f4102a, cVarC, this.f4104c);
    }

    public final b e() {
        c cVarE = this.f4103b.e();
        Intrinsics.checkNotNullExpressionValue(cVarE, "parent(...)");
        if (cVarE.d()) {
            return null;
        }
        return new b(this.f4102a, cVarE, this.f4104c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f4102a, bVar.f4102a) && Intrinsics.areEqual(this.f4103b, bVar.f4103b) && this.f4104c == bVar.f4104c;
    }

    public final f f() {
        f fVarF = this.f4103b.f();
        Intrinsics.checkNotNullExpressionValue(fVarF, "shortName(...)");
        return fVarF;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4104c) + ((this.f4103b.hashCode() + (this.f4102a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        if (!this.f4102a.d()) {
            return b();
        }
        return "/" + b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(c packageFqName, f topLevelName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        c cVarJ = c.j(topLevelName);
        Intrinsics.checkNotNullExpressionValue(cVarJ, "topLevel(...)");
        this(packageFqName, cVarJ, false);
    }
}
