package K2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: renamed from: K2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0512c implements D2.B, D2.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4632a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4634c;

    public C0512c(E2.a aVar, Bitmap bitmap) {
        X2.g.c(bitmap, "Bitmap must not be null");
        this.f4633b = bitmap;
        X2.g.c(aVar, "BitmapPool must not be null");
        this.f4634c = aVar;
    }

    public static C0512c a(E2.a aVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C0512c(aVar, bitmap);
    }

    @Override // D2.B
    public final Class b() {
        switch (this.f4632a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // D2.B
    public final Object get() {
        switch (this.f4632a) {
            case 0:
                return (Bitmap) this.f4633b;
            default:
                return new BitmapDrawable((Resources) this.f4633b, (Bitmap) ((D2.B) this.f4634c).get());
        }
    }

    @Override // D2.B
    public final int getSize() {
        switch (this.f4632a) {
            case 0:
                return X2.m.c((Bitmap) this.f4633b);
            default:
                return ((D2.B) this.f4634c).getSize();
        }
    }

    @Override // D2.x
    public final void initialize() {
        switch (this.f4632a) {
            case 0:
                ((Bitmap) this.f4633b).prepareToDraw();
                break;
            default:
                D2.B b8 = (D2.B) this.f4634c;
                if (b8 instanceof D2.x) {
                    ((D2.x) b8).initialize();
                }
                break;
        }
    }

    @Override // D2.B
    public final void recycle() {
        switch (this.f4632a) {
            case 0:
                ((E2.a) this.f4634c).c((Bitmap) this.f4633b);
                break;
            default:
                ((D2.B) this.f4634c).recycle();
                break;
        }
    }

    public C0512c(Resources resources, D2.B b8) {
        X2.g.c(resources, "Argument must not be null");
        this.f4633b = resources;
        X2.g.c(b8, "Argument must not be null");
        this.f4634c = b8;
    }
}
