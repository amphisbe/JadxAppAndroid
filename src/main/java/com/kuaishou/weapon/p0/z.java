package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set<String> f21673e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Set<String> f21674f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set<String> f21675g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Set<String> f21676h = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21669a = i.a("f118f1f9431de3a626df48d7302911", "0820");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f21670b = i.a("f118f1ef4616f3fc27d1", "0820");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21671c = i.a("f118f1e84f0bf5ba3bd1579c6d35", "0820");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21672d = i.a("fc03e7a44510", "0820");

    public int a() {
        try {
            Set<String> set = this.f21674f;
            if (set == null || set.size() <= 0) {
                return 0;
            }
            return this.f21674f.size();
        } catch (Exception unused) {
            return 0;
        }
    }

    public Set<String> b() {
        try {
            Set<String> set = this.f21675g;
            if (set == null || set.size() <= 0) {
                return null;
            }
            return this.f21675g;
        } catch (Exception unused) {
            return null;
        }
    }

    public Set<String> c() {
        try {
            Set<String> set = this.f21676h;
            if (set == null || set.size() <= 0) {
                return null;
            }
            return this.f21676h;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject d() {
        String str;
        try {
            Set<String> set = this.f21673e;
            if (set == null || set.size() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (String str2 : this.f21673e) {
                if (str2.contains(this.f21669a)) {
                    str = "0";
                } else if (str2.contains(this.f21670b)) {
                    str = "1";
                } else if (str2.contains(this.f21671c)) {
                    str = "2";
                }
                jSONObject.put(str, 1);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public Set e() {
        try {
            HashSet hashSet = new HashSet();
            Set<String> set = this.f21673e;
            if (set == null || set.size() <= 0) {
                return null;
            }
            for (String str : this.f21673e) {
                if (str.endsWith("dex")) {
                    hashSet.add(str);
                }
                if (hashSet.size() > 5) {
                    break;
                }
            }
            if (hashSet.size() > 0) {
                return hashSet;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONArray a(Context context) throws Throwable {
        BufferedReader bufferedReader;
        int iIndexOf;
        Set<String> set;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            hashSet2.add("/system/fr");
            hashSet2.add("/system/em");
            hashSet2.add("/apex/com.");
            hashSet2.add("/data/dalv");
            hashSet2.add("/system/li");
            hashSet2.add("/vendor/li");
            hashSet2.add("/system/ve");
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                return null;
            }
            this.f21673e.clear();
            this.f21674f.clear();
            this.f21675g.clear();
            this.f21676h.clear();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.endsWith(".apk") || line.endsWith(".jar") || line.endsWith(".dex") || line.endsWith(".odex") || line.endsWith(".so")) {
                    if (!line.contains("gson.jar") && !line.contains("volley.jar") && !line.contains("FwkPlugin") && (iIndexOf = line.indexOf(47)) >= 0) {
                        String strSubstring = line.substring(iIndexOf);
                        if (strSubstring.contains(this.f21669a) || strSubstring.contains(this.f21670b) || strSubstring.contains(this.f21671c)) {
                            set = this.f21673e;
                        } else {
                            if (strSubstring.contains(this.f21672d) && !strSubstring.contains("libart.so") && !strSubstring.contains("libart64.so")) {
                                this.f21676h.add(strSubstring);
                            }
                            if (!strSubstring.contains("es/.0/") && !strSubstring.contains("app_DvaPlugin") && !strSubstring.contains("/system_ext/") && (!strSubstring.contains(packageName) || strSubstring.contains("odex_cache") || strSubstring.contains("app_"))) {
                                String strSubstring2 = strSubstring.length() > 10 ? strSubstring.substring(0, 10) : strSubstring;
                                if (!strSubstring.contains("FeatureFramework") && !strSubstring.contains("GmsConfigOverlay") && !strSubstring.contains("/system/app/") && !strSubstring.contains("/system/vendor/lib/") && !strSubstring.contains("/hw_") && !strSubstring.contains("/system/product/lib")) {
                                    if (strSubstring.contains("mokee-") || strSubstring.contains("mokee.")) {
                                        set = this.f21674f;
                                    } else {
                                        if (!strSubstring.contains("lineageos-") && !strSubstring.contains("lineageos.") && !strSubstring.contains("Hook") && !strSubstring.contains("hook")) {
                                            if (strSubstring.contains("posedBridge") || !hashSet2.contains(strSubstring2)) {
                                                hashSet.add(strSubstring);
                                                if (hashSet.size() > 15 || this.f21673e.size() > 10 || this.f21674f.size() > 10 || this.f21675g.size() > 10) {
                                                    break;
                                                }
                                            }
                                        }
                                        set = this.f21675g;
                                    }
                                }
                            }
                        }
                        set.add(strSubstring);
                    }
                }
            }
            if (hashSet.size() > 0) {
                JSONArray jSONArray = new JSONArray((Collection) hashSet);
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                return jSONArray;
            }
        } catch (Exception unused4) {
            if (bufferedReader != null) {
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
        }
        return null;
    }
}
