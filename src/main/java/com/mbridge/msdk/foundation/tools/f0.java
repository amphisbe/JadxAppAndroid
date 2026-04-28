package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.broadcast.NetWorkChangeReceiver;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f25896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.setting.j f25897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f25898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BroadcastReceiver f25899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IntentFilter f25900e;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f0 f25901a = new f0();
    }

    public static f0 a() {
        return b.f25901a;
    }

    public String b() {
        try {
            if (this.f25896a == null) {
                this.f25896a = new JSONObject();
            }
            if (this.f25896a.length() < 2) {
                try {
                    this.f25896a.put("KEY_INFO", (String) c.a(com.mbridge.msdk.foundation.controller.c.m().d(), "KEY_INFO", ""));
                } catch (Exception e2) {
                    p0.b("NetAddressManager", e2.getMessage());
                }
                try {
                    this.f25896a.put("KEY_TIME", ((Long) c.a(com.mbridge.msdk.foundation.controller.c.m().d(), "KEY_TIME", 0L)).longValue());
                } catch (Exception e10) {
                    p0.b("NetAddressManager", e10.getMessage());
                }
            }
            String strOptString = this.f25896a.optString("KEY_INFO");
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
            return System.currentTimeMillis() - this.f25896a.optLong("KEY_TIME") > (gVarB != null ? gVarB.R() : 3600L) * 1000 ? "" : strOptString;
        } catch (Exception e11) {
            p0.b("NetAddressManager", e11.getMessage());
            return "";
        }
    }

    public void c() {
        Context contextD;
        try {
            if (com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b()).S() != 1 || (contextD = com.mbridge.msdk.foundation.controller.c.m().d()) == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            this.f25900e = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            contextD.registerReceiver(this.f25899d, this.f25900e);
        } catch (Exception e2) {
            p0.b("NetAddressManager", e2.getMessage());
        }
    }

    public void d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f25898c > 3000) {
            if (this.f25897b == null) {
                this.f25897b = new com.mbridge.msdk.setting.j();
            }
            this.f25897b.c(com.mbridge.msdk.foundation.controller.c.m().d(), com.mbridge.msdk.foundation.controller.c.m().b(), com.mbridge.msdk.foundation.controller.c.m().c());
            this.f25898c = jCurrentTimeMillis;
        }
    }

    public void e() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (contextD != null) {
            try {
                contextD.unregisterReceiver(this.f25899d);
            } catch (Exception e2) {
                p0.b("NetAddressManager", e2.getMessage());
            }
        }
    }

    private f0() {
        this.f25896a = new JSONObject();
        this.f25899d = new NetWorkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.f25900e = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public void a(String str) {
        if (this.f25896a == null) {
            this.f25896a = new JSONObject();
        }
        try {
            if (!this.f25896a.optString("KEY_INFO", "").equals(str)) {
                this.f25896a.put("KEY_INFO", str);
                c.b(com.mbridge.msdk.foundation.controller.c.m().d(), "KEY_INFO", str);
            }
        } catch (Exception e2) {
            p0.b("NetAddressManager", e2.getMessage());
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f25896a.put("KEY_TIME", jCurrentTimeMillis);
            c.b(com.mbridge.msdk.foundation.controller.c.m().d(), "KEY_TIME", Long.valueOf(jCurrentTimeMillis));
        } catch (Exception e10) {
            p0.b("NetAddressManager", e10.getMessage());
        }
    }
}
