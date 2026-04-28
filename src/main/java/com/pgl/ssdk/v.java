package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f30712a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f30713b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f30714c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f30715d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f30716e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f30717f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f30718g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f30719h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f30720i = 0;
    private static volatile long j = -1;

    public static void a(File file, boolean z3) throws Throwable {
        e eVarA;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                try {
                    if (TextUtils.isEmpty(f30712a) && (eVarA = a(file)) != null) {
                        f30712a = a(eVarA.a());
                        f30715d = eVarA.b();
                        if (z3) {
                            a();
                            try {
                                randomAccessFile2.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f30716e)) {
                        f30716e = a(randomAccessFile2);
                    }
                    if (f30719h == 0) {
                        f30719h = randomAccessFile2.length() / 1024;
                    }
                    if (f30720i == 0) {
                        f30720i = b(file);
                    }
                    randomAccessFile2.close();
                } catch (FileNotFoundException unused2) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (IOException unused3) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused5) {
            } catch (IOException unused6) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused7) {
        }
    }

    public static String b() throws Throwable {
        String string;
        String string2;
        String string3;
        String string4;
        int i7;
        long j9;
        long j10;
        if (TextUtils.isEmpty(f30712a) || TextUtils.isEmpty(f30716e) || f30718g == -1) {
            SharedPreferences sharedPreferencesA = x0.a(z.b());
            long j11 = -1;
            if (sharedPreferencesA != null) {
                j11 = sharedPreferencesA.getLong("mt", -1L);
                string2 = sharedPreferencesA.getString("sa", null);
                string3 = sharedPreferencesA.getString("sj", null);
                string4 = sharedPreferencesA.getString("md5", null);
                j9 = sharedPreferencesA.getLong("as", 0L);
                j10 = sharedPreferencesA.getLong("ds", 0L);
                i7 = sharedPreferencesA.getInt("cpc", -1);
                string = sharedPreferencesA.getString("ap", null);
            } else {
                string = null;
                string2 = null;
                string3 = null;
                string4 = null;
                i7 = 0;
                j9 = 0;
                j10 = 0;
            }
            String strC = c();
            if (strC == null) {
                return null;
            }
            File file = new File(strC);
            Object[] objArr = (Object[]) com.pgl.ssdk.ces.a.meta(158, z.b(), strC);
            Integer num = (Integer) objArr[0];
            String str = (String) objArr[1];
            long jLastModified = file.lastModified();
            if (jLastModified != j11 || string2 == null || i7 == -1) {
                j = jLastModified;
                if (str != null) {
                    f30717f = str;
                }
                if (num != null) {
                    f30718g = num.intValue();
                }
                a(file, false);
                a();
            } else {
                f30712a = string2;
                f30715d = string3;
                f30719h = j9;
                f30720i = j10;
                f30716e = string4;
                f30718g = i7;
                f30717f = string;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(f30712a)) {
                jSONObject.put("sign", f30712a);
            }
            if (!TextUtils.isEmpty(f30715d)) {
                jSONObject.put("subject", f30715d);
            }
            if (!TextUtils.isEmpty(f30716e)) {
                jSONObject.put("md5", f30716e);
            }
            if (!TextUtils.isEmpty(f30717f)) {
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, f30717f);
            }
            long j12 = f30719h;
            if (j12 != 0) {
                jSONObject.put("apkSize", j12);
            }
            long j13 = f30720i;
            if (j13 != 0) {
                jSONObject.put("dexSize", j13);
            }
            int i9 = f30718g;
            if (i9 != -1) {
                jSONObject.put(Module.ResponseKey.Code, i9);
            }
            f();
            jSONObject.put("signpm", f30713b);
            if (!TextUtils.isEmpty(f30713b) && !TextUtils.isEmpty(f30712a)) {
                if (!f30713b.equals(f30712a)) {
                    f30714c = true;
                }
                jSONObject.put("rebud", f30714c);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String c() {
        if (z.b() == null) {
            return null;
        }
        String packageCodePath = z.b().getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (file.exists() && file.canRead()) {
            return packageCodePath;
        }
        return null;
    }

    public static void d() throws Throwable {
        if (TextUtils.isEmpty(f30712a)) {
            SharedPreferences sharedPreferencesA = x0.a(z.b());
            String string = null;
            long j9 = -1;
            if (sharedPreferencesA != null) {
                j9 = sharedPreferencesA.getLong("mt", -1L);
                string = sharedPreferencesA.getString("sa", null);
            }
            String strC = c();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            File file = new File(strC);
            long jLastModified = file.lastModified();
            if (jLastModified != j9 || string == null) {
                j = jLastModified;
                a(file, true);
                a();
            } else {
                f30712a = string;
            }
        }
        f();
        if (TextUtils.isEmpty(f30713b) || TextUtils.isEmpty(f30712a) || f30713b.equals(f30712a)) {
            return;
        }
        f30714c = true;
    }

    public static String e() throws Throwable {
        d();
        return f30712a;
    }

    public static String f() {
        if (!TextUtils.isEmpty(f30713b)) {
            return f30713b;
        }
        try {
            String strA = a(z.b().getPackageManager().getPackageInfo(z.b().getPackageName(), 64).signatures[0].toByteArray());
            f30713b = strA;
            return strA;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean g() throws Throwable {
        d();
        return f30714c;
    }

    public static void a() {
        SharedPreferences sharedPreferencesA = x0.a(z.b());
        if (sharedPreferencesA != null) {
            if (!TextUtils.isEmpty(f30712a)) {
                sharedPreferencesA.edit().putString("sa", f30712a).apply();
            }
            if (!TextUtils.isEmpty(f30716e)) {
                sharedPreferencesA.edit().putString("md5", f30716e).apply();
            }
            if (!TextUtils.isEmpty(f30715d)) {
                sharedPreferencesA.edit().putString("sj", f30715d).apply();
            }
            if (f30719h != 0) {
                sharedPreferencesA.edit().putLong("as", f30719h).apply();
            }
            if (f30720i != 0) {
                sharedPreferencesA.edit().putLong("ds", f30720i).apply();
            }
            if (j != -1) {
                sharedPreferencesA.edit().putLong("mt", j).apply();
            }
            if (f30718g != -1) {
                sharedPreferencesA.edit().putInt("cpc", f30718g).apply();
            }
            if (TextUtils.isEmpty(f30717f)) {
                return;
            }
            sharedPreferencesA.edit().putString("ap", f30717f).apply();
        }
    }

    public static String a(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb2 = new StringBuilder();
            for (byte b8 : bArrDigest) {
                sb2.append(Integer.toHexString((b8 & 255) | 256).substring(1, 3).toUpperCase());
                sb2.append(":");
            }
            return sb2.substring(0, sb2.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.pgl.ssdk.e a(java.io.File r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L1e com.pgl.ssdk.g.a -> L25
            java.lang.String r2 = "r"
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> L1e com.pgl.ssdk.g.a -> L25
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            r4 = 0
            com.pgl.ssdk.q r2 = com.pgl.ssdk.r.a(r1, r4, r2)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            com.pgl.ssdk.c$a r3 = com.pgl.ssdk.c.a(r2)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            java.util.List r2 = com.pgl.ssdk.l.a(r2, r3)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            r1.close()     // Catch: java.io.IOException -> L2c
            goto L2c
        L1e:
            r1 = r0
        L1f:
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.io.IOException -> L2b
            goto L2b
        L25:
            r1 = r0
        L26:
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.io.IOException -> L2b
        L2b:
            r2 = r0
        L2c:
            if (r2 == 0) goto L34
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L38
        L34:
            java.util.List r2 = com.pgl.ssdk.k.a(r6)
        L38:
            if (r2 == 0) goto L48
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L48
            r6 = 0
            java.lang.Object r6 = r2.get(r6)
            com.pgl.ssdk.e r6 = (com.pgl.ssdk.e) r6
            return r6
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.v.a(java.io.File):com.pgl.ssdk.e");
    }

    public static long b(File file) throws Throwable {
        String str;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                int i7 = 0;
                int size = 0;
                while (true) {
                    if (i7 == 0) {
                        str = "classes.dex";
                    } else {
                        str = String.format(Locale.getDefault(), "classes%d.dex", Integer.valueOf(i7));
                    }
                    ZipEntry entry = zipFile2.getEntry(str);
                    if (entry == null) {
                        break;
                    }
                    try {
                        size = (int) (((long) size) + entry.getSize());
                        i7++;
                    } catch (ZipException unused) {
                        zipFile = zipFile2;
                        if (zipFile == null) {
                            return 0L;
                        }
                        zipFile.close();
                        return 0L;
                    } catch (IOException unused2) {
                        zipFile = zipFile2;
                        if (zipFile == null) {
                            return 0L;
                        }
                        zipFile.close();
                        return 0L;
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                long j9 = size / 1000;
                try {
                    zipFile2.close();
                } catch (IOException unused4) {
                }
                return j9;
            } catch (ZipException unused5) {
            } catch (IOException unused6) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused7) {
            return 0L;
        }
    }

    public static String a(RandomAccessFile randomAccessFile) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bArr = new byte[1048576];
            while (true) {
                int i7 = randomAccessFile.read(bArr);
                if (i7 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i7);
            }
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            while (string.length() < 32) {
                string = "0".concat(string);
            }
            return string;
        } catch (FileNotFoundException | IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
