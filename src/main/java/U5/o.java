package U5;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f7835a;

    public final void a(Canvas canvas, Rect rect, float f5, boolean z3, boolean z7) {
        this.f7835a.a();
        e eVar = (e) this;
        float fWidth = rect.width() / eVar.d();
        float fHeight = rect.height() / eVar.d();
        i iVar = eVar.f7835a;
        float f10 = (iVar.f7813h / 2.0f) + iVar.f7814i;
        canvas.translate((f10 * fWidth) + rect.left, (f10 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (iVar.j != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f11 = -f10;
        canvas.clipRect(f11, f11, f10, f10);
        int i7 = iVar.f7806a;
        eVar.f7790e = i7 / 2 <= iVar.f7807b;
        eVar.f7787b = i7 * f5;
        eVar.f7788c = Math.min(r11, r2) * f5;
        int i9 = iVar.f7813h;
        int i10 = iVar.f7806a;
        float f12 = (i9 - i10) / 2.0f;
        eVar.f7789d = f12;
        if (z3 || z7) {
            if ((z3 && iVar.f7810e == 2) || (z7 && iVar.f7811f == 1)) {
                eVar.f7789d = (((1.0f - f5) * i10) / 2.0f) + f12;
            } else if ((z3 && iVar.f7810e == 1) || (z7 && iVar.f7811f == 2)) {
                eVar.f7789d = f12 - (((1.0f - f5) * i10) / 2.0f);
            }
        }
        if (z7 && iVar.f7811f == 3) {
            eVar.f7791f = f5;
        } else {
            eVar.f7791f = 1.0f;
        }
    }
}
