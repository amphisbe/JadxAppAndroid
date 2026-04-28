package j2;

import L1.o;
import a.AbstractC0687a;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import dc.C3337h;
import g2.x;
import g2.z;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: j2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3699c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p2.l f33378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f33379c;

    public /* synthetic */ C3699c(Object obj, p2.l lVar, int i7) {
        this.f33377a = i7;
        this.f33379c = obj;
        this.f33378b = lVar;
    }

    @Override // j2.g
    public final Object a(N9.d dVar) {
        p2.l lVar = this.f33378b;
        Object obj = this.f33379c;
        switch (this.f33377a) {
            case 0:
                return new d(new BitmapDrawable(lVar.f35894a.getResources(), (Bitmap) obj), false, 2);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    C3337h c3337h = new C3337h();
                    c3337h.write(byteBuffer);
                    byteBuffer.position(0);
                    return new m(new z(c3337h, new x(lVar.f35894a, 0), null), null, 2);
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    throw th;
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = u2.g.f37762a;
                boolean z3 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof o);
                if (z3) {
                    bitmapDrawable = new BitmapDrawable(lVar.f35894a.getResources(), AbstractC0687a.f(bitmapDrawable, lVar.f35895b, lVar.f35897d, lVar.f35898e, lVar.f35899f));
                }
                return new d(bitmapDrawable, z3, 2);
        }
    }
}
