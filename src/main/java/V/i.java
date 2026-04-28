package v;

import java.util.ArrayList;
import w.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public d[] f38066q0 = new d[4];

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f38067r0 = 0;

    public final void R(int i7, ArrayList arrayList, m mVar) {
        for (int i9 = 0; i9 < this.f38067r0; i9++) {
            d dVar = this.f38066q0[i9];
            ArrayList arrayList2 = mVar.f38424a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i10 = 0; i10 < this.f38067r0; i10++) {
            w.g.b(this.f38066q0[i10], i7, arrayList, mVar);
        }
    }

    public void S() {
    }
}
