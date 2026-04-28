package n;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: n.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3989s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f34814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f34815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f34816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f34817d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f34814a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f34815b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f34816c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f34817d = true;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
    }
}
