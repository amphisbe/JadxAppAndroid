package M;

import android.graphics.HardwareRenderer;
import android.graphics.RenderNode;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class G0 {
    public static /* synthetic */ HardwareRenderer g() {
        return new HardwareRenderer();
    }

    public static /* synthetic */ RenderNode j() {
        return new RenderNode("BlurEffect");
    }

    public static /* bridge */ /* synthetic */ ColorStateListDrawable k(Drawable drawable) {
        return (ColorStateListDrawable) drawable;
    }

    public static /* synthetic */ void n() {
    }

    public static /* bridge */ /* synthetic */ boolean x(Drawable drawable) {
        return drawable instanceof ColorStateListDrawable;
    }

    public static /* synthetic */ void z() {
    }
}
