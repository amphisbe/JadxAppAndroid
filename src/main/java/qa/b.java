package Qa;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6756a;

    public b(String str) {
        if (str != null) {
            this.f6756a = str;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r9) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Qa.b.a(int):void");
    }

    public static b b(Ia.c cVar) {
        if (cVar != null) {
            return new b(cVar.b().replace('.', '/'));
        }
        a(4);
        throw null;
    }

    public static b c(String str) {
        if (str != null) {
            return new b(str);
        }
        a(0);
        throw null;
    }

    public static String e(Ia.b bVar) {
        String strReplace = bVar.f4103b.b().replace('.', '$');
        Ia.c cVar = bVar.f4102a;
        if (!cVar.d()) {
            strReplace = cVar.b().replace('.', '/') + "/" + strReplace;
        }
        if (strReplace != null) {
            return strReplace;
        }
        a(3);
        throw null;
    }

    public final String d() {
        String str = this.f6756a;
        if (str != null) {
            return str;
        }
        a(10);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f6756a.equals(((b) obj).f6756a);
    }

    public final int hashCode() {
        return this.f6756a.hashCode();
    }

    public final String toString() {
        return this.f6756a;
    }
}
