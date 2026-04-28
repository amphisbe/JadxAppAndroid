package Ia;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f4105c = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f4107b;

    public c(String str) {
        if (str != null) {
            this.f4106a = new e(this, str);
        } else {
            a(1);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i9 = 2;
                break;
            case 8:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "other";
                break;
            case 14:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i7) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
            case 13:
                objArr[2] = "startsWith";
                break;
            case 14:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static c j(f fVar) {
        if (fVar == null) {
            a(14);
            throw null;
        }
        if (fVar != null) {
            return new c(new e(fVar.b(), f4105c.i(), fVar));
        }
        e.a(17);
        throw null;
    }

    public final String b() {
        String str = this.f4106a.f4111a;
        if (str != null) {
            return str;
        }
        e.a(4);
        throw null;
    }

    public final c c(f fVar) {
        if (fVar != null) {
            return new c(this.f4106a.b(fVar), this);
        }
        a(8);
        throw null;
    }

    public final boolean d() {
        return this.f4106a.f4111a.isEmpty();
    }

    public final c e() {
        c cVar = this.f4107b;
        if (cVar != null) {
            if (cVar != null) {
                return cVar;
            }
            a(6);
            throw null;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        e eVar = this.f4106a;
        e eVar2 = eVar.f4113c;
        if (eVar2 == null) {
            if (eVar.f4111a.isEmpty()) {
                throw new IllegalStateException("root");
            }
            eVar.c();
            eVar2 = eVar.f4113c;
            if (eVar2 == null) {
                e.a(8);
                throw null;
            }
        }
        c cVar2 = new c(eVar2);
        this.f4107b = cVar2;
        return cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f4106a.equals(((c) obj).f4106a);
    }

    public final f f() {
        f fVarF = this.f4106a.f();
        if (fVarF != null) {
            return fVarF;
        }
        a(9);
        throw null;
    }

    public final f g() {
        f fVarF;
        e eVar = this.f4106a;
        if (eVar.f4111a.isEmpty()) {
            fVarF = e.f4108e;
            if (fVarF == null) {
                e.a(12);
                throw null;
            }
        } else {
            fVarF = eVar.f();
            if (fVarF == null) {
                e.a(13);
                throw null;
            }
        }
        return fVarF;
    }

    public final boolean h(f fVar) {
        if (fVar == null) {
            a(12);
            throw null;
        }
        String str = this.f4106a.f4111a;
        if (str.isEmpty()) {
            return false;
        }
        int iIndexOf = str.indexOf(46);
        if (iIndexOf == -1) {
            iIndexOf = str.length();
        }
        String strB = fVar.b();
        return iIndexOf == strB.length() && str.regionMatches(0, strB, 0, iIndexOf);
    }

    public final int hashCode() {
        return this.f4106a.f4111a.hashCode();
    }

    public final e i() {
        e eVar = this.f4106a;
        if (eVar != null) {
            return eVar;
        }
        a(5);
        throw null;
    }

    public final String toString() {
        return this.f4106a.toString();
    }

    public c(e eVar) {
        if (eVar != null) {
            this.f4106a = eVar;
        } else {
            a(2);
            throw null;
        }
    }

    public c(e eVar, c cVar) {
        this.f4106a = eVar;
        this.f4107b = cVar;
    }
}
