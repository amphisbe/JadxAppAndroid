package g2;

import android.os.Build;
import dc.InterfaceC3339j;

/* JADX INFO: loaded from: classes.dex */
public final class q implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32201a = true;

    @Override // g2.g
    public final h a(j2.m mVar, p2.l lVar) {
        InterfaceC3339j interfaceC3339jL = mVar.f33403a.l();
        if (!interfaceC3339jL.N(0L, n.f32189b) && !interfaceC3339jL.N(0L, n.f32188a) && (!interfaceC3339jL.N(0L, n.f32190c) || !interfaceC3339jL.N(8L, n.f32191d) || !interfaceC3339jL.N(12L, n.f32192e) || !interfaceC3339jL.r(17L) || ((byte) (interfaceC3339jL.z().o(16L) & 2)) <= 0)) {
            if (Build.VERSION.SDK_INT < 30 || !interfaceC3339jL.N(4L, n.f32193f)) {
                return null;
            }
            if (!interfaceC3339jL.N(8L, n.f32194g) && !interfaceC3339jL.N(8L, n.f32195h) && !interfaceC3339jL.N(8L, n.f32196i)) {
                return null;
            }
        }
        return new v(mVar.f33403a, lVar, this.f32201a);
    }

    public final boolean equals(Object obj) {
        return obj instanceof q;
    }

    public final int hashCode() {
        return q.class.hashCode();
    }
}
