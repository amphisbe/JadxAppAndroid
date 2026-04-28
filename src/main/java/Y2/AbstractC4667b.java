package y2;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.adjust.sdk.Constants;
import com.facebook.internal.w;
import com.kuaishou.security.kste.logic.util.RomUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: y2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4667b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f39231a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f39232b = {"huawei"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f39233c = {Constants.REFERRER_API_VIVO};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f39234d = {Constants.REFERRER_API_XIAOMI};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f39235e = {"oppo"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f39236f = {"leeco", "letv"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f39237g = {RomUtils.ROM_360, "qiku"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f39238h = {"zte"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f39239i = {"oneplus"};
    public static final String[] j = {"nubia"};
    public static final String[] k = {"coolpad", "yulong"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f39240l = {"lg", "lge"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f39241m = {"google"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f39242n = {Constants.REFERRER_API_SAMSUNG};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f39243o = {"meizu"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f39244p = {"lenovo"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f39245q = {"smartisan", "deltainno"};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f39246r = {"htc"};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f39247s = {"sony"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f39248t = {"gionee", "amigo"};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f39249u = {"motorola"};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static w f39250v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static ArrayList f39251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Application f39252x;

    public static void a(Resources resources, float f5) {
        DisplayMetrics displayMetrics;
        resources.getDisplayMetrics().xdpi = f5;
        d().getResources().getDisplayMetrics().xdpi = f5;
        ArrayList arrayList = f39251w;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    DisplayMetrics displayMetrics2 = (DisplayMetrics) ((Field) it.next()).get(resources);
                    if (displayMetrics2 != null) {
                        displayMetrics2.xdpi = f5;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return;
        }
        f39251w = new ArrayList();
        Class<?> superclass = resources.getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        while (declaredFields != null && declaredFields.length > 0) {
            for (Field field : declaredFields) {
                if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                    field.setAccessible(true);
                    try {
                        displayMetrics = (DisplayMetrics) field.get(resources);
                    } catch (Exception unused) {
                        displayMetrics = null;
                    }
                    if (displayMetrics != null) {
                        f39251w.add(field);
                        displayMetrics.xdpi = f5;
                    }
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return;
            } else {
                declaredFields = superclass.getDeclaredFields();
            }
        }
    }

    public static String b(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        if (!it.hasNext()) {
            return "Bundle {}";
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Bundle { ");
        while (true) {
            String next = it.next();
            Object obj = bundle.get(next);
            sb2.append(next);
            sb2.append('=');
            if (obj instanceof Bundle) {
                sb2.append(obj == bundle ? "(this Bundle)" : b((Bundle) obj));
            } else {
                sb2.append(g.c(obj));
            }
            if (!it.hasNext()) {
                sb2.append(" }");
                return sb2.toString();
            }
            sb2.append(", ");
        }
    }

    public static void c() {
        for (Activity activity : t.f39290g.c()) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
        System.exit(0);
    }

    public static Application d() {
        Object objInvoke;
        Application application = f39252x;
        if (application != null) {
            return application;
        }
        t.f39290g.getClass();
        Application application2 = null;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objD = t.d();
            if (objD != null && (objInvoke = cls.getMethod("getApplication", null).invoke(objD, null)) != null) {
                application2 = (Application) objInvoke;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        k(application2);
        if (f39252x == null) {
            throw new NullPointerException("reflect failed.");
        }
        Log.i("Utils", f() + " reflect app success.");
        return f39252x;
    }

    public static String e() {
        String packageName = d().getPackageName();
        if (n(packageName)) {
            return "";
        }
        try {
            PackageInfo packageInfo = d().getPackageManager().getPackageInfo(packageName, 0);
            return packageInfo == null ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String f() {
        String strTrim;
        String str;
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str2;
        String str3 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
        } catch (Exception e2) {
            e2.printStackTrace();
            strTrim = "";
        }
        if (!TextUtils.isEmpty(strTrim)) {
            return strTrim;
        }
        try {
            activityManager = (ActivityManager) d().getSystemService("activity");
        } catch (Exception unused) {
        }
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0) {
            str = "";
        } else {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid && (str2 = runningAppProcessInfo.processName) != null) {
                    str = str2;
                    break;
                }
            }
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Application applicationD = d();
            Field field = applicationD.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(applicationD);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            str3 = (String) obj2.getClass().getDeclaredMethod("getProcessName", null).invoke(obj2, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d A[PHI: r0
  0x004d: PHI (r0v10 java.lang.String) = (r0v2 java.lang.String), (r0v4 java.lang.String), (r0v4 java.lang.String) binds: [B:23:0x004b, B:29:0x0071, B:32:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #0 {all -> 0x00b1, blocks: (B:40:0x00a5, B:42:0x00ad), top: B:53:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String g(java.lang.String r6) {
        /*
            java.lang.String r0 = "getprop "
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r2 = ""
            if (r1 != 0) goto L97
            r1 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            java.lang.String r0 = r0.concat(r6)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            java.lang.Process r0 = r3.exec(r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            r0 = 1024(0x400, float:1.435E-42)
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L41
            java.lang.String r0 = r3.readLine()     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L38
            if (r0 == 0) goto L31
            r3.close()     // Catch: java.io.IOException -> L47
            goto L47
        L31:
            r3.close()     // Catch: java.io.IOException -> L46
            goto L46
        L35:
            r6 = move-exception
            r1 = r3
            goto L3b
        L38:
            r1 = r3
            goto L41
        L3a:
            r6 = move-exception
        L3b:
            if (r1 == 0) goto L40
            r1.close()     // Catch: java.io.IOException -> L40
        L40:
            throw r6
        L41:
            if (r1 == 0) goto L46
            r1.close()     // Catch: java.io.IOException -> L46
        L46:
            r0 = r2
        L47:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L4f
        L4d:
            r2 = r0
            goto L97
        L4f:
            java.util.Properties r0 = new java.util.Properties     // Catch: java.lang.Exception -> L6c
            r0.<init>()     // Catch: java.lang.Exception -> L6c
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L6c
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> L6c
            java.io.File r4 = android.os.Environment.getRootDirectory()     // Catch: java.lang.Exception -> L6c
            java.lang.String r5 = "build.prop"
            r3.<init>(r4, r5)     // Catch: java.lang.Exception -> L6c
            r1.<init>(r3)     // Catch: java.lang.Exception -> L6c
            r0.load(r1)     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = r0.getProperty(r6, r2)     // Catch: java.lang.Exception -> L6c
            goto L6d
        L6c:
            r0 = r2
        L6d:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L74
            goto L4d
        L74:
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r1 >= r3) goto L4d
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "android.os.SystemProperties"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L97
            java.lang.String r3 = "get"
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r0}     // Catch: java.lang.Exception -> L97
            java.lang.reflect.Method r0 = r1.getMethod(r3, r0)     // Catch: java.lang.Exception -> L97
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r2}     // Catch: java.lang.Exception -> L97
            java.lang.Object r6 = r0.invoke(r1, r6)     // Catch: java.lang.Exception -> L97
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L97
            r2 = r6
        L97:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r0 = "unknown"
            if (r6 != 0) goto La5
            boolean r6 = r2.equals(r0)
            if (r6 == 0) goto Lb1
        La5:
            java.lang.String r6 = android.os.Build.DISPLAY     // Catch: java.lang.Throwable -> Lb1
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> Lb1
            if (r1 != 0) goto Lb1
            java.lang.String r2 = r6.toLowerCase()     // Catch: java.lang.Throwable -> Lb1
        Lb1:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto Lb8
            return r0
        Lb8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.AbstractC4667b.g(java.lang.String):java.lang.String");
    }

    public static k h() {
        String str = "Utils";
        HashMap map = k.f39278b;
        int i7 = 0;
        while (true) {
            if (i7 >= 5) {
                str = "spUtils";
                break;
            }
            if (!Character.isWhitespace("Utils".charAt(i7))) {
                break;
            }
            i7++;
        }
        HashMap map2 = k.f39278b;
        k kVar = (k) map2.get(str);
        if (kVar == null) {
            synchronized (k.class) {
                try {
                    kVar = (k) map2.get(str);
                    if (kVar == null) {
                        kVar = new k();
                        kVar.f39279a = d().getSharedPreferences(str, 0);
                        map2.put(str, kVar);
                    }
                } finally {
                }
            }
        }
        return kVar;
    }

    public static Activity i() {
        for (Activity activity : t.f39290g.c()) {
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                return activity;
            }
        }
        return null;
    }

    public static void j(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) d().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void k(Application application) {
        Executor executorA;
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f39252x;
        if (application2 != null) {
            if (application2.equals(application)) {
                return;
            }
            Application application3 = f39252x;
            t tVar = t.f39290g;
            tVar.f39292a.clear();
            application3.unregisterActivityLifecycleCallbacks(tVar);
            f39252x = application;
            tVar.getClass();
            application.registerActivityLifecycleCallbacks(tVar);
            return;
        }
        f39252x = application;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = t.f39290g;
        activityLifecycleCallbacks.getClass();
        application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        Runnable runnable = new Runnable[]{new C7.a(8)}[0];
        HashMap map = q.f39288b;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(-2);
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorA = m.a();
                    concurrentHashMap.put(5, executorA);
                    map.put(-2, concurrentHashMap);
                } else {
                    executorA = (ExecutorService) map2.get(5);
                    if (executorA == null) {
                        executorA = m.a();
                        map2.put(5, executorA);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        executorA.execute(runnable);
    }

    public static String l(Intent intent) {
        boolean z3;
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Intent { ");
        String action = intent.getAction();
        boolean z7 = false;
        boolean z10 = true;
        if (action != null) {
            sb2.append("act=");
            sb2.append(action);
            z3 = false;
        } else {
            z3 = true;
        }
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("cat=[");
            for (String str : categories) {
                if (!z10) {
                    sb2.append(',');
                }
                sb2.append(str);
                z10 = false;
            }
            sb2.append("]");
            z3 = false;
        }
        Uri data = intent.getData();
        if (data != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("dat=");
            sb2.append(data);
            z3 = false;
        }
        String type = intent.getType();
        if (type != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("typ=");
            sb2.append(type);
            z3 = false;
        }
        int flags = intent.getFlags();
        if (flags != 0) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("flg=0x");
            sb2.append(Integer.toHexString(flags));
            z3 = false;
        }
        String str2 = intent.getPackage();
        if (str2 != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("pkg=");
            sb2.append(str2);
            z3 = false;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("cmp=");
            sb2.append(component.flattenToShortString());
            z3 = false;
        }
        Rect sourceBounds = intent.getSourceBounds();
        if (sourceBounds != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("bnds=");
            sb2.append(sourceBounds.toShortString());
            z3 = false;
        }
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            if (!z3) {
                sb2.append(' ');
            }
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb2.append("ClipData.Item {}");
            } else {
                sb2.append("ClipData.Item { ");
                String htmlText = itemAt.getHtmlText();
                if (htmlText != null) {
                    AbstractC3879d.v(sb2, "H:", htmlText, "}");
                } else {
                    CharSequence text = itemAt.getText();
                    if (text != null) {
                        sb2.append("T:");
                        sb2.append(text);
                        sb2.append("}");
                    } else {
                        Uri uri = itemAt.getUri();
                        if (uri != null) {
                            sb2.append("U:");
                            sb2.append(uri);
                            sb2.append("}");
                        } else {
                            Intent intent2 = itemAt.getIntent();
                            if (intent2 != null) {
                                sb2.append("I:");
                                sb2.append(l(intent2));
                                sb2.append("}");
                            } else {
                                sb2.append("NULL}");
                            }
                        }
                    }
                }
            }
            z3 = false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (!z3) {
                sb2.append(' ');
            }
            sb2.append("extras={");
            sb2.append(b(extras));
            sb2.append('}');
        } else {
            z7 = z3;
        }
        Intent selector = intent.getSelector();
        if (selector != null) {
            if (!z7) {
                sb2.append(' ');
            }
            sb2.append("sel={");
            sb2.append(selector == intent ? "(this Intent)" : l(selector));
            sb2.append("}");
        }
        sb2.append(" }");
        return sb2.toString();
    }

    public static boolean m(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isWhitespace(str.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String o(int i7, Object obj) {
        ArrayList arrayListA;
        if (obj.getClass().isArray()) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }
        if (obj instanceof Throwable) {
            String str = r.f39289a;
            ArrayList arrayList = new ArrayList();
            for (Throwable cause = (Throwable) obj; cause != null && !arrayList.contains(cause); cause = cause.getCause()) {
                arrayList.add(cause);
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            int i9 = size - 1;
            ArrayList arrayListA2 = r.a((Throwable) arrayList.get(i9));
            while (true) {
                int i10 = size - 1;
                if (i10 < 0) {
                    break;
                }
                if (i10 != 0) {
                    arrayListA = r.a((Throwable) arrayList.get(size - 2));
                    int size2 = arrayListA2.size() - 1;
                    for (int size3 = arrayListA.size() - 1; size2 >= 0 && size3 >= 0; size3--) {
                        if (((String) arrayListA2.get(size2)).equals((String) arrayListA.get(size3))) {
                            arrayListA2.remove(size2);
                        }
                        size2--;
                    }
                } else {
                    arrayListA = arrayListA2;
                }
                if (i10 == i9) {
                    arrayList2.add(((Throwable) arrayList.get(i10)).toString());
                } else {
                    arrayList2.add(" Caused by: " + ((Throwable) arrayList.get(i10)).toString());
                }
                arrayList2.addAll(arrayListA2);
                arrayListA2 = arrayListA;
                size = i10;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                sb2.append(r.f39289a);
            }
            return sb2.toString();
        }
        if (obj instanceof Bundle) {
            return b((Bundle) obj);
        }
        if (obj instanceof Intent) {
            return l((Intent) obj);
        }
        if (i7 != 32) {
            if (i7 != 48) {
                return obj.toString();
            }
            String string = obj.toString();
            try {
                StreamSource streamSource = new StreamSource(new StringReader(string));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + g.f39270b);
            } catch (Exception e2) {
                e2.printStackTrace();
                return string;
            }
        }
        if (!(obj instanceof CharSequence)) {
            try {
                ConcurrentHashMap concurrentHashMap = AbstractC4670e.f39255a;
                com.google.gson.o oVarA = (com.google.gson.o) concurrentHashMap.get("logUtilsGson");
                if (oVarA == null) {
                    com.google.gson.p pVar = new com.google.gson.p();
                    com.google.gson.j jVar = com.google.gson.j.f20645e;
                    Objects.requireNonNull(jVar);
                    pVar.k = jVar;
                    pVar.f20681g = true;
                    oVarA = pVar.a();
                    concurrentHashMap.put("logUtilsGson", oVarA);
                }
                return oVarA.i(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }
        String string2 = obj.toString();
        try {
            int length = string2.length();
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    char cCharAt = string2.charAt(i11);
                    if (cCharAt == '{') {
                        string2 = new JSONObject(string2).toString(4);
                        break;
                    }
                    if (cCharAt == '[') {
                        string2 = new JSONArray(string2).toString(4);
                        break;
                    }
                    if (Character.isWhitespace(cCharAt)) {
                        i11++;
                    }
                }
            }
            return string2;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return string2;
        }
    }

    public static int p(float f5) {
        return (int) (((double) ((f5 * d().getResources().getDisplayMetrics().xdpi) / 72.0f)) + 0.5d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0068 -> B:63:0x00ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void q(java.io.InputStream r4, java.lang.String r5) throws java.lang.Throwable {
        /*
            r0 = 0
            int r1 = y2.AbstractC4669d.f39254a
            boolean r1 = n(r5)
            r2 = 0
            if (r1 == 0) goto Lc
            r1 = r2
            goto L11
        Lc:
            java.io.File r1 = new java.io.File
            r1.<init>(r5)
        L11:
            if (r4 == 0) goto L93
            int r5 = y2.AbstractC4669d.f39254a
            if (r1 != 0) goto L19
        L17:
            r5 = r0
            goto L39
        L19:
            boolean r5 = r1.exists()
            if (r5 == 0) goto L24
            boolean r5 = r1.isFile()
            goto L39
        L24:
            java.io.File r5 = r1.getParentFile()
            boolean r5 = y2.AbstractC4669d.a(r5)
            if (r5 != 0) goto L2f
            goto L17
        L2f:
            boolean r5 = r1.createNewFile()     // Catch: java.io.IOException -> L34
            goto L39
        L34:
            r5 = move-exception
            r5.printStackTrace()
            goto L17
        L39:
            if (r5 != 0) goto L3c
            goto L93
        L3c:
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e
            r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e
            r1 = 524288(0x80000, float:7.34684E-40)
            r5.<init>(r3, r1)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L58
        L4a:
            int r2 = r4.read(r1)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L58
            r3 = -1
            if (r2 == r3) goto L5b
            r5.write(r1, r0, r2)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L58
            goto L4a
        L55:
            r0 = move-exception
            r2 = r5
            goto L80
        L58:
            r0 = move-exception
            r2 = r5
            goto L6f
        L5b:
            r4.close()     // Catch: java.io.IOException -> L5f
            goto L63
        L5f:
            r4 = move-exception
            r4.printStackTrace()
        L63:
            r5.close()     // Catch: java.io.IOException -> L67
            goto Lab
        L67:
            r4 = move-exception
            r4.printStackTrace()
            goto Lab
        L6c:
            r0 = move-exception
            goto L80
        L6e:
            r0 = move-exception
        L6f:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L6c
            r4.close()     // Catch: java.io.IOException -> L76
            goto L7a
        L76:
            r4 = move-exception
            r4.printStackTrace()
        L7a:
            if (r2 == 0) goto Lab
            r2.close()     // Catch: java.io.IOException -> L67
            goto Lab
        L80:
            r4.close()     // Catch: java.io.IOException -> L84
            goto L88
        L84:
            r4 = move-exception
            r4.printStackTrace()
        L88:
            if (r2 == 0) goto L92
            r2.close()     // Catch: java.io.IOException -> L8e
            goto L92
        L8e:
            r4 = move-exception
            r4.printStackTrace()
        L92:
            throw r0
        L93:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "create file <"
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r5 = "> failed."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "FileIOUtils"
            android.util.Log.e(r5, r4)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.AbstractC4667b.q(java.io.InputStream, java.lang.String):void");
    }
}
