package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.C1135a;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.AbstractC3930a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import x0.C4584b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f19641a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f19642b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f19643c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f19644d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f19645e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f19646f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f19647g = "NoCarrier";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f19648h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Locale f19649i;

    public static final boolean A(androidx.fragment.app.N context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String input = Build.DEVICE;
        if (input != null) {
            Intrinsics.checkNotNullExpressionValue(input, "DEVICE");
            Intrinsics.checkNotNullParameter(".+_cheets|cheets_.+", "pattern");
            Pattern nativePattern = Pattern.compile(".+_cheets|cheets_.+");
            Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
            Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
            Intrinsics.checkNotNullParameter(input, "input");
            if (nativePattern.matcher(input).matches()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean B() {
        if (Y4.a.b(L.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectP = p();
            if (jSONObjectP == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectP.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                if (length > 0) {
                    int i7 = 0;
                    while (true) {
                        int i9 = i7 + 1;
                        String string = jSONArray.getString(i7);
                        Intrinsics.checkNotNullExpressionValue(string, "options.getString(i)");
                        String lowerCase = string.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (Intrinsics.areEqual(lowerCase, "ldu")) {
                            return true;
                        }
                        if (i9 >= length) {
                            break;
                        }
                        i7 = i9;
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        } catch (Throwable th) {
            Y4.a.a(L.class, th);
            return false;
        }
    }

    public static boolean C(Context context) {
        Method methodV = v("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodV == null) {
            return false;
        }
        Object objY = y(null, methodV, context);
        return (objY instanceof Integer) && Intrinsics.areEqual(objY, (Object) 0);
    }

    public static final boolean D(String str) {
        return str == null || str.length() == 0;
    }

    public static final boolean E(Uri uri) {
        return uri != null && ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme()));
    }

    public static final ArrayList F(JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        if (length > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                arrayList.add(jsonArray.getString(i7));
                if (i9 >= length) {
                    break;
                }
                i7 = i9;
            }
        }
        return arrayList;
    }

    public static final HashMap G(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String string = jSONObject.getString(key);
                Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(key)");
                map.put(key, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final String H(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String string = "";
        if (!map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                }
                string = jSONObject.toString();
            } catch (JSONException unused) {
            }
            Intrinsics.checkNotNullExpressionValue(string, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        }
        return string;
    }

    public static final Bundle I(String str) {
        Bundle bundle = new Bundle();
        if (!D(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object[] array = mb.u.d0(str, new String[]{"&"}, 0, 6).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i7 = 0;
            while (i7 < length) {
                String str2 = strArr[i7];
                i7++;
                Object[] array2 = mb.u.d0(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array2;
                try {
                    if (strArr2.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), URLDecoder.decode(strArr2[1], "UTF-8"));
                    } else if (strArr2.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException unused) {
                    com.facebook.v vVar = com.facebook.v.f19952a;
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void J(Bundle bundle, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (jSONArray instanceof boolean[]) {
            bundle.putBooleanArray("media", (boolean[]) jSONArray);
            return;
        }
        if (jSONArray instanceof double[]) {
            bundle.putDoubleArray("media", (double[]) jSONArray);
            return;
        }
        if (jSONArray instanceof int[]) {
            bundle.putIntArray("media", (int[]) jSONArray);
        } else if (jSONArray instanceof long[]) {
            bundle.putLongArray("media", (long[]) jSONArray);
        } else {
            bundle.putString("media", jSONArray.toString());
        }
    }

    public static final HashMap K(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i7 = parcel.readInt();
        if (i7 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        if (i7 > 0) {
            int i9 = 0;
            do {
                i9++;
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (string != null && string2 != null) {
                    map.put(string, string2);
                }
            } while (i9 < i7);
        }
        return map;
    }

    public static final String L(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = null;
            }
        } catch (Throwable th3) {
            bufferedInputStream = null;
            th = th3;
            inputStreamReader = null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            char[] cArr = new char[2048];
            while (true) {
                int i7 = inputStreamReader.read(cArr);
                if (i7 == -1) {
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");
                    e(bufferedInputStream);
                    e(inputStreamReader);
                    return string;
                }
                sb2.append(cArr, 0, i7);
            }
        } catch (Throwable th4) {
            th = th4;
            e(bufferedInputStream);
            e(inputStreamReader);
            throw th;
        }
    }

    public static final void M(Runnable runnable) {
        try {
            com.facebook.v.c().execute(runnable);
        } catch (Exception unused) {
        }
    }

    public static final void N(JSONObject params, C2996c c2996c, String str, boolean z3, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C3012t c3012t = C3012t.f19738a;
        r rVar = r.ServiceUpdateCompliance;
        if (!C3012t.b(rVar)) {
            params.put("anon_id", str);
        }
        params.put("application_tracking_enabled", !z3);
        com.facebook.v vVar = com.facebook.v.f19952a;
        params.put("advertiser_id_collection_enabled", com.facebook.L.b());
        if (c2996c != null) {
            if (C3012t.b(rVar) && (Build.VERSION.SDK_INT < 31 || !C(context) || !c2996c.f19679e)) {
                params.put("anon_id", str);
            }
            if (c2996c.f19677c != null && (!C3012t.b(rVar) || Build.VERSION.SDK_INT < 31 || !C(context) || !c2996c.f19679e)) {
                params.put("attribution", c2996c.f19677c);
            }
            if (c2996c.a() != null) {
                params.put("advertiser_id", c2996c.a());
                params.put("advertiser_tracking_enabled", !c2996c.f19679e);
            }
            if (!c2996c.f19679e) {
                com.facebook.appevents.t tVar = com.facebook.appevents.t.f19550a;
                String strH = null;
                if (!Y4.a.b(com.facebook.appevents.t.class)) {
                    try {
                        boolean z7 = com.facebook.appevents.t.f19552c.get();
                        com.facebook.appevents.t tVar2 = com.facebook.appevents.t.f19550a;
                        if (!z7) {
                            tVar2.b();
                        }
                        HashMap map = new HashMap();
                        map.putAll(com.facebook.appevents.t.f19553d);
                        map.putAll(tVar2.a());
                        strH = H(map);
                    } catch (Throwable th) {
                        Y4.a.a(com.facebook.appevents.t.class, th);
                    }
                }
                if (strH.length() != 0) {
                    params.put(GearStrategyConsts.EV_USER_DOWNGRADE, strH);
                }
            }
            Object obj = c2996c.f19678d;
            if (obj != null) {
                params.put("installer_package", obj);
            }
        }
    }

    public static final void O(JSONObject params, Context appContext) throws JSONException {
        Locale locale;
        String language;
        int i7;
        Display display;
        String country;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        int i9 = 0;
        if (f19642b == -1 || System.currentTimeMillis() - f19642b >= 1800000) {
            f19642b = System.currentTimeMillis();
            try {
                TimeZone timeZone = TimeZone.getDefault();
                String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
                Intrinsics.checkNotNullExpressionValue(displayName, "tz.getDisplayName(tz.inDaylightTime(Date()), TimeZone.SHORT)");
                f19645e = displayName;
                String id = timeZone.getID();
                Intrinsics.checkNotNullExpressionValue(id, "tz.id");
                f19646f = id;
            } catch (AssertionError | Exception unused) {
            }
            if (Intrinsics.areEqual(f19647g, "NoCarrier")) {
                try {
                    Object systemService = appContext.getSystemService("phone");
                    if (systemService == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
                    }
                    String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                    Intrinsics.checkNotNullExpressionValue(networkOperatorName, "telephonyManager.networkOperatorName");
                    f19647g = networkOperatorName;
                } catch (Exception unused2) {
                }
            }
            try {
                if (Intrinsics.areEqual("mounted", Environment.getExternalStorageState())) {
                    StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f19643c = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
                }
                f19643c = Math.round(f19643c / 1.073741824E9d);
            } catch (Exception unused3) {
            }
            try {
                if (Intrinsics.areEqual("mounted", Environment.getExternalStorageState())) {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f19644d = ((long) statFs2.getAvailableBlocks()) * ((long) statFs2.getBlockSize());
                }
                f19644d = Math.round(f19644d / 1.073741824E9d);
            } catch (Exception unused4) {
            }
        }
        String packageName = appContext.getPackageName();
        int i10 = -1;
        try {
            PackageInfo packageInfo = appContext.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i10 = packageInfo.versionCode;
            f19648h = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused5) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i10);
        jSONArray.put(f19648h);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = appContext.getResources().getConfiguration().locale;
        } catch (Exception unused6) {
            locale = Locale.getDefault();
        }
        f19649i = locale;
        StringBuilder sb2 = new StringBuilder();
        Locale locale2 = f19649i;
        String str = "";
        if (locale2 == null || (language = locale2.getLanguage()) == null) {
            language = "";
        }
        sb2.append(language);
        sb2.append('_');
        Locale locale3 = f19649i;
        if (locale3 != null && (country = locale3.getCountry()) != null) {
            str = country;
        }
        sb2.append(str);
        jSONArray.put(sb2.toString());
        jSONArray.put(f19645e);
        jSONArray.put(f19647g);
        double d9 = 0.0d;
        try {
            Object systemService2 = appContext.getSystemService("display");
            display = null;
            DisplayManager displayManager = systemService2 instanceof DisplayManager ? (DisplayManager) systemService2 : null;
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
        } catch (Exception unused7) {
        }
        if (display != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            int i11 = displayMetrics.widthPixels;
            try {
                i9 = displayMetrics.heightPixels;
                d9 = displayMetrics.density;
            } catch (Exception unused8) {
            }
            i7 = i9;
            i9 = i11;
        } else {
            i7 = 0;
        }
        jSONArray.put(i9);
        jSONArray.put(i7);
        jSONArray.put(new DecimalFormat("#.##").format(d9));
        int i12 = f19641a;
        if (i12 <= 0) {
            try {
                File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new B6.b(6));
                if (fileArrListFiles != null) {
                    f19641a = fileArrListFiles.length;
                }
            } catch (Exception unused9) {
            }
            if (f19641a <= 0) {
                f19641a = Math.max(Runtime.getRuntime().availableProcessors(), 1);
            }
            i12 = f19641a;
        }
        jSONArray.put(i12);
        jSONArray.put(f19643c);
        jSONArray.put(f19644d);
        jSONArray.put(f19646f);
        params.put("extinfo", jSONArray.toString());
    }

    public static final String P(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        return x("SHA-256", bytes);
    }

    public static final void Q(Parcel parcel, Map map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : Intrinsics.areEqual(obj, obj2);
    }

    public static final Uri b(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }

    public static void c(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        Object[] array = mb.u.d0(cookie, new String[]{";"}, 0, 6).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length;
        int i7 = 0;
        while (i7 < length) {
            String str2 = strArr[i7];
            i7++;
            Object[] array2 = mb.u.d0(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr2 = (String[]) array2;
            if (strArr2.length > 0) {
                String str3 = strArr2[0];
                int length2 = str3.length() - 1;
                int i9 = 0;
                boolean z3 = false;
                while (i9 <= length2) {
                    boolean z7 = Intrinsics.compare((int) str3.charAt(!z3 ? i9 : length2), 32) <= 0;
                    if (z3) {
                        if (!z7) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z7) {
                        i9++;
                    } else {
                        z3 = true;
                    }
                }
                cookieManager.setCookie(str, Intrinsics.stringPlus(str3.subSequence(i9, length2 + 1).toString(), "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;"));
            }
        }
        cookieManager.removeExpiredCookie();
    }

    public static final void d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            c(context, "facebook.com");
            c(context, ".facebook.com");
            c(context, "https://facebook.com");
            c(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final void e(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static final String f(String str) {
        return D(str) ? "" : str;
    }

    public static final HashSet g(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        if (length > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                String string = jSONArray.getString(i7);
                Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                hashSet.add(string);
                if (i9 >= length) {
                    break;
                }
                i7 = i9;
            }
        }
        return hashSet;
    }

    public static final ArrayList h(JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jsonArray.length();
            if (length <= 0) {
                return arrayList;
            }
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                String string = jsonArray.getString(i7);
                Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                arrayList.add(string);
                if (i9 >= length) {
                    return arrayList;
                }
                i7 = i9;
            }
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final HashMap i(JSONObject jsonObject) {
        int length;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jsonObject.names();
        if (jSONArrayNames != null && (length = jSONArrayNames.length()) > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                try {
                    String string = jSONArrayNames.getString(i7);
                    Intrinsics.checkNotNullExpressionValue(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = i((JSONObject) value);
                    }
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    map.put(string, value);
                } catch (JSONException unused) {
                }
                if (i9 >= length) {
                    break;
                }
                i7 = i9;
            }
        }
        return map;
    }

    public static final HashMap j(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String strOptString = jsonObject.optString(key);
            if (strOptString != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, strOptString);
            }
        }
        return map;
    }

    public static final int k(InputStream inputStream, FilterOutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[8192];
                int i7 = 0;
                while (true) {
                    int i9 = bufferedInputStream2.read(bArr);
                    if (i9 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, i9);
                    i7 += i9;
                }
                bufferedInputStream2.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                return i7;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void l(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static final String m(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    public static final String n(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            com.facebook.v vVar = com.facebook.v.f19952a;
            AbstractC3003j.l();
            String str = com.facebook.v.f19956e;
            if (str != null) {
                return str;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i7 = applicationInfo.labelRes;
            if (i7 == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i7);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(stringId)");
            }
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final Date o(Bundle bundle, String str, Date dateBase) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dateBase, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (!(obj instanceof Long)) {
            if (obj instanceof String) {
                try {
                    jLongValue = Long.parseLong((String) obj);
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        jLongValue = ((Number) obj).longValue();
        if (jLongValue == 0) {
            return new Date(Long.MAX_VALUE);
        }
        return new Date((jLongValue * 1000) + dateBase.getTime());
    }

    public static final JSONObject p() {
        if (Y4.a.b(L.class)) {
            return null;
        }
        try {
            String string = com.facebook.v.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(L.class, th);
            return null;
        }
    }

    public static final String q() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.facebook.v vVar = com.facebook.v.f19952a;
        return com.applovin.impl.N.m("m.%s", "java.lang.String.format(format, *args)", 1, new Object[]{com.facebook.v.f19966q});
    }

    public static final void r(final K callback, final String accessToken) {
        String str;
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap concurrentHashMap = H.f19633a;
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        JSONObject jSONObject = (JSONObject) H.f19633a.get(accessToken);
        if (jSONObject != null) {
            callback.k(jSONObject);
            return;
        }
        com.facebook.z zVar = new com.facebook.z() { // from class: com.facebook.internal.J
            @Override // com.facebook.z
            public final void a(com.facebook.F response) {
                K callback2 = callback;
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                String key = accessToken;
                Intrinsics.checkNotNullParameter(key, "$accessToken");
                Intrinsics.checkNotNullParameter(response, "response");
                com.facebook.t tVar = response.f19417c;
                if (tVar != null) {
                    callback2.n(tVar.f19950i);
                    return;
                }
                ConcurrentHashMap concurrentHashMap2 = H.f19633a;
                JSONObject value = response.f19418d;
                if (value == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                H.f19633a.put(key, value);
                callback2.k(value);
            }
        };
        com.facebook.G g10 = com.facebook.G.f19420a;
        Bundle bundle = new Bundle();
        Date date = C1135a.f19453l;
        C1135a c1135aU = android.support.v4.media.session.a.u();
        if (c1135aU == null || (str = c1135aU.k) == null) {
            str = "facebook";
        }
        bundle.putString("fields", Intrinsics.areEqual(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name");
        bundle.putString("access_token", accessToken);
        com.facebook.C c5 = new com.facebook.C(null, "me", null, null, new I4.c(2));
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        c5.f19389d = bundle;
        c5.f19393h = g10;
        c5.j(zVar);
        c5.d();
    }

    public static final String s() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.facebook.v vVar = com.facebook.v.f19952a;
        return com.applovin.impl.N.m("m.%s", "java.lang.String.format(format, *args)", 1, new Object[]{com.facebook.v.f19965p});
    }

    public static void t(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C2997d.a() != null) {
            C2997d.a();
            return;
        }
        C2997d c2997d = new C2997d(context);
        if (!Y4.a.b(C2997d.class)) {
            try {
                if (!Y4.a.b(c2997d)) {
                    try {
                        C4584b c4584bA = C4584b.a((Context) c2997d.f19682b);
                        Intrinsics.checkNotNullExpressionValue(c4584bA, "getInstance(applicationContext)");
                        c4584bA.b(c2997d, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        Y4.a.a(c2997d, th);
                    }
                }
            } catch (Throwable th2) {
                Y4.a.a(C2997d.class, th2);
            }
        }
        if (!Y4.a.b(C2997d.class)) {
            try {
                C2997d.f19680c = c2997d;
            } catch (Throwable th3) {
                Y4.a.a(C2997d.class, th3);
            }
        }
        C2997d.a();
    }

    public static final Method u(Class clazz, String methodName, Class... parameterTypes) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method v(String className, String methodName, Class... parameterTypes) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            Class<?> clazz = Class.forName(className);
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            return u(clazz, methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Object w(JSONObject jsonObject, String str, String str2) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Object objOpt = jsonObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new com.facebook.p("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(str2, objOpt);
        return jSONObject;
    }

    public static String x(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            Intrinsics.checkNotNullExpressionValue(hash, "hash");
            hash.update(bArr);
            byte[] digest = hash.digest();
            StringBuilder sb2 = new StringBuilder();
            Intrinsics.checkNotNullExpressionValue(digest, "digest");
            int length = digest.length;
            int i7 = 0;
            while (i7 < length) {
                byte b8 = digest[i7];
                i7++;
                sb2.append(Integer.toHexString((b8 >> 4) & 15));
                sb2.append(Integer.toHexString(b8 & 15));
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            return string;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final Object y(Object obj, Method method, Object... args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean z() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{com.facebook.v.b()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextA = com.facebook.v.a();
            PackageManager packageManager = contextA.getPackageManager();
            String packageName = contextA.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
