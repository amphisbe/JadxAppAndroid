package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DZJ {
    private static ViewConfiguration CjQ = null;
    private static int HFI = -1;
    private static int JEb = -1;
    private static float JXf = -1.0f;
    private static final Object QgL = new Object();
    private static boolean TH = true;
    private static float ZAy = -1.0f;
    private static float cMH = -1.0f;
    private static int ed = -1;
    private static Boolean par = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static int f18678pc = -1;
    private static WindowManager qQ = null;
    private static int ys = -1;

    public static float CjQ(Context context) {
        ZAy(context, true);
        return ZAy;
    }

    public static boolean GEA(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int HFI(Context context) {
        if (context == null) {
            com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        }
        if (context == null) {
            return HFI;
        }
        if (context.getResources() != null && context.getResources().getConfiguration() != null) {
            HFI = context.getResources().getConfiguration().smallestScreenWidthDp;
        }
        return HFI;
    }

    public static float JEb(Context context) {
        ZAy(context);
        return JXf;
    }

    private static boolean JXf() {
        return ZAy < 0.0f || ed < 0 || JXf < 0.0f || f18678pc < 0 || ys < 0;
    }

    public static boolean NJ(Context context) {
        String str = Build.MODEL;
        return str.equals("IN2010") || str.equals("IN2020") || str.equals("KB2000") || str.startsWith("ONEPLUS");
    }

    public static int QgL(Context context) {
        return ((Integer) par(context).second).intValue();
    }

    public static int TH(Context context) {
        return ((Integer) par(context).first).intValue();
    }

    public static boolean YF(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    private static boolean ZAy(int i7) {
        return i7 == 0 || i7 == 8 || i7 == 4;
    }

    public static boolean bzE(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int cMH(Context context) {
        ZAy(context);
        return ed;
    }

    public static Pair<Integer, Integer> par(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public static int pc(Context context) {
        ZAy(context);
        return JXf(context, f18678pc);
    }

    public static int qQ(Context context) {
        ZAy(context);
        return JXf(context, ys);
    }

    public static boolean uLe(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            if (string != null) {
                if (!TextUtils.isEmpty(string)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int ys(Context context) {
        ZAy(context);
        return ys;
    }

    public static int JXf(Context context, float f5) {
        ZAy(context, true);
        float fCjQ = CjQ(context);
        if (fCjQ <= 0.0f) {
            fCjQ = 1.0f;
        }
        return (int) ((f5 / fCjQ) + 0.5f);
    }

    public static void ZAy(Context context) {
        ZAy(context, false);
    }

    public static int ed(Context context, float f5) {
        if (f5 == 0.0f) {
            return 0;
        }
        return Float.valueOf(ZAy(context, f5, true)).intValue();
    }

    public static void ZAy(Context context, boolean z3) {
        Context contextZAy = context == null ? com.bytedance.sdk.openadsdk.core.uLe.ZAy() : context;
        if (contextZAy == null) {
            return;
        }
        qQ = (WindowManager) contextZAy.getSystemService("window");
        if (JXf() || z3) {
            DisplayMetrics displayMetrics = contextZAy.getResources().getDisplayMetrics();
            ZAy = displayMetrics.density;
            ed = displayMetrics.densityDpi;
            JXf = displayMetrics.scaledDensity;
            f18678pc = displayMetrics.widthPixels;
            ys = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.orientation == 1) {
            int i7 = f18678pc;
            int i9 = ys;
            if (i7 > i9) {
                f18678pc = i9;
                ys = i7;
            }
        } else {
            int i10 = f18678pc;
            int i11 = ys;
            if (i10 < i11) {
                f18678pc = i11;
                ys = i10;
            }
        }
        HFI = configuration.smallestScreenWidthDp;
    }

    public static int[] ed(Context context) {
        if (context == null) {
            return null;
        }
        if (qQ == null) {
            qQ = (WindowManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = qQ;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i7 = displayMetrics.widthPixels;
            int i9 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i7 = point.x;
                i9 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i7;
            iArr[1] = i9;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static boolean pc(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void qQ(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static void ys(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.DZJ.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    DZJ.ZAy(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.start();
    }

    public static int JXf(Context context) {
        ZAy(context);
        return f18678pc;
    }

    public static boolean pc(Activity activity) {
        DisplayCutout displayCutout;
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                displayCutout = rootWindowInsets.getDisplayCutout();
                TH = false;
            } else {
                displayCutout = null;
            }
            return displayCutout != null;
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e2.getMessage());
            return false;
        }
    }

    @Nullable
    public static int[] JXf(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static void HFI(View view) {
        if (view == null) {
            return;
        }
        ZAy(view, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.DZJ.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                onAnimationEnd(animator);
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static boolean JXf(Activity activity) {
        if (par == null) {
            synchronized (QgL) {
                try {
                    if (par == null) {
                        String strZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("cutout_devices", "");
                        String str = Build.MODEL;
                        if (!TextUtils.isEmpty(strZAy) && !TextUtils.isEmpty(str)) {
                            try {
                                JSONArray jSONArray = new JSONArray(strZAy);
                                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                    if (str.equals(jSONArray.getString(i7))) {
                                        par = Boolean.TRUE;
                                        return true;
                                    }
                                }
                            } catch (Exception e2) {
                                com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e2.getMessage());
                            }
                        }
                        par = Boolean.valueOf(pc(activity) || ZAy("ro.miui.notch", activity) == 1 || bzE(activity) || YF(activity) || GEA(activity) || NJ(activity) || uLe(activity));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return par.booleanValue();
    }

    public static float ZAy(Context context, float f5) {
        ZAy(context);
        return JEb(context) * f5;
    }

    public static int[] ed(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static float ZAy(Context context, float f5, boolean z3) {
        ZAy(context);
        return (CjQ(context) * f5) + (z3 ? 0.5f : 0.0f);
    }

    public static void ed(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    @Nullable
    public static int[] ZAy(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static boolean ed() {
        return TH && Build.VERSION.SDK_INT >= 28;
    }

    private static Bitmap ed(com.bytedance.sdk.component.JEb.HFI hfi) {
        if (hfi == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(hfi.getWidth(), hfi.getHeight(), Bitmap.Config.RGB_565);
            hfi.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ZAy(View view, int i7) {
        if (view == null || view.getVisibility() == i7 || !ZAy(i7)) {
            return;
        }
        view.setVisibility(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf(final com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, String str2, final Bitmap bitmap, final String str3, final long j) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.utils.DZJ.4
                        @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                        public JSONObject ZAy() {
                            try {
                                int iZAy = DZJ.ZAy(bitmap);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("url", str3);
                                long j9 = j;
                                if (j9 != -1) {
                                    jSONObject.put("page_id", j9);
                                }
                                jSONObject.put("render_type", "h5");
                                jSONObject.put("render_type_2", 0);
                                jSONObject.put("is_blank", iZAy == 100 ? 1 : 0);
                                jSONObject.put("is_playable", com.bytedance.sdk.openadsdk.core.model.Ztl.ed(hjq) ? 1 : 0);
                                jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(hjq) ? 1 : 0);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                    return jSONObject2;
                                } catch (JSONException unused) {
                                    return jSONObject2;
                                }
                            } catch (JSONException unused2) {
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
            }
        }
    }

    public static void ZAy(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public static void ZAy(View view, int i7, int i9, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ZAy(view, (ViewGroup.MarginLayoutParams) layoutParams, i7, i9, i10, i11);
    }

    private static ArrayList<Integer> ed(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i7 = width * height;
            int[] iArr = new int[i7];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i9 = 0; i9 < i7; i9++) {
                int i10 = iArr[i9];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i10) >> 16, (65280 & i10) >> 8, i10 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void ZAy(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i7, int i9, int i10, int i11) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i7 && marginLayoutParams.topMargin == i9 && marginLayoutParams.rightMargin == i10 && marginLayoutParams.bottomMargin == i11) {
            return;
        }
        if (i7 != -3) {
            marginLayoutParams.leftMargin = i7;
        }
        if (i9 != -3) {
            marginLayoutParams.topMargin = i9;
        }
        if (i10 != -3) {
            marginLayoutParams.rightMargin = i10;
        }
        if (i11 != -3) {
            marginLayoutParams.bottomMargin = i11;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void ed(View view, final float f5) {
        if (view != null && f5 > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.DZJ.5
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f5);
                }
            });
            view.setClipToOutline(true);
        }
    }

    private static Bitmap ZAy(WebView webView) {
        Bitmap bitmapCreateBitmap = null;
        try {
            Picture pictureCapturePicture = webView.capturePicture();
            bitmapCreateBitmap = Bitmap.createBitmap(pictureCapturePicture.getWidth(), pictureCapturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            pictureCapturePicture.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", th.getMessage());
            return bitmapCreateBitmap;
        }
    }

    public static float ZAy() {
        float f5 = cMH;
        if (f5 > 0.0f) {
            return f5;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0.0f;
        }
        float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
        cMH = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static void ZAy(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e2.getMessage());
        }
    }

    public static int ZAy(String str, Activity activity) {
        if (!uH.ys()) {
            return 0;
        }
        try {
            Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(str), 0)).intValue();
        } catch (ClassNotFoundException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e2.getMessage());
            return 0;
        } catch (IllegalAccessException e10) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e10.getMessage());
            return 0;
        } catch (IllegalArgumentException e11) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e11.getMessage());
            return 0;
        } catch (NoSuchMethodException e12) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e12.getMessage());
            return 0;
        } catch (InvocationTargetException e13) {
            com.bytedance.sdk.component.utils.VN.JXf("UIUtils", e13.getMessage());
            return 0;
        }
    }

    public static void ZAy(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.VN.JXf("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void ZAy(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.VN.JXf("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void ZAy(View view, float f5) {
        if (view == null) {
            return;
        }
        view.setAlpha(f5);
    }

    public static void ZAy(TextView textView, com.bytedance.sdk.openadsdk.core.widget.NJ nj, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        ZAy(textView, nj, hjq, 14);
    }

    public static void ZAy(TextView textView, com.bytedance.sdk.openadsdk.core.widget.NJ nj, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7) {
        ZAy(textView, nj, (hjq == null || hjq.VR() == null) ? -1.0d : hjq.VR().pc(), i7);
    }

    public static void ZAy(TextView textView, com.bytedance.sdk.openadsdk.core.widget.NJ nj, double d9, int i7) {
        if (d9 == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            nj.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d9)));
            }
            ZAy(nj, d9, i7);
        }
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.widget.NJ nj, double d9, int i7) {
        if (d9 < 0.0d) {
            nj.setVisibility(8);
        } else {
            nj.setVisibility(0);
            nj.ZAy(d9, i7);
        }
    }

    public static Bitmap ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        WebView webView = hfi.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap bitmapEd = ed(hfi);
        if (bitmapEd == null) {
            bitmapEd = ZAy(webView);
        }
        webView.setLayerType(layerType, null);
        if (bitmapEd == null) {
            return null;
        }
        return com.bytedance.sdk.component.utils.pc.ZAy(bitmapEd, bitmapEd.getWidth() / 6, bitmapEd.getHeight() / 6);
    }

    public static void ZAy(final com.bytedance.sdk.openadsdk.core.model.hjQ hjq, final String str, final String str2, final Bitmap bitmap, final String str3, final long j) {
        Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.DZJ.3
            @Override // java.lang.Runnable
            public void run() {
                DZJ.JXf(hjq, str, str2, bitmap, str3, j);
            }
        }, 10);
    }

    public static int ZAy(Bitmap bitmap) {
        try {
            ArrayList<Integer> arrayListEd = ed(bitmap);
            if (arrayListEd == null) {
                return -1;
            }
            HashMap map = new HashMap();
            for (Integer num : arrayListEd) {
                if (map.containsKey(num)) {
                    Integer numValueOf = Integer.valueOf(((Integer) map.get(num)).intValue() + 1);
                    map.remove(num);
                    map.put(num, numValueOf);
                } else {
                    map.put(num, 1);
                }
            }
            int iIntValue = 0;
            int i7 = 0;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (i7 < iIntValue2) {
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    i7 = iIntValue2;
                }
            }
            if (iIntValue == 0) {
                return -1;
            }
            return (int) ((i7 / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean ZAy(float f5, float f10, Context context) {
        if (f5 != -1.0f && f10 != -1.0f) {
            if (CjQ == null) {
                CjQ = ViewConfiguration.get(context);
            }
            if (JEb == -1) {
                JEb = CjQ.getScaledTouchSlop();
            }
            if (f5 - f10 > JEb) {
                return true;
            }
        }
        return false;
    }

    public static void ZAy(boolean z3) {
        par = Boolean.valueOf(z3);
    }
}
