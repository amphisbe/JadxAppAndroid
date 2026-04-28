package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: n.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3975l0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f34752l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f34753m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34754a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34755b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f34756c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34757d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34758e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f34759f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34760g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f34761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f34762i;
    public final Context j;
    public final C3969i0 k;

    static {
        new ConcurrentHashMap();
    }

    public C3975l0(TextView textView) {
        this.f34762i = textView;
        this.j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.k = new C3971j0();
        } else {
            this.k = new C3969i0();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i7 : iArr) {
            if (i7 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i7)) < 0) {
                arrayList.add(Integer.valueOf(i7));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr2[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f34753m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e2);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f34755b) {
                if (this.f34762i.getMeasuredHeight() <= 0 || this.f34762i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.k.b(this.f34762i) ? 1048576 : (this.f34762i.getMeasuredWidth() - this.f34762i.getTotalPaddingLeft()) - this.f34762i.getTotalPaddingRight();
                int height = (this.f34762i.getHeight() - this.f34762i.getCompoundPaddingBottom()) - this.f34762i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f34752l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f34762i.getTextSize()) {
                            g(fC, 0);
                        }
                    } finally {
                    }
                }
            }
            this.f34755b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f34759f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i7 = length - 1;
        int i9 = 0;
        int i10 = 1;
        while (i10 <= i7) {
            int i11 = (i10 + i7) / 2;
            int i12 = this.f34759f[i11];
            TextView textView = this.f34762i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int iB = AbstractC3963f0.b(textView);
            TextPaint textPaint = this.f34761h;
            if (textPaint == null) {
                this.f34761h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f34761h.set(textView.getPaint());
            this.f34761h.setTextSize(i12);
            StaticLayout staticLayoutA = AbstractC3967h0.a(text, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iB, this.f34762i, this.f34761h, this.k);
            if ((iB == -1 || (staticLayoutA.getLineCount() <= iB && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i13 = i11 + 1;
                i9 = i10;
                i10 = i13;
            } else {
                i9 = i11 - 1;
                i7 = i9;
            }
        }
        return this.f34759f[i9];
    }

    public final boolean f() {
        return j() && this.f34754a != 0;
    }

    public final void g(float f5, int i7) {
        Context context = this.j;
        float fApplyDimension = TypedValue.applyDimension(i7, f5, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f34762i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zA = AbstractC3965g0.a(textView);
            if (textView.getLayout() != null) {
                this.f34755b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (zA) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f34754a == 1) {
            if (!this.f34760g || this.f34759f.length == 0) {
                int iFloor = ((int) Math.floor((this.f34758e - this.f34757d) / this.f34756c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i7 = 0; i7 < iFloor; i7++) {
                    iArr[i7] = Math.round((i7 * this.f34756c) + this.f34757d);
                }
                this.f34759f = b(iArr);
            }
            this.f34755b = true;
        } else {
            this.f34755b = false;
        }
        return this.f34755b;
    }

    public final boolean i() {
        boolean z3 = this.f34759f.length > 0;
        this.f34760g = z3;
        if (z3) {
            this.f34754a = 1;
            this.f34757d = r0[0];
            this.f34758e = r0[r1 - 1];
            this.f34756c = -1.0f;
        }
        return z3;
    }

    public final boolean j() {
        return !(this.f34762i instanceof C3994v);
    }

    public final void k(float f5, float f10, float f11) {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f5 + "px) is less or equal to (0px)");
        }
        if (f10 <= f5) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f10 + "px) is less or equal to minimum auto-size text size (" + f5 + "px)");
        }
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f11 + "px) is less or equal to (0px)");
        }
        this.f34754a = 1;
        this.f34757d = f5;
        this.f34758e = f10;
        this.f34756c = f11;
        this.f34760g = false;
    }
}
