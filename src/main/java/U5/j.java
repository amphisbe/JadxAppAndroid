package U5;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends U8.b {
    @Override // U8.b
    public final void J(k kVar, float f5) {
        kVar.f7819o.f7833b = f5 / 10000.0f;
        kVar.invalidateSelf();
    }

    @Override // U8.b
    public final float u(k kVar) {
        return kVar.f7819o.f7833b * 10000.0f;
    }
}
