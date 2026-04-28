package n;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: n.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3995v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f34824a;

    static {
        Field declaredField = null;
        try {
            declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        f34824a = declaredField;
    }
}
