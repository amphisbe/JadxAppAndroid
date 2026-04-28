package M;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f5579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f5580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f5581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f5582d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f5579a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f5580b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f5581c = declaredField3;
            declaredField3.setAccessible(true);
            f5582d = true;
        } catch (ReflectiveOperationException e2) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e2.getMessage(), e2);
        }
    }
}
