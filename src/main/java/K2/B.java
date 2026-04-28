package K2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class B implements B2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4618a;

    public /* synthetic */ B(int i7) {
        this.f4618a = i7;
    }

    @Override // B2.j
    public final /* bridge */ /* synthetic */ boolean a(Object obj, B2.h hVar) {
        switch (this.f4618a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // B2.j
    public final D2.B b(Object obj, int i7, int i9, B2.h hVar) {
        switch (this.f4618a) {
            case 0:
                return new A((Bitmap) obj);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new M2.a(drawable, 0);
                }
                return null;
            default:
                return new A((File) obj);
        }
    }
}
