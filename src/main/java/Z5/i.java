package Z5;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends Yb.d {
    @Override // Yb.d
    public final void Z(u uVar, float f5, float f10) {
        uVar.d(f10 * f5, 180.0f, 90.0f);
        float f11 = f10 * 2.0f * f5;
        q qVar = new q(0.0f, 0.0f, f11, f11);
        qVar.f8847f = 180.0f;
        qVar.f8848g = 90.0f;
        uVar.f8859f.add(qVar);
        o oVar = new o(qVar);
        uVar.a(180.0f);
        uVar.f8860g.add(oVar);
        uVar.f8857d = 270.0f;
        float f12 = (0.0f + f11) * 0.5f;
        float f13 = (f11 - 0.0f) / 2.0f;
        double d9 = 270.0f;
        uVar.f8855b = (((float) Math.cos(Math.toRadians(d9))) * f13) + f12;
        uVar.f8856c = (f13 * ((float) Math.sin(Math.toRadians(d9)))) + f12;
    }
}
