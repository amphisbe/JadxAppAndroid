package Z5;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends Yb.d {
    @Override // Yb.d
    public final void Z(u uVar, float f5, float f10) {
        uVar.d(f10 * f5, 180.0f, 90.0f);
        double d9 = f10;
        double d10 = f5;
        uVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d9 * d10), (float) (Math.sin(Math.toRadians(0.0f)) * d9 * d10));
    }
}
