package u2;

import K9.t;
import Pb.D;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import com.formal.shortsky.R;
import java.io.Closeable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import p2.s;
import q2.C4244a;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f37762a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f37763b = Bitmap.Config.HARDWARE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f37764c = new D((String[]) new ArrayList(20).toArray(new String[0]));

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || u.R(str)) {
            return null;
        }
        String strP0 = u.p0(u.p0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(u.k0('.', u.k0('/', strP0, strP0), ""));
    }

    public static final s c(ImageView imageView) {
        Object tag = imageView.getTag(R.id.coil_request_manager);
        s sVar = tag instanceof s ? (s) tag : null;
        if (sVar == null) {
            synchronized (imageView) {
                try {
                    Object tag2 = imageView.getTag(R.id.coil_request_manager);
                    s sVar2 = tag2 instanceof s ? (s) tag2 : null;
                    if (sVar2 != null) {
                        sVar = sVar2;
                    } else {
                        sVar = new s(imageView);
                        imageView.addOnAttachStateChangeListener(sVar);
                        imageView.setTag(R.id.coil_request_manager, sVar);
                    }
                } finally {
                }
            }
        }
        return sVar;
    }

    public static final boolean d(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "file") && Intrinsics.areEqual((String) t.E0(uri.getPathSegments()), "android_asset");
    }

    public static final int e(I4.d dVar, int i7) {
        if (dVar instanceof C4244a) {
            return ((C4244a) dVar).f36167b;
        }
        int iD = AbstractC4428f.d(i7);
        if (iD == 0) {
            return Integer.MIN_VALUE;
        }
        if (iD == 1) {
            return Integer.MAX_VALUE;
        }
        throw new A0.f();
    }
}
