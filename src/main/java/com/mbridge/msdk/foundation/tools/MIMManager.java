package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.net.URLEncoder;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class MIMManager {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f25812i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f25813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f25815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f25816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f25817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CampaignEx f25818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile g f25819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile MiOverseaMiniCardBroadcasterReceiver f25820h;

    public static class MiOverseaMiniCardBroadcasterReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN=").equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                int intExtra = intent.getIntExtra("errorCode", 0);
                int intExtra2 = intExtra < 0 ? intent.getIntExtra("reason", 0) : -1;
                p0.b("MIMManager", stringExtra + " " + intExtra + " " + intExtra2);
                if (intExtra == 1 || intExtra == 2 || intExtra == 3 || intExtra == 4 || intExtra == 7) {
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("key", URLEncoder.encode("m_mini_card", "utf-8"));
                        CampaignEx campaignExA = MIMManager.b().a(stringExtra);
                        if (campaignExA != null) {
                            eVar.a("rid", campaignExA.getRequestId());
                            eVar.a("rid_n", campaignExA.getRequestIdNotice());
                            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, campaignExA.getCampaignUnitId());
                            eVar.a("u_stid", com.mbridge.msdk.foundation.controller.a.f25129r.get(campaignExA.getCampaignUnitId()));
                            cVar.a(campaignExA);
                        }
                        eVar.a(NotificationCompat.CATEGORY_EVENT, String.valueOf(intExtra));
                        eVar.a("pkg_name", stringExtra);
                        if (intExtra2 != -1) {
                            eVar.a("reasonCode", String.valueOf(intExtra2));
                        }
                        cVar.a("m_mini_card", eVar);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mini_card", cVar);
                    } catch (Exception e2) {
                        p0.b("MIMManager", e2.getMessage());
                    }
                }
            }
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25821a;

        public a(Context context) {
            this.f25821a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MIMManager.this.f25813a.compareAndSet(false, true)) {
                try {
                    MIMManager mIMManager = MIMManager.this;
                    mIMManager.f25817e = mIMManager.a();
                } catch (Exception e2) {
                    p0.a("MIMManager", e2.getMessage());
                }
                if (MIMManager.this.f25817e == null || !MIMManager.this.f25817e.booleanValue() || this.f25821a == null) {
                    return;
                }
                try {
                    MIMManager.this.f25819g = new g(null);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                    intentFilter.addAction(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                    intentFilter.addAction(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                    this.f25821a.registerReceiver(MIMManager.this.f25819g, intentFilter);
                } catch (Exception e10) {
                    p0.a("MIMManager", e10.getMessage());
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f25824b;

        public b(Context context, CampaignEx campaignEx) {
            this.f25823a = context;
            this.f25824b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MIMManager.this.e(this.f25823a, this.f25824b);
            } catch (Exception e2) {
                p0.b("MIMManager", e2.getMessage());
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f25827b;

        public c(Context context, CampaignEx campaignEx) {
            this.f25826a = context;
            this.f25827b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MIMManager.this.d(this.f25826a, this.f25827b);
            } catch (Exception e2) {
                p0.b("MIMManager", e2.getMessage());
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f25830b;

        public d(Context context, CampaignEx campaignEx) {
            this.f25829a = context;
            this.f25830b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    MIMManager.this.f(this.f25829a, this.f25830b);
                } catch (Exception e2) {
                    p0.b("MIMManager", e2.getMessage());
                    if (MIMManager.this.f25815c != null && MIMManager.this.f25815c.contains(this.f25830b)) {
                    }
                }
                if (MIMManager.this.f25815c != null && MIMManager.this.f25815c.contains(this.f25830b)) {
                    MIMManager.this.f25815c.remove(this.f25830b);
                }
            } catch (Throwable th) {
                if (MIMManager.this.f25815c != null && MIMManager.this.f25815c.contains(this.f25830b)) {
                    MIMManager.this.f25815c.remove(this.f25830b);
                }
                throw th;
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f25834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25835d;

        public e(Context context, String str, CampaignEx campaignEx, int i7) {
            this.f25832a = context;
            this.f25833b = str;
            this.f25834c = campaignEx;
            this.f25835d = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f25832a == null || TextUtils.isEmpty(this.f25833b) || this.f25834c == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000100");
                jSONObject.put("network_type", l0.s(this.f25832a));
                jSONObject.put("rid", this.f25834c.getRequestId());
                jSONObject.put("rid_n", this.f25834c.getRequestIdNotice());
                if (!TextUtils.isEmpty(this.f25834c.getCampaignUnitId())) {
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f25834c.getCampaignUnitId());
                    String str = com.mbridge.msdk.foundation.controller.a.f25129r.get(this.f25834c.getCampaignUnitId());
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("u_stid", str);
                }
                jSONObject.put(BidResponsedEx.KEY_CID, this.f25834c.getId());
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, this.f25833b);
                jSONObject.put(Module.ResponseKey.Code, this.f25835d);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
            } catch (Throwable th) {
                p0.b("MIMManager", th.getMessage());
            }
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final MIMManager f25837a = new MIMManager(null);
    }

    public static class g extends BroadcastReceiver {
        private g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CampaignEx campaignExA;
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || action.equals(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN=")) || action.equals(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN=")) || !action.equals(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"))) {
                return;
            }
            try {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    return;
                }
                int i7 = extras.getInt("statusCode", -1);
                String string = extras.getString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "");
                if (i7 == -1 || TextUtils.isEmpty(string) || (campaignExA = MIMManager.b().a(string)) == null) {
                    return;
                }
                MIMManager.b().a(context, campaignExA, i7);
                MIMManager.b().a(context, "dm_page_status", i7, MIMManager.b().c());
            } catch (Exception e2) {
                p0.b("MIMManager", e2.getMessage());
            }
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    public /* synthetic */ MIMManager(a aVar) {
        this();
    }

    public void f() {
        this.f25814b++;
    }

    public void g() {
        int i7 = this.f25814b - 1;
        this.f25814b = i7;
        if (i7 <= 0) {
            a(this.f25816d);
        }
    }

    public void h() {
        try {
            if (this.f25820h == null) {
                this.f25820h = new MiOverseaMiniCardBroadcasterReceiver();
            }
            IntentFilter intentFilter = new IntentFilter(j0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN="));
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            if (contextD != null) {
                contextD.registerReceiver(this.f25820h, intentFilter);
            }
        } catch (Exception e2) {
            p0.a("MIMManager", e2.getMessage());
        }
    }

    public void i() {
        try {
            if (this.f25820h != null) {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                if (contextD != null) {
                    contextD.unregisterReceiver(this.f25820h);
                }
                this.f25818f = null;
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f25815c;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                }
                this.f25815c = null;
                this.f25820h = null;
            }
        } catch (Exception e2) {
            p0.a("MIMManager", e2.getMessage());
        }
    }

    private MIMManager() {
        this.f25814b = 0;
        this.f25815c = new CopyOnWriteArrayList<>();
        this.f25813a = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context, CampaignEx campaignEx) {
        String[] strArrW;
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.entity.j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                if (nativeVideoTracking == null || (strArrW = nativeVideoTracking.w()) == null) {
                    return;
                }
                for (String str : strArrW) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), str, false, false);
                }
            } catch (Exception e2) {
                p0.b("MIMManager", e2.getMessage());
            }
        }
    }

    public String d() {
        try {
            if (f25812i == null) {
                return "";
            }
            return "[" + f25812i + "]";
        } catch (Exception unused) {
            return "";
        }
    }

    public Boolean e() {
        return this.f25817e;
    }

    public static MIMManager b() {
        return f.f25837a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context, CampaignEx campaignEx) {
        String[] strArrU;
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.entity.j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                if (nativeVideoTracking == null || (strArrU = nativeVideoTracking.u()) == null) {
                    return;
                }
                for (String str : strArrU) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), str, false, false);
                }
            } catch (Exception e2) {
                p0.b("MIMManager", e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context, CampaignEx campaignEx) {
        String[] strArrV;
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.entity.j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                if (nativeVideoTracking == null || (strArrV = nativeVideoTracking.v()) == null) {
                    return;
                }
                for (String str : strArrV) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), str, false, false);
                }
            } catch (Exception e2) {
                p0.b("MIMManager", e2.getMessage());
            }
        }
    }

    public CampaignEx c() {
        return this.f25818f;
    }

    private Runnable c(Context context, CampaignEx campaignEx) {
        return new d(context, campaignEx);
    }

    public void b(Context context) {
        this.f25816d = context;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(context));
    }

    public void a(CampaignEx campaignEx) {
        try {
            if (this.f25817e != null && campaignEx != null && this.f25817e.booleanValue()) {
                this.f25818f = campaignEx;
                this.f25815c.add(campaignEx);
            }
            if (com.mbridge.msdk.util.b.b() && campaignEx != null && campaignEx.getDeepLinkURL().startsWith("mimarket")) {
                if (this.f25820h == null) {
                    h();
                }
                this.f25818f = campaignEx;
                this.f25815c.add(campaignEx);
            }
        } catch (Exception e2) {
            p0.b("MIMManager", e2.getMessage());
        }
    }

    public void b(CampaignEx campaignEx) {
        try {
            if (this.f25817e == null || campaignEx == null || !this.f25817e.booleanValue()) {
                return;
            }
            this.f25818f = null;
            try {
                this.f25815c.remove(campaignEx);
            } catch (Exception e2) {
                p0.a("MIMManager", e2.getMessage());
            }
        } catch (Exception e10) {
            p0.b("MIMManager", e10.getMessage());
        }
    }

    private Runnable b(Context context, CampaignEx campaignEx) {
        return new b(context, campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CampaignEx a(String str) {
        try {
            CampaignEx campaignEx = this.f25818f;
            if (campaignEx != null && TextUtils.equals(campaignEx.getPackageName(), str)) {
                return this.f25818f;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f25815c;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return null;
            }
            for (CampaignEx campaignEx2 : this.f25815c) {
                if (campaignEx2 != null && TextUtils.equals(campaignEx2.getPackageName(), str)) {
                    return campaignEx2;
                }
            }
            return null;
        } catch (Exception e2) {
            p0.b("MIMManager", e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean a() {
        Cursor cursorQuery;
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        Boolean boolValueOf = null;
        if (contextD != null) {
            try {
                if (contextD.getContentResolver() != null) {
                    try {
                        cursorQuery = contextD.getContentResolver().query(Uri.parse(j0.a("DFK/J75/JaEXWFfXYZP9LkcXYk3/YkcBLF5TWgSBYbHuH75BW3xuhr5UJj2tLkeNhrKFLkxQhl==")), null, null, null, null);
                    } catch (Exception unused) {
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("support"));
                                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("null") && (string.equalsIgnoreCase("false") || string.equalsIgnoreCase("true"))) {
                                    boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                                }
                            } catch (Exception e2) {
                                p0.a("MIMManager", e2.getMessage());
                            }
                            try {
                                f25812i = cursorQuery.getString(cursorQuery.getColumnIndex("detailStyle"));
                            } catch (Exception e10) {
                                p0.a("MIMManager", e10.getMessage());
                            }
                        }
                        try {
                            cursorQuery.close();
                        } catch (Exception e11) {
                            p0.a("MIMManager", e11.getMessage());
                        }
                    }
                }
            } catch (Exception e12) {
                p0.b("MIMManager", e12.getMessage());
            }
        }
        return boolValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030 A[PHI: r4
  0x0030: PHI (r4v7 java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) = 
  (r4v6 java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>)
  (r4v8 java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>)
 binds: [B:20:0x002e, B:16:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = "MIMManager"
            if (r4 == 0) goto L4a
            r1 = 0
            com.mbridge.msdk.foundation.tools.MIMManager$g r2 = r3.f25819g     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            if (r2 == 0) goto L13
            com.mbridge.msdk.foundation.tools.MIMManager$g r2 = r3.f25819g     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r4.unregisterReceiver(r2)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            goto L13
        Lf:
            r4 = move-exception
            goto L3a
        L11:
            r4 = move-exception
            goto L23
        L13:
            com.mbridge.msdk.foundation.tools.MIMManager$MiOverseaMiniCardBroadcasterReceiver r2 = r3.f25820h     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            if (r2 == 0) goto L1c
            com.mbridge.msdk.foundation.tools.MIMManager$MiOverseaMiniCardBroadcasterReceiver r2 = r3.f25820h     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r4.unregisterReceiver(r2)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
        L1c:
            r3.f25818f = r1
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r4 = r3.f25815c
            if (r4 == 0) goto L33
            goto L30
        L23:
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            com.mbridge.msdk.foundation.tools.p0.a(r0, r4)     // Catch: java.lang.Throwable -> Lf
            r3.f25818f = r1
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r4 = r3.f25815c
            if (r4 == 0) goto L33
        L30:
            r4.clear()
        L33:
            r3.f25815c = r1
            r3.f25819g = r1
            r3.f25816d = r1
            goto L4a
        L3a:
            r3.f25818f = r1
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r3.f25815c
            if (r0 == 0) goto L43
            r0.clear()
        L43:
            r3.f25815c = r1
            r3.f25819g = r1
            r3.f25816d = r1
            throw r4
        L4a:
            r3.i()     // Catch: java.lang.Throwable -> L4e
            goto L56
        L4e:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()
            com.mbridge.msdk.foundation.tools.p0.b(r0, r4)
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.MIMManager.a(android.content.Context):void");
    }

    public void a(Context context, CampaignEx campaignEx, int i7) {
        Runnable runnableB;
        if (i7 == 3001) {
            runnableB = b(context, campaignEx);
        } else if (i7 != 3002) {
            runnableB = i7 != 3008 ? null : c(context, campaignEx);
        } else {
            runnableB = a(context, campaignEx);
        }
        if (runnableB != null) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(runnableB);
        }
    }

    private Runnable a(Context context, CampaignEx campaignEx) {
        return new c(context, campaignEx);
    }

    public void a(Context context, String str, int i7, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(context, str, campaignEx, i7));
    }
}
