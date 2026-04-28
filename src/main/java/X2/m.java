package X2;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f8308a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f8309b = new char[64];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Handler f8310c;

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int b(int i7, int i9, Bitmap.Config config) {
        int i10 = i7 * i9;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i11 = l.f8307a[config.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2 && i11 != 3) {
                i12 = 4;
                if (i11 == 4) {
                    i12 = 8;
                }
            }
        }
        return i10 * i12;
    }

    public static int c(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + TextureRenderKeys.KEY_IS_X + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static ArrayList d(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Handler e() {
        if (f8310c == null) {
            synchronized (m.class) {
                try {
                    if (f8310c == null) {
                        f8310c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f8310c;
    }

    public static int f(int i7, int i9) {
        return (i9 * 31) + i7;
    }

    public static int g(int i7, Object obj) {
        return f(obj == null ? 0 : obj.hashCode(), i7);
    }

    public static boolean h(int i7, int i9) {
        return (i7 > 0 || i7 == Integer.MIN_VALUE) && (i9 > 0 || i9 == Integer.MIN_VALUE);
    }

    public static void i(Runnable runnable) {
        e().post(runnable);
    }
}
