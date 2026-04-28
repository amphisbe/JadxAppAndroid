package U2;

import X2.g;
import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Integer f7759d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f7760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7761b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f7762c;

    public e(ImageView imageView) {
        this.f7760a = imageView;
    }

    public final int a(int i7, int i9, int i10) {
        int i11 = i9 - i10;
        if (i11 > 0) {
            return i11;
        }
        int i12 = i7 - i10;
        if (i12 > 0) {
            return i12;
        }
        ImageView imageView = this.f7760a;
        if (imageView.isLayoutRequested() || i9 != -2) {
            return 0;
        }
        if (Log.isLoggable("ViewTarget", 4)) {
            Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        Context context = imageView.getContext();
        if (f7759d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            g.c(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f7759d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f7759d.intValue();
    }
}
