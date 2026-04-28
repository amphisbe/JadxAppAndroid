package K2;

import B.AbstractC0342t;
import Ja.C0494a;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: K2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0510a implements B2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4628c;

    public /* synthetic */ C0510a(int i7, Object obj, Object obj2) {
        this.f4626a = i7;
        this.f4627b = obj;
        this.f4628c = obj2;
    }

    @Override // B2.j
    public final boolean a(Object obj, B2.h hVar) {
        switch (this.f4626a) {
            case 0:
                return ((B2.j) this.f4627b).a(obj, hVar);
            case 1:
                AbstractC0342t.w(obj);
                return true;
            case 2:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    @Override // B2.j
    public final D2.B b(Object obj, int i7, int i9, B2.h hVar) {
        boolean z3;
        x xVar;
        X2.e eVar;
        switch (this.f4626a) {
            case 0:
                D2.B b8 = ((B2.j) this.f4627b).b(obj, i7, i9, hVar);
                if (b8 == null) {
                    return null;
                }
                return new C0512c((Resources) this.f4628c, b8);
            case 1:
                return c(AbstractC0342t.g(obj), i7, i9, hVar);
            case 2:
                D2.B bC = ((M2.b) this.f4627b).c((Uri) obj);
                if (bC == null) {
                    return null;
                }
                return r.a((E2.a) this.f4628c, (Drawable) ((M2.a) bC).get(), i7, i9);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof x) {
                    xVar = (x) inputStream;
                    z3 = false;
                } else {
                    z3 = true;
                    xVar = new x(inputStream, (E2.f) this.f4628c);
                }
                ArrayDeque arrayDeque = X2.e.f8291c;
                synchronized (arrayDeque) {
                    eVar = (X2.e) arrayDeque.poll();
                    break;
                }
                if (eVar == null) {
                    eVar = new X2.e();
                }
                X2.e eVar2 = eVar;
                eVar2.f8292a = xVar;
                C0494a c0494a = new C0494a(eVar2);
                qc.c cVar = new qc.c(15, xVar, eVar2);
                try {
                    p pVar = (p) this.f4627b;
                    C0512c c0512cA = pVar.a(new com.facebook.applinks.a(pVar.f4659c, c0494a, pVar.f4660d), i7, i9, hVar, cVar);
                    eVar2.f8293b = null;
                    eVar2.f8292a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(eVar2);
                        break;
                    }
                    if (z3) {
                        xVar.release();
                    }
                    return c0512cA;
                } catch (Throwable th) {
                    eVar2.f8293b = null;
                    eVar2.f8292a = null;
                    ArrayDeque arrayDeque2 = X2.e.f8291c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(eVar2);
                        if (z3) {
                            xVar.release();
                        }
                        throw th;
                    }
                }
        }
    }

    public C0512c c(ImageDecoder.Source source, int i7, int i9, B2.h hVar) throws IOException {
        B2.a aVar = (B2.a) hVar.c(p.f4653f);
        n nVar = (n) hVar.c(n.f4650g);
        B2.g gVar = p.f4656i;
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new J2.b(this, i7, i9, hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue(), aVar, nVar, (B2.i) hVar.c(p.f4654g)));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + TextureRenderKeys.KEY_IS_X + bitmapDecodeBitmap.getHeight() + "] for [" + i7 + TextureRenderKeys.KEY_IS_X + i9 + "]");
        }
        return new C0512c((B8.c) this.f4628c, bitmapDecodeBitmap);
    }

    public C0510a() {
        this.f4626a = 1;
        this.f4627b = v.a();
        this.f4628c = new B8.c(5);
    }

    public C0510a(Resources resources, B2.j jVar) {
        this.f4626a = 0;
        this.f4628c = resources;
        this.f4627b = jVar;
    }
}
