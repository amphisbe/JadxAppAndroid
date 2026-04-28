package E9;

import R1.q;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f2390f = new e(1, 1, k.f2403a);

    @Override // E9.j, E9.f
    public final StringBuilder a(StringBuilder sb2) {
        sb2.append("{ ");
        q qVarC = c();
        j jVar = new j(this.f2392b, this.f2393c, this.f2391a);
        int i7 = 0;
        while (true) {
            int i9 = this.f2400d;
            if (i7 >= i9) {
                sb2.append(" }");
                return sb2;
            }
            sb2.append('\"');
            sb2.append(qVarC.C(i7).toString());
            sb2.append("\" : ");
            sb2.append(jVar.b(i7).toString());
            if (i7 != i9 - 1) {
                sb2.append(", ");
            }
            i7++;
        }
    }

    public final q c() {
        int i7 = this.f2393c;
        int i9 = this.f2392b - (i7 * 3);
        a aVar = this.f2391a;
        return new q(new i(aVar, k.a(i9, i7, aVar), (int) k.e(i9 + i7, i7, aVar), 4), 9);
    }
}
