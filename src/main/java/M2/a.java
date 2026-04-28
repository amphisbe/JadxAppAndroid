package M2;

import A2.d;
import D2.B;
import D2.x;
import E2.f;
import X2.g;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.k;
import qc.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements B, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f5621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5622b;

    public a(Drawable drawable, int i7) {
        this.f5622b = i7;
        g.c(drawable, "Argument must not be null");
        this.f5621a = drawable;
    }

    private final void a() {
    }

    @Override // D2.B
    public final Class b() {
        switch (this.f5622b) {
            case 0:
                return this.f5621a.getClass();
            default:
                return O2.b.class;
        }
    }

    @Override // D2.B
    public final Object get() {
        Drawable drawable = this.f5621a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // D2.B
    public final int getSize() {
        switch (this.f5622b) {
            case 0:
                Drawable drawable = this.f5621a;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                O2.g gVar = (O2.g) ((O2.b) this.f5621a).f6064a.f5245b;
                d dVar = gVar.f6083a;
                return (dVar.j.length * 4) + dVar.f120d.limit() + dVar.f125i.length + gVar.f6094n;
        }
    }

    @Override // D2.x
    public void initialize() {
        switch (this.f5622b) {
            case 1:
                ((O2.g) ((O2.b) this.f5621a).f6064a.f5245b).f6092l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f5621a;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof O2.b) {
                    ((O2.g) ((O2.b) drawable).f6064a.f5245b).f6092l.prepareToDraw();
                }
                break;
        }
    }

    @Override // D2.B
    public final void recycle() {
        f fVar;
        f fVar2;
        f fVar3;
        switch (this.f5622b) {
            case 0:
                break;
            default:
                O2.b bVar = (O2.b) this.f5621a;
                bVar.stop();
                bVar.f6067d = true;
                O2.g gVar = (O2.g) bVar.f6064a.f5245b;
                gVar.f6085c.clear();
                Bitmap bitmap = gVar.f6092l;
                if (bitmap != null) {
                    gVar.f6087e.c(bitmap);
                    gVar.f6092l = null;
                }
                gVar.f6088f = false;
                O2.d dVar = gVar.f6091i;
                k kVar = gVar.f6086d;
                if (dVar != null) {
                    kVar.i(dVar);
                    gVar.f6091i = null;
                }
                O2.d dVar2 = gVar.k;
                if (dVar2 != null) {
                    kVar.i(dVar2);
                    gVar.k = null;
                }
                O2.d dVar3 = gVar.f6093m;
                if (dVar3 != null) {
                    kVar.i(dVar3);
                    gVar.f6093m = null;
                }
                d dVar4 = gVar.f6083a;
                dVar4.f126l = null;
                byte[] bArr = dVar4.f125i;
                c cVar = dVar4.f119c;
                if (bArr != null && (fVar3 = (f) cVar.f36530c) != null) {
                    fVar3.g(bArr);
                }
                int[] iArr = dVar4.j;
                if (iArr != null && (fVar2 = (f) cVar.f36530c) != null) {
                    fVar2.g(iArr);
                }
                Bitmap bitmap2 = dVar4.f127m;
                if (bitmap2 != null) {
                    ((E2.a) cVar.f36529b).c(bitmap2);
                }
                dVar4.f127m = null;
                dVar4.f120d = null;
                dVar4.f133s = null;
                byte[] bArr2 = dVar4.f121e;
                if (bArr2 != null && (fVar = (f) cVar.f36530c) != null) {
                    fVar.g(bArr2);
                }
                gVar.j = true;
                break;
        }
    }
}
