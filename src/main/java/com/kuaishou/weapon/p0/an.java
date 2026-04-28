package com.kuaishou.weapon.p0;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.Camera;
import android.location.Location;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import com.unity3d.services.core.fid.Constants;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21055a = "de.robv.android.xposed.XposedHelpers";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21056b = "de.robv.android.xposed.XposedBridge";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21057c = "com.elderdrivers.riru.edxp.config.EdXpConfigGlobal";

    public int a(Context context, int i7, Set set) {
        String str;
        boolean zA;
        Class cls;
        String str2;
        String str3;
        try {
            if (ClassLoader.getSystemClassLoader() == null) {
                return 0;
            }
            switch (i7) {
                case 13:
                    str = "getDeviceId";
                    zA = a(context, str, set);
                    return zA ? 1 : 0;
                case 14:
                    str = "getSubscriberId";
                    zA = a(context, str, set);
                    return zA ? 1 : 0;
                case 15:
                    str = "getSimSerialNumber";
                    zA = a(context, str, set);
                    return zA ? 1 : 0;
                case 16:
                    cls = Settings.Secure.class;
                    str2 = "getString";
                    zA = a(cls, str2, set);
                    return zA ? 1 : 0;
                case 17:
                    cls = StringBuilder.class;
                    str2 = "toString";
                    zA = a(cls, str2, set);
                    return zA ? 1 : 0;
                case 18:
                    cls = Method.class;
                    str2 = "invoke";
                    zA = a(cls, str2, set);
                    return zA ? 1 : 0;
                case 19:
                    str3 = "getMacAddress";
                    zA = a(WifiInfo.class, str3, set);
                    return zA ? 1 : 0;
                case 20:
                    str3 = "getSSID";
                    zA = a(WifiInfo.class, str3, set);
                    return zA ? 1 : 0;
                case 21:
                    str3 = "getBSSID";
                    zA = a(WifiInfo.class, str3, set);
                    return zA ? 1 : 0;
                default:
                    return 0;
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    public Set<String> b() {
        Set setKeySet;
        try {
            Class<?> clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(f21056b);
            if (clsLoadClass == null) {
                return null;
            }
            Field declaredField = clsLoadClass.getDeclaredField("sHookedMethodCallbacks");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(clsLoadClass);
            if (map == null || (setKeySet = map.keySet()) == null || setKeySet.size() <= 0) {
                return null;
            }
            return a(setKeySet);
        } catch (Exception unused) {
            return null;
        }
    }

    public Set<String> c() {
        Set setKeySet;
        try {
            Class<?> clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(f21055a);
            if (clsLoadClass == null) {
                return null;
            }
            Field declaredField = clsLoadClass.getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(clsLoadClass);
            if (map == null || (setKeySet = map.keySet()) == null || setKeySet.size() <= 0) {
                return null;
            }
            return a(setKeySet);
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", a(TelephonyManager.class, "getDeviceId", new Class[0]) ? 1 : 0);
            jSONObject.put("1", a(TelephonyManager.class, "getSubscriberId", new Class[0]) ? 1 : 0);
            jSONObject.put("2", a(TelephonyManager.class, "getSimSerialNumber", new Class[0]) ? 1 : 0);
            jSONObject.put("3", a(Location.class, "getLatitude", new Class[0]) ? 1 : 0);
            jSONObject.put("4", a(Location.class, "getLongitude", new Class[0]) ? 1 : 0);
            jSONObject.put("5", a(Build.class, "getSerial", new Class[0]) ? 1 : 0);
            jSONObject.put("6", a(WifiInfo.class, "getMacAddress", new Class[0]) ? 1 : 0);
            jSONObject.put("7", a(WifiInfo.class, "getBSSID", new Class[0]) ? 1 : 0);
            jSONObject.put(PerfUtils.ERRORCODE_ID, a(WifiInfo.class, "getRssi", new Class[0]) ? 1 : 0);
            jSONObject.put(PerfUtils.EXCEPTION_DESC_ID, a(Class.class, "forName", String.class) ? 1 : 0);
            jSONObject.put("10", a(ActivityManager.class, "getRunningServices", Integer.TYPE) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean zA = a(MediaRecorder.class, "setOutputFile", String.class);
            if (zA) {
                jSONObject.put("0", zA ? 1 : 0);
            }
            boolean zA2 = a(Camera.class, "takePicture", Camera.ShutterCallback.class, Camera.PictureCallback.class, Camera.PictureCallback.class);
            if (zA2) {
                jSONObject.put("1", zA2 ? 1 : 0);
            }
            boolean zA3 = a(MediaPlayer.class, "setDataSource", Context.class, Uri.class);
            if (zA3) {
                jSONObject.put("2", zA3 ? 1 : 0);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject f() {
        JSONObject jSONObject;
        boolean zA;
        boolean zA2;
        try {
            jSONObject = new JSONObject();
            zA = a(Cipher.class, "doFinal", byte[].class);
            jSONObject.put("0", zA ? 1 : 0);
            boolean zA3 = a(SecureRandom.class, "setSeed", byte[].class);
            jSONObject.put("1", zA3 ? 1 : 0);
            if (zA3) {
                zA = true;
            }
            boolean zA4 = a(MessageDigest.class, "update", byte[].class);
            jSONObject.put("2", zA4 ? 1 : 0);
            if (zA4) {
                zA = true;
            }
            boolean zA5 = a(MessageDigest.class, Constants.GET_INSTANCE, String.class);
            jSONObject.put("3", zA5 ? 1 : 0);
            if (zA5) {
                zA = true;
            }
            boolean zA6 = a(Uri.class, "parse", String.class);
            jSONObject.put("4", zA6 ? 1 : 0);
            if (zA6) {
                zA = true;
            }
            boolean zA7 = a(SQLiteDatabase.class, "execSQL", String.class);
            jSONObject.put("5", zA7 ? 1 : 0);
            if (zA7) {
                zA = true;
            }
            zA2 = a(Activity.class, VideoEventOneOutSync.END_TYPE_FINISH, new Class[0]);
            jSONObject.put("6", zA2 ? 1 : 0);
        } catch (Exception unused) {
        }
        if (zA2 ? true : zA) {
            return jSONObject;
        }
        return null;
    }

    public JSONObject g() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            boolean zA = a(JSONObject.class, "toString", new Class[0]);
            if (zA) {
                jSONObject.put("0", zA ? 1 : 0);
            }
            boolean zA2 = a(TextUtils.class, "isEmpty", CharSequence.class);
            if (zA2) {
                jSONObject.put("1", zA2 ? 1 : 0);
            }
            boolean zA3 = a(JSONArray.class, "toString", new Class[0]);
            if (zA3) {
                jSONObject.put("2", zA3 ? 1 : 0);
            }
            boolean zA4 = a(Cipher.class, "doFinal", byte[].class);
            if (zA4) {
                jSONObject.put("3", zA4 ? 1 : 0);
            }
            boolean zA5 = a(ByteArrayOutputStream.class, "toByteArray", new Class[0]);
            if (zA5) {
                jSONObject.put("4", zA5 ? 1 : 0);
            }
            boolean zA6 = a(FileOutputStream.class, "write", byte[].class);
            if (zA6) {
                jSONObject.put("5", zA6 ? 1 : 0);
            }
            boolean zA7 = a(HttpURLConnection.class, "setRequestProperty", String.class, String.class);
            if (zA7) {
                jSONObject.put("6", zA7 ? 1 : 0);
            }
        } catch (Exception unused) {
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|45|3|(7:43|4|(3:6|(2:13|52)(1:51)|50)(1:47)|39|31|32|(1:34)(1:35))|14|(4:17|(1:56)(2:22|57)|55|15)|39|31|32|(0)(0)|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Set<java.lang.String> a() throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "/proc/"
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r2 = 0
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            r3.<init>()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            r4.append(r0)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            java.lang.String r0 = "/maps"
            r4.append(r0)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L86
        L2c:
            java.lang.String r0 = r4.readLine()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            if (r0 == 0) goto L55
            java.lang.String r5 = ".so"
            boolean r5 = r0.endsWith(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            if (r5 != 0) goto L45
            java.lang.String r5 = ".jar"
            boolean r5 = r0.endsWith(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            if (r5 == 0) goto L2c
            goto L45
        L43:
            r0 = move-exception
            goto L7d
        L45:
            java.lang.String r5 = " "
            int r5 = r0.lastIndexOf(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            int r5 = r5 + 1
            java.lang.String r0 = r0.substring(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            r3.add(r0)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            goto L2c
        L55:
            r4.close()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            java.util.Iterator r0 = r3.iterator()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
        L5c:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            if (r3 == 0) goto L89
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            java.lang.String r5 = "com.saurik.substrate"
            boolean r5 = r3.contains(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            if (r5 == 0) goto L71
            goto L79
        L71:
            java.lang.String r5 = "XposedBridge.jar"
            boolean r5 = r3.contains(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            if (r5 == 0) goto L5c
        L79:
            r1.add(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L87
            goto L5c
        L7d:
            r2 = r4
            goto L80
        L7f:
            r0 = move-exception
        L80:
            if (r2 == 0) goto L85
            r2.close()     // Catch: java.lang.Exception -> L85
        L85:
            throw r0
        L86:
            r4 = r2
        L87:
            if (r4 == 0) goto L8c
        L89:
            r4.close()     // Catch: java.lang.Exception -> L8c
        L8c:
            int r0 = r1.size()
            if (r0 <= 0) goto L93
            return r1
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.an.a():java.util.Set");
    }

    public JSONObject b(Set set) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (ClassLoader.getSystemClassLoader() != null && set.size() > 0) {
                jSONObject.put("0", a(Class.class, "forName", set) ? 1 : 0);
                jSONObject.put("1", a(ClassLoader.class, "loadClass", set) ? 1 : 0);
                jSONObject.put("2", a(Throwable.class, "getStackTrace", set) ? 1 : 0);
                jSONObject.put("3", a(PackageManager.class, c.b("Z2V0SW5zdGFsbGVkUGFja2FnZXM=", 2), set) ? 1 : 0);
                jSONObject.put("4", a(PackageManager.class, c.b("Z2V0SW5zdGFsbGVkQXBwbGljYXRpb25z", 2), set) ? 1 : 0);
                jSONObject.put("5", a(ActivityManager.class, "getRunningServices", set) ? 1 : 0);
                jSONObject.put("6", a(JSONObject.class, "toString", set) ? 1 : 0);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public Set a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object name : set) {
            if (name instanceof String) {
                if (name != null) {
                    String str = (String) name;
                    if (!str.startsWith("android.app.ResourcesManager#") && !str.startsWith("android.view.LayoutInflater#")) {
                    }
                }
                hashSet.add(name);
            } else if (name instanceof Method) {
                name = ((Method) name).getName();
                hashSet.add(name);
            }
        }
        return hashSet;
    }

    private boolean a(Context context, String str, Set set) {
        TelephonyManager telephonyManager;
        try {
            if (set.size() >= 1 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                return a(telephonyManager.getClass(), str, set);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(Class cls, String str, Set set) {
        if (str != null) {
            try {
                if (set.size() <= 0 || !set.toString().contains(str)) {
                    return false;
                }
                return set.toString().contains(cls.getName());
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    public boolean a(Class cls, String str, Class<?>... clsArr) {
        try {
            return a(bf.a((Class<?>) cls, str, clsArr));
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(Method method) {
        return method != null && Modifier.isNative(method.getModifiers());
    }
}
