package x6;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: x6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4595d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f38751a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38752b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38753c;

    public C4595d(int i7) {
        this.f38753c = i7;
    }

    public static String a(int i7, String str) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i7 ? strTrim.substring(0, i7) : strTrim;
    }

    public final synchronized boolean b(String str) {
        String strA = a(this.f38753c, "com.crashlytics.version-control-info");
        if (this.f38751a.size() >= this.f38752b && !this.f38751a.containsKey(strA)) {
            Log.w("FirebaseCrashlytics", "Ignored entry \"com.crashlytics.version-control-info\" when adding custom keys. Maximum allowable: " + this.f38752b, null);
            return false;
        }
        String strA2 = a(this.f38753c, str);
        String str2 = (String) this.f38751a.get(strA);
        if (str2 == null ? strA2 == null : str2.equals(strA2)) {
            return false;
        }
        this.f38751a.put(strA, strA2);
        return true;
    }

    public final synchronized void c(Map map) {
        try {
            int i7 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String strA = a(this.f38753c, str);
                if (this.f38751a.size() < this.f38752b || this.f38751a.containsKey(strA)) {
                    String str2 = (String) entry.getValue();
                    this.f38751a.put(strA, str2 == null ? "" : a(this.f38753c, str2));
                } else {
                    i7++;
                }
            }
            if (i7 > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i7 + " entries when adding custom keys. Maximum allowable: " + this.f38752b, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
