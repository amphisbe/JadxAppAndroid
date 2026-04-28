package com.bytedance.bdtracker;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.bytedance.applog.IEventObserver;
import com.bytedance.applog.IPresetEventObserver;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements IPresetEventObserver, IEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IEventObserver f17742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IPresetEventObserver f17743b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f17744a;

        public static Activity a(Context context) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            do {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper instanceof Activity) {
                    return (Activity) contextWrapper;
                }
                context = contextWrapper.getBaseContext();
            } while (context instanceof ContextWrapper);
            return null;
        }

        public static Class<?> b(String str) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        public static synchronized String c() {
            return UUID.randomUUID().toString().replace("-", "").toLowerCase() + System.currentTimeMillis();
        }

        public static List d() {
            return K9.w.f4882a;
        }

        public static boolean e(View view) {
            boolean zD = d(view);
            if (!zD) {
                return zD;
            }
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (!(parent instanceof View)) {
                    return zD;
                }
                if (!d((View) parent)) {
                    break;
                }
            }
            return false;
        }

        public static l0 a(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
            return new l0(iEventObserver, iPresetEventObserver, null);
        }

        public static String b(View view) {
            if (view == null) {
                return null;
            }
            return c(view) + "$$" + view.hashCode();
        }

        public static boolean c(String str) {
            return !d(str);
        }

        public static boolean d(View view) {
            if (view == null) {
                return false;
            }
            if (d5.a(view)) {
                return true;
            }
            if (view.getWidth() <= 0 || view.getHeight() <= 0 || view.getAlpha() <= 0.0f || !view.getLocalVisibleRect(new Rect())) {
                return false;
            }
            return !(view.getVisibility() == 0 || view.getAnimation() == null || !view.getAnimation().getFillAfter()) || view.getVisibility() == 0;
        }

        public static boolean e(String str) {
            int length = str != null ? str.length() : 0;
            if (length < 13 || length > 128) {
                return false;
            }
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = str.charAt(i7);
                if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && ((cCharAt < 'A' || cCharAt > 'F') && cCharAt != '-'))) {
                    return false;
                }
            }
            return true;
        }

        public static Class<?> a(String... strArr) {
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    Class<?> clsB = b(str);
                    if (clsB != null) {
                        return clsB;
                    }
                }
            }
            return null;
        }

        public static JSONObject b(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject == null) {
                return jSONObject2;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e2) {
                    LoggerImpl.global().error(Collections.singletonList("JsonUtils"), "Merge json interrupted.", e2, new Object[0]);
                }
            }
            return jSONObject2;
        }

        public static String c(View view) {
            if (view == null) {
                return "";
            }
            if (view instanceof CheckBox) {
                return "CheckBox";
            }
            if (view instanceof RadioButton) {
                return "RadioButton";
            }
            if (view instanceof ToggleButton) {
                return "ToggleButton";
            }
            if (view instanceof CompoundButton) {
                return a((Object) view, "android.widget.Switch") ? "Switch" : a((Object) view, "android.support.v7.widget.SwitchCompat", "androidx.appcompat.widget.SwitchCompat") ? "SwitchCompat" : "";
            }
            if (view instanceof Button) {
                return "Button";
            }
            if (view instanceof CheckedTextView) {
                return "CheckedTextView";
            }
            if (view instanceof TextView) {
                return "TextView";
            }
            if (view instanceof ImageView) {
                return "ImageView";
            }
            if (view instanceof RatingBar) {
                return "RatingBar";
            }
            if (view instanceof SeekBar) {
                return "SeekBar";
            }
            if (view instanceof Spinner) {
                return "Spinner";
            }
            try {
                Class<?> clsA = a("android.support.design.widget.TabLayout$TabView", "com.google.android.material.tabs.TabLayout$TabView");
                if (clsA != null) {
                    if (clsA.isAssignableFrom(view.getClass())) {
                        return "TabLayout";
                    }
                }
            } catch (Throwable th) {
                LoggerImpl.global().error(Collections.singletonList("WidgetUtils"), "Check isTabView failed", th, new Object[0]);
            }
            if (a((Object) view, "android.support.design.widget.NavigationView", "com.google.android.material.navigation.NavigationView")) {
                return "NavigationView";
            }
            if (view instanceof ViewGroup) {
                if (a((Object) view, "android.support.v7.widget.CardView", "androidx.cardview.widget.CardView")) {
                    return "CardView";
                }
                if (a((Object) view, "android.support.design.widget.NavigationView", "com.google.android.material.navigation.NavigationView")) {
                    return "NavigationView";
                }
            }
            try {
                return view.getClass().getCanonicalName();
            } catch (Throwable th2) {
                LoggerImpl.global().error(Collections.singletonList("WidgetUtils"), "getCanonicalName failed", th2, new Object[0]);
                return "";
            }
        }

        public static boolean d(String str) {
            return str != null && str.length() > 0;
        }

        public static String a(Object obj) {
            return obj != null ? obj.toString() : "";
        }

        public static boolean b(Object obj, Object obj2) {
            return obj == obj2 || (obj != null && obj.equals(obj2));
        }

        public static String a(boolean z3) {
            return z3 ? "yes" : "no";
        }

        public static String b() {
            BufferedReader bufferedReader;
            StringBuilder sb2;
            String str = f17744a;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String string = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
                try {
                    sb2 = new StringBuilder();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                bufferedReader = null;
            }
            while (true) {
                int i7 = bufferedReader.read();
                if (i7 <= 0) {
                    break;
                }
                sb2.append((char) i7);
                a((Closeable) bufferedReader);
                f17744a = string;
                IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
                StringBuilder sbA = com.bytedance.bdtracker.a.a("getProcessName: ");
                sbA.append(f17744a);
                iAppLogLoggerGlobal.debug(sbA.toString(), new Object[0]);
                return f17744a;
            }
            string = sb2.toString();
            a((Closeable) bufferedReader);
            f17744a = string;
            IAppLogLogger iAppLogLoggerGlobal2 = LoggerImpl.global();
            StringBuilder sbA2 = com.bytedance.bdtracker.a.a("getProcessName: ");
            sbA2.append(f17744a);
            iAppLogLoggerGlobal2.debug(sbA2.toString(), new Object[0]);
            return f17744a;
        }

        public static List a() {
            return K9.p.f0("metrics_category", "metrics_name");
        }

        public static JSONObject a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            a(jSONObject2, jSONObject);
            try {
                String strA = g5.a(jSONObject2.optJSONObject("oaid"));
                if (TextUtils.isEmpty(strA)) {
                    return jSONObject2;
                }
                jSONObject2.put("oaid", strA);
                return jSONObject2;
            } catch (Throwable th) {
                LoggerImpl.global().error("transferHeaderOaid error", th, new Object[0]);
                return jSONObject2;
            }
        }

        public static final void b(View setViewExposureVisible, boolean z3) {
            Intrinsics.checkParameterIsNotNull(setViewExposureVisible, "$this$setViewExposureVisible");
            int i7 = z3 ? -65536 : -256;
            if (setViewExposureVisible instanceof ImageView) {
                ImageView imageView = (ImageView) setViewExposureVisible;
                if (imageView.getDrawable() instanceof p0) {
                    Drawable drawable = imageView.getDrawable();
                    if (drawable != null) {
                        ((p0) drawable).f17864b.setColor(i7);
                    } else {
                        throw new J9.p("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
                    }
                }
            }
            if (setViewExposureVisible.getBackground() instanceof p0) {
                Drawable background = setViewExposureVisible.getBackground();
                if (background != null) {
                    ((p0) background).f17864b.setColor(i7);
                } else {
                    throw new J9.p("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
                }
            }
            setViewExposureVisible.invalidate();
        }

        public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject2 != null) {
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                } catch (Throwable th) {
                    LoggerImpl.global().error("copy json error", th, new Object[0]);
                }
            }
            return jSONObject;
        }

        public static void a(Cursor cursor) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th) {
                    LoggerImpl.global().error("closeSafely error", th, new Object[0]);
                }
            }
        }

        public static void a(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Throwable th) {
                    LoggerImpl.global().error("endDbTransactionSafely error", th, new Object[0]);
                }
            }
        }

        public static void a(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    LoggerImpl.global().error("closeSafely error", th, new Object[0]);
                }
            }
        }

        public static boolean a(Object obj, Object obj2) {
            return (obj != null || obj2 == null) && (obj == null || obj2 != null);
        }

        public static boolean a(Object obj, String str) {
            return a(obj == null, str);
        }

        public static boolean a(Object obj, String... strArr) {
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    Class<?> clsB = b(str);
                    if (clsB != null && clsB.isInstance(obj)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public static boolean a(String str) {
            boolean z3 = false;
            if (TextUtils.isEmpty(str) || "unknown".equalsIgnoreCase(str) || "Null".equalsIgnoreCase(str)) {
                return false;
            }
            int i7 = 0;
            while (true) {
                if (i7 >= str.length()) {
                    z3 = true;
                    break;
                }
                if (str.charAt(i7) != '0') {
                    break;
                }
                i7++;
            }
            return !z3;
        }

        public static boolean a(String str, String str2) {
            return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || (str != null && str.equals(str2));
        }

        public static boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
            if (!a((Object) jSONObject, (Object) jSONObject2)) {
                return false;
            }
            if (jSONObject != null && jSONObject.length() != jSONObject2.length()) {
                return false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            boolean zA = true;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                zA = a(jSONObject.get(next), jSONObject2.get(next), next);
                if (!zA) {
                    break;
                }
            }
            return zA;
        }

        public static boolean a(JSONObject jSONObject, Class<?>[] clsArr, Class<?>[] clsArr2) throws JSONException {
            if (jSONObject == null) {
                return false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                Object obj = jSONObject.get(itKeys.next());
                if (obj == null) {
                    return false;
                }
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        Object obj2 = jSONArray.get(i7);
                        if (clsArr2 != null && !a(clsArr2, obj2.getClass())) {
                            return false;
                        }
                    }
                } else if (clsArr != null && !a(clsArr, obj.getClass())) {
                    return false;
                }
            }
            return true;
        }

        public static <T> boolean a(T[] tArr, T t10) {
            for (T t11 : tArr) {
                if (t11 == t10) {
                    return true;
                }
            }
            return false;
        }

        public static boolean a(Object obj, Object obj2, String str) throws JSONException {
            if (!a(obj, obj2)) {
                return false;
            }
            if (obj instanceof JSONObject) {
                return a((JSONObject) obj, (JSONObject) obj2, str);
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (!a(jSONArray, jSONArray2)) {
                    return false;
                }
                HashMap map = new HashMap();
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    Object obj3 = jSONArray.get(i7);
                    map.put(obj3, (!map.containsKey(obj3) || map.get(obj3) == null) ? 1 : Integer.valueOf(((Integer) map.get(obj3)).intValue() + 1));
                }
                HashMap map2 = new HashMap();
                for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                    Object obj4 = jSONArray2.get(i9);
                    map2.put(obj4, (!map2.containsKey(obj4) || map2.get(obj4) == null) ? 1 : Integer.valueOf(((Integer) map2.get(obj4)).intValue() + 1));
                }
                if (map.size() != map2.size()) {
                    return false;
                }
                for (Map.Entry entry : map.entrySet()) {
                    if (!((Integer) entry.getValue()).equals((Integer) map2.get(entry.getKey()))) {
                        return false;
                    }
                }
                return true;
            }
            if (obj.getClass() != obj2.getClass()) {
                return false;
            }
            String string = obj.toString();
            String string2 = obj2.toString();
            return a((Object) string, (Object) string2) && string.equals(string2);
        }

        public static final void a(View disableViewExposureDebugMode) {
            Intrinsics.checkParameterIsNotNull(disableViewExposureDebugMode, "$this$disableViewExposureDebugMode");
            if (disableViewExposureDebugMode instanceof ImageView) {
                ImageView imageView = (ImageView) disableViewExposureDebugMode;
                if (imageView.getDrawable() instanceof p0) {
                    Drawable drawable = imageView.getDrawable();
                    if (drawable != null) {
                        imageView.setImageDrawable(((p0) drawable).f17878a);
                    } else {
                        throw new J9.p("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
                    }
                }
            }
            if (disableViewExposureDebugMode.getBackground() instanceof p0) {
                Drawable background = disableViewExposureDebugMode.getBackground();
                if (background != null) {
                    disableViewExposureDebugMode.setBackground(((p0) background).f17878a);
                    return;
                }
                throw new J9.p("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
            }
        }

        public static boolean a(boolean z3, String str) {
            if (!z3) {
                return false;
            }
            LoggerImpl.global().ast("[Assert failed] {}", null, str);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x01df  */
        /* JADX WARN: Removed duplicated region for block: B:108:0x01e8  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0318  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0428  */
        /* JADX WARN: Removed duplicated region for block: B:183:0x04a0  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x04ad  */
        /* JADX WARN: Removed duplicated region for block: B:207:0x0518  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00d5 A[PHI: r9
  0x00d5: PHI (r9v6 java.lang.String) = (r9v5 java.lang.String), (r9v5 java.lang.String), (r9v26 java.lang.String) binds: [B:42:0x00a4, B:44:0x00ac, B:46:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static com.bytedance.bdtracker.v3 a(android.view.View r35, boolean r36) {
            /*
                Method dump skipped, instruction units count: 1364
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.l0.b.a(android.view.View, boolean):com.bytedance.bdtracker.v3");
        }

        public static void a(b3 b3Var, JSONObject params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            Intrinsics.checkParameterIsNotNull(params, "params");
        }
    }

    public /* synthetic */ l0(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver, a aVar) {
        this.f17742a = iEventObserver;
        this.f17743b = iPresetEventObserver;
    }

    @Override // com.bytedance.applog.IEventObserver
    public void onEvent(String str, String str2, String str3, long j, long j9, String str4) {
        IEventObserver iEventObserver = this.f17742a;
        if (iEventObserver == null) {
            return;
        }
        iEventObserver.onEvent(str, str2, str3, j, j9, str4);
    }

    @Override // com.bytedance.applog.IEventObserver
    public void onEventV3(String str, JSONObject jSONObject) {
        IEventObserver iEventObserver = this.f17742a;
        if (iEventObserver == null) {
            return;
        }
        iEventObserver.onEventV3(str, jSONObject);
    }

    @Override // com.bytedance.applog.IPresetEventObserver
    public void onLaunch(JSONObject jSONObject) {
        IPresetEventObserver iPresetEventObserver = this.f17743b;
        if (iPresetEventObserver == null) {
            return;
        }
        iPresetEventObserver.onLaunch(jSONObject);
    }

    @Override // com.bytedance.applog.IPresetEventObserver
    public void onPageEnter(JSONObject jSONObject) {
        IPresetEventObserver iPresetEventObserver = this.f17743b;
        if (iPresetEventObserver == null) {
            return;
        }
        iPresetEventObserver.onPageEnter(jSONObject);
    }

    @Override // com.bytedance.applog.IPresetEventObserver
    public void onPageLeave(JSONObject jSONObject) {
        IPresetEventObserver iPresetEventObserver = this.f17743b;
        if (iPresetEventObserver == null) {
            return;
        }
        iPresetEventObserver.onPageLeave(jSONObject);
    }
}
