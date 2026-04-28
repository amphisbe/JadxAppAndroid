package com.gyf.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20700f;

    public a(Activity activity) {
        int iA;
        this.f20699e = activity.getResources().getConfiguration().orientation == 1;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        float f5 = displayMetrics.widthPixels;
        float f10 = displayMetrics.density;
        this.f20700f = Math.min(f5 / f10, displayMetrics.heightPixels / f10);
        this.f20695a = a(activity, "status_bar_height");
        View viewFindViewById = activity.getWindow().findViewById(R.id.action_bar_container);
        if ((viewFindViewById != null ? viewFindViewById.getMeasuredHeight() : 0) == 0) {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true);
            TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        if (b(activity)) {
            iA = a(activity, activity.getResources().getConfiguration().orientation == 1 ? "navigation_bar_height" : "navigation_bar_height_landscape");
        } else {
            iA = 0;
        }
        this.f20697c = iA;
        this.f20698d = b(activity) ? a(activity, "navigation_bar_width") : 0;
        this.f20696b = iA > 0;
    }

    public static int a(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize && (Build.VERSION.SDK_INT < 29 || str.equals("status_bar_height"))) {
                    return dimensionPixelSize2;
                }
                float f5 = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f5 >= 0.0f ? f5 + 0.5f : f5 - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    public static boolean b(Activity activity) {
        f fVarO = fc.a.o(activity);
        if (!fVarO.f20717b && fVarO.f20716a) {
            return false;
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i7 = displayMetrics.heightPixels;
        int i9 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i9 - displayMetrics2.widthPixels > 0 || i7 - displayMetrics2.heightPixels > 0;
    }

    public final boolean c() {
        return this.f20700f >= 600.0f || this.f20699e;
    }
}
