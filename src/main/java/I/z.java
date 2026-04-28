package i;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
import n.C3936D;
import n.C3961e0;
import n.C3976m;
import n.C3980o;
import n.C3982p;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f33148b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f33149c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f33150d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f33151e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f33152f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f33153g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r.k f33154h = new r.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f33155a = new Object[2];

    public C3976m a(Context context, AttributeSet attributeSet) {
        return new C3976m(context, attributeSet);
    }

    public C3980o b(Context context, AttributeSet attributeSet) {
        return new C3980o(context, attributeSet, com.formal.shortsky.R.attr.buttonStyle);
    }

    public C3982p c(Context context, AttributeSet attributeSet) {
        return new C3982p(context, attributeSet, com.formal.shortsky.R.attr.checkboxStyle);
    }

    public C3936D d(Context context, AttributeSet attributeSet) {
        return new C3936D(context, attributeSet, com.formal.shortsky.R.attr.radioButtonStyle);
    }

    public C3961e0 e(Context context, AttributeSet attributeSet) {
        return new C3961e0(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        r.k kVar = f33154h;
        Constructor constructor = (Constructor) kVar.getOrDefault(str, null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f33148b);
            kVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f33155a);
    }
}
