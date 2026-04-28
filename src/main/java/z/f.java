package z;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import y.AbstractC4637a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC4735c f39830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f39837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f39838i;
    public int j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f39839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f39840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f39841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f39842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f39843p;

    public f() {
        super(-2, -2);
        this.f39831b = false;
        this.f39832c = 0;
        this.f39833d = 0;
        this.f39834e = -1;
        this.f39835f = -1;
        this.f39836g = 0;
        this.f39837h = 0;
        this.f39843p = new Rect();
    }

    public final boolean a(int i7) {
        if (i7 == 0) {
            return this.f39840m;
        }
        if (i7 != 1) {
            return false;
        }
        return this.f39841n;
    }

    public final void b(AbstractC4735c abstractC4735c) {
        AbstractC4735c abstractC4735c2 = this.f39830a;
        if (abstractC4735c2 != abstractC4735c) {
            if (abstractC4735c2 != null) {
                abstractC4735c2.j();
            }
            this.f39830a = abstractC4735c;
            this.f39831b = true;
            if (abstractC4735c != null) {
                abstractC4735c.g(this);
            }
        }
    }

    public f(Context context, AttributeSet attributeSet) {
        AbstractC4735c abstractC4735c;
        super(context, attributeSet);
        this.f39831b = false;
        this.f39832c = 0;
        this.f39833d = 0;
        this.f39834e = -1;
        this.f39835f = -1;
        this.f39836g = 0;
        this.f39837h = 0;
        this.f39843p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4637a.f38905b);
        this.f39832c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f39835f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f39833d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f39834e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f39836g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f39837h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f39831b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f9655t;
            if (TextUtils.isEmpty(string)) {
                abstractC4735c = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f9655t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f9657v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f9656u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC4735c = (AbstractC4735c) constructor.newInstance(context, attributeSet);
                } catch (Exception e2) {
                    throw new RuntimeException(Z1.a.l("Could not inflate Behavior subclass ", string), e2);
                }
            }
            this.f39830a = abstractC4735c;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC4735c abstractC4735c2 = this.f39830a;
        if (abstractC4735c2 != null) {
            abstractC4735c2.g(this);
        }
    }

    public f(f fVar) {
        super((ViewGroup.MarginLayoutParams) fVar);
        this.f39831b = false;
        this.f39832c = 0;
        this.f39833d = 0;
        this.f39834e = -1;
        this.f39835f = -1;
        this.f39836g = 0;
        this.f39837h = 0;
        this.f39843p = new Rect();
    }

    public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f39831b = false;
        this.f39832c = 0;
        this.f39833d = 0;
        this.f39834e = -1;
        this.f39835f = -1;
        this.f39836g = 0;
        this.f39837h = 0;
        this.f39843p = new Rect();
    }

    public f(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f39831b = false;
        this.f39832c = 0;
        this.f39833d = 0;
        this.f39834e = -1;
        this.f39835f = -1;
        this.f39836g = 0;
        this.f39837h = 0;
        this.f39843p = new Rect();
    }
}
