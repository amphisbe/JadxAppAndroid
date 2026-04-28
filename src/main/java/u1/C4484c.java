package u1;

/* JADX INFO: renamed from: u1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4484c implements InterfaceC4485d {
    @Override // u1.InterfaceC4485d
    public final boolean a(int i7, float[] fArr) {
        float f5 = fArr[2];
        if (f5 >= 0.95f || f5 <= 0.05f) {
            return false;
        }
        float f10 = fArr[0];
        return f10 < 10.0f || f10 > 37.0f || fArr[1] > 0.82f;
    }
}
