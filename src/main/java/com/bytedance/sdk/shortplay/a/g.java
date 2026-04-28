package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebSettings;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.apm.insight.MonitorCrash;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.TimeZone;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f18868b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f18870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f18871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f18872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile String f18873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static File f18874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static MessageDigest f18875i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f18867a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f18869c = false;

    @Nullable
    public static String a() {
        IAppLogInstance iAppLogInstance = d.f18777a;
        if (iAppLogInstance != null) {
            String did = iAppLogInstance.getDid();
            if (!TextUtils.isEmpty(did)) {
                f18868b = did;
                j.b(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, did);
            }
        }
        if (TextUtils.isEmpty(f18868b)) {
            f18868b = j.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, null);
        }
        return f18868b;
    }

    public static String b() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        if (language.equalsIgnoreCase("zh")) {
            String script = locale.getScript();
            if (TextUtils.isEmpty(script)) {
                String country = locale.getCountry();
                language = language.concat(("TW".equalsIgnoreCase(country) || "HK".equalsIgnoreCase(country) || "MO".equalsIgnoreCase(country)) ? "_hant" : "_hans");
            } else {
                language = AbstractC3879d.n(language, "_", script);
            }
        }
        return language.toLowerCase(Locale.US);
    }

    public static String c() {
        String strA = j.a("gaid", "");
        if (TextUtils.isEmpty(strA) && !f18869c) {
            f18869c = true;
            try {
                strA = AdvertisingIdClient.getAdvertisingIdInfo(l.a()).getId();
                if (!TextUtils.isEmpty(strA)) {
                    j.b("gaid", strA);
                }
            } catch (Throwable unused) {
            }
        }
        return strA;
    }

    public static String d() {
        if (TextUtils.isEmpty(f18870d)) {
            try {
                f18870d = WebSettings.getDefaultUserAgent(l.a());
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(f18870d)) {
                try {
                    f18870d = System.getProperty("http.agent");
                } catch (Throwable unused2) {
                    f18870d = "unknow";
                }
            }
        }
        return f18870d;
    }

    @Nullable
    public static String e() {
        if (TextUtils.isEmpty(f18871e)) {
            try {
                Context contextA = l.a();
                byte[] byteArray = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 64).signatures[0].toByteArray();
                StringBuilder sb2 = new StringBuilder();
                for (byte b8 : MessageDigest.getInstance("SHA1").digest(byteArray)) {
                    sb2.append(Integer.toHexString((b8 & 255) | 256).substring(1, 3));
                }
                f18871e = sb2.toString();
            } catch (Exception unused) {
            }
        }
        return f18871e;
    }

    public static String f() {
        if (TextUtils.isEmpty(f18872f)) {
            try {
                f18872f = l.a().getResources().getConfiguration().locale.getCountry();
            } catch (Throwable th) {
                e.a("getCountry error", th);
            }
        }
        return f18872f;
    }

    public static String g() {
        if (TextUtils.isEmpty(f18873g)) {
            try {
                f18873g = l.a().getPackageManager().getPackageInfo(l.a().getPackageName(), 0).versionName;
            } catch (Throwable th) {
                e.a("getVersionName error", th);
            }
        }
        return f18873g;
    }

    public static String h() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String i() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static String j() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            rawOffset = 12;
        }
        int i7 = -rawOffset;
        return (i7 >= 0 ? "Etc/GMT+" : "Etc/GMT").concat(String.valueOf(i7));
    }

    public static String k() {
        PSSDK.Config configB = l.b();
        return (configB == null || TextUtils.isEmpty(configB.userId)) ? a() : configB.userId;
    }

    @Nullable
    public static File l() {
        File file = f18874h;
        if (file != null) {
            return file;
        }
        Context contextA = l.a();
        if (contextA != null) {
            f18874h = new File(contextA.getCacheDir(), "pssdk");
        }
        return f18874h;
    }

    public static void a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            try {
                file.delete();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    a(file2);
                } else {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
        try {
            file.delete();
        } catch (Throwable unused3) {
        }
    }

    public static String c(String str) {
        try {
            MessageDigest messageDigest = f18875i;
            if (messageDigest == null) {
                f18875i = MessageDigest.getInstance(SameMD5.TAG);
            } else {
                messageDigest.reset();
            }
            f18875i.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = f18875i.digest();
            char[] cArr = new char[bArrDigest.length * 2];
            int i7 = 0;
            for (byte b8 : bArrDigest) {
                int i9 = i7 + 1;
                char[] cArr2 = f18867a;
                cArr[i7] = cArr2[(b8 & 255) >> 4];
                i7 += 2;
                cArr[i9] = cArr2[b8 & 15];
            }
            return new String(cArr, 0, bArrDigest.length * 2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str) || str.equals(f18868b)) {
            return;
        }
        j.b(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, str);
        f18868b = str;
        MonitorCrash monitorCrash = b.f18741d;
        if (monitorCrash != null) {
            monitorCrash.config().setDeviceId(str);
            if (b.f18742e || TextUtils.isEmpty(str)) {
                return;
            }
            b.a(str);
        }
    }

    public static void b(String str) {
        PSSDK.Config configB = l.b();
        if (TextUtils.isEmpty(str) || configB == null || !configB.debug) {
            return;
        }
        boolean zA = n.a();
        int length = str.length();
        int i7 = 1;
        int i9 = length % 3572 == 0 ? length / 3572 : (length / 3572) + 1;
        int i10 = 3572;
        int i11 = 0;
        while (i7 <= i9) {
            if (i10 >= length) {
                e.a(i9 + "-" + i7 + ":" + str.substring(i11));
                return;
            }
            e.a(i9 + "-" + i7 + ":" + str.substring(i11, i10));
            int i12 = i10 + 3572;
            if (!zA && i7 % 20 == 0) {
                SystemClock.sleep(1L);
            }
            i7++;
            i11 = i10;
            i10 = i12;
        }
    }
}
