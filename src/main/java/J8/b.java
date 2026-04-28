package J8;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f4421b;

    public b(e eVar, d dVar) {
        this.f4421b = eVar;
        this.f4420a = dVar;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f5, Transformation transformation) {
        e eVar = this.f4421b;
        boolean z3 = eVar.f4451i;
        d dVar = eVar.f4444b;
        d dVar2 = this.f4420a;
        if (z3) {
            e.b(f5, dVar2);
            float fFloor = (float) (Math.floor(dVar2.f4434m / 0.8f) + 1.0d);
            float radians = (float) Math.toRadians(((double) dVar2.f4430g) / (dVar2.f4438q * 6.283185307179586d));
            float f10 = dVar2.k;
            float f11 = dVar2.f4433l;
            dVar.f4427d = (((f11 - radians) - f10) * f5) + f10;
            dVar.f4428e = f11;
            eVar.invalidateSelf();
            float f12 = dVar2.f4434m;
            dVar.f4429f = AbstractC3879d.e(fFloor, f12, f5, f12);
            eVar.invalidateSelf();
            return;
        }
        float radians2 = (float) Math.toRadians(((double) dVar2.f4430g) / (dVar2.f4438q * 6.283185307179586d));
        float f13 = dVar2.f4433l;
        float f14 = dVar2.k;
        float f15 = dVar2.f4434m;
        e.b(f5, dVar2);
        if (f5 <= 0.5f) {
            dVar2.f4427d = (e.k.getInterpolation(f5 / 0.5f) * (0.8f - radians2)) + f14;
        }
        if (f5 > 0.5f) {
            dVar2.f4428e = (e.k.getInterpolation((f5 - 0.5f) / 0.5f) * (0.8f - radians2)) + f13;
        }
        dVar.f4429f = (0.25f * f5) + f15;
        eVar.invalidateSelf();
        eVar.f4445c = ((eVar.f4448f / 5.0f) * 1080.0f) + (f5 * 216.0f);
        eVar.invalidateSelf();
    }
}
