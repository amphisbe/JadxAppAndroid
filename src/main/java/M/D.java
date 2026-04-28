package M;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {
    public static PointerIcon a(Bitmap bitmap, float f5, float f10) {
        return PointerIcon.create(bitmap, f5, f10);
    }

    public static PointerIcon b(Context context, int i7) {
        return PointerIcon.getSystemIcon(context, i7);
    }

    public static PointerIcon c(Resources resources, int i7) {
        return PointerIcon.load(resources, i7);
    }
}
