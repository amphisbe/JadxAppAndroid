package com.bytedance.bdtracker;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.util.HardwareUtils;
import com.bytedance.bdtracker.l0;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class m4 implements q4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f17759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f17760i;
    public static volatile String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u3 f17762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s3 f17763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f17765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1 f17766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<String> f17767g = Collections.singletonList("DeviceParamsProvider");

    public m4(d dVar, Context context, q1 q1Var, s3 s3Var) {
        this.f17765e = dVar;
        this.f17766f = q1Var;
        this.f17764d = q1Var.f17881c.getLocalTest() ? "_local" : "";
        Context applicationContext = context.getApplicationContext();
        this.f17761a = applicationContext;
        l4 l4Var = new l4();
        this.f17763c = s3Var;
        f4 f4Var = new f4(applicationContext, "snssdk_openudid", q1Var.f17881c.getSpName());
        this.f17762b = f4Var;
        f4Var.f17986a = s3Var;
        if (!q1Var.f17881c.getAnonymous()) {
            new Thread(new k4(l4Var)).start();
        }
        a(q1Var.f17881c.getAccount());
    }

    public void a(Account account) {
        s3 s3Var = this.f17763c;
        if (s3Var != null) {
            s3Var.a(account);
        }
    }

    public String b() {
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        j = this.f17762b.c("", "");
        return j;
    }

    public String c() {
        if (!TextUtils.isEmpty(f17759h)) {
            return f17759h;
        }
        q1 q1Var = this.f17766f;
        String secureAndroidId = (!q1Var.f17881c.isAndroidIdEnabled() || q1Var.a("openudid")) ? "" : HardwareUtils.getSecureAndroidId(this.f17761a);
        try {
            if (!l0.b.e(secureAndroidId) || "9774d56d682e549c".equals(secureAndroidId)) {
                SharedPreferences sharedPreferencesA = f4.a(this.f17761a, "snssdk_openudid", 0);
                String string = sharedPreferencesA.getString("openudid", null);
                if (l0.b.e(string)) {
                    this.f17763c.d(string, null);
                    secureAndroidId = string;
                } else {
                    String string2 = new BigInteger(80, new SecureRandom()).toString(16);
                    if (string2.charAt(0) == '-') {
                        string2 = string2.substring(1);
                    }
                    int length = 13 - string2.length();
                    if (length > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        while (length > 0) {
                            sb2.append('F');
                            length--;
                        }
                        sb2.append(string2);
                        string2 = sb2.toString();
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                    editorEdit.putString("openudid", string2);
                    editorEdit.apply();
                    secureAndroidId = string2;
                }
            } else {
                secureAndroidId = this.f17762b.d(null, secureAndroidId);
            }
        } catch (Throwable th) {
            this.f17765e.f17455D.error(this.f17767g, "getOpenUdid failed", th, new Object[0]);
        }
        if (!TextUtils.isEmpty(secureAndroidId)) {
            StringBuilder sbA = a.a(secureAndroidId);
            sbA.append(this.f17764d);
            secureAndroidId = sbA.toString();
        }
        if (!TextUtils.isEmpty(secureAndroidId)) {
            f17759h = secureAndroidId;
        }
        return secureAndroidId;
    }

    public void a(String str) {
        this.f17762b.a(str);
        IAppLogLogger iAppLogLogger = this.f17765e.f17455D;
        List<String> list = this.f17767g;
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("DeviceParamsProvider#clear clearKey=", str, " sDeviceId=");
        sbK.append(j);
        iAppLogLogger.debug(list, sbK.toString(), new Object[0]);
    }

    public void b(String str) {
        if (!l0.b.a(str) || l0.b.a(str, j)) {
            return;
        }
        j = this.f17762b.c(str, j);
    }

    public String a() {
        if (!TextUtils.isEmpty(f17760i)) {
            return f17760i;
        }
        try {
            SharedPreferences sharedPreferencesA = f4.a(this.f17761a, "snssdk_openudid", 0);
            String string = sharedPreferencesA.getString("clientudid", null);
            if (l0.b.e(string)) {
                this.f17763c.b(string, null);
            } else {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                editorEdit.putString("clientudid", string);
                editorEdit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                string = string + this.f17764d;
            }
            f17760i = string;
            return string;
        } catch (Throwable th) {
            this.f17765e.f17455D.error(this.f17767g, "getClientUDID failed", th, new Object[0]);
            return "";
        }
    }
}
