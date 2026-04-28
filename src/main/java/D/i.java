package D;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static Drawable a(Resources resources, int i7, Resources.Theme theme) {
        return resources.getDrawable(i7, theme);
    }

    public static Drawable b(Resources resources, int i7, int i9, Resources.Theme theme) {
        return resources.getDrawableForDensity(i7, i9, theme);
    }
}
