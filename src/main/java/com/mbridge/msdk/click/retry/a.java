package com.mbridge.msdk.click.retry;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f24555e = "mtg_retry_report=1";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f24556f = 10000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f24557g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f24558h = 50;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f24559i = 600000;
    private static int j = 0;
    private static int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f24560l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f24561m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f24562n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f24563o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f24564p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f24565q = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, com.mbridge.msdk.click.retry.b> f24566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.click.retry.c f24567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BroadcastReceiver f24568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f24569d;

    /* JADX INFO: renamed from: com.mbridge.msdk.click.retry.a$a, reason: collision with other inner class name */
    public class C0203a extends BroadcastReceiver {
        public C0203a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                a.this.f24569d.sendEmptyMessage(2);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f24571a = new a(null);
    }

    public static class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i7 = message.what;
            if (i7 != 1) {
                if (i7 != 2) {
                    return;
                }
                a.b().c();
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    a.b().a((String) obj, com.mbridge.msdk.click.retry.b.k);
                }
            }
        }
    }

    public /* synthetic */ a(C0203a c0203a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.mbridge.msdk.click.retry.c cVar = this.f24567b;
        if (cVar != null) {
            Iterator<String> it = cVar.a().iterator();
            while (it.hasNext()) {
                a(it.next(), com.mbridge.msdk.click.retry.b.f24572l);
            }
        }
    }

    private a() {
        this.f24566a = new ConcurrentHashMap<>();
        this.f24567b = new com.mbridge.msdk.click.retry.c(f24558h);
        this.f24569d = new c(Looper.getMainLooper());
        g gVarB = h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        f24557g = gVarB.d0();
        f24556f = gVarB.f0() * 1000;
        f24559i = gVarB.g0() * 1000;
        j = gVarB.c0();
        k = gVarB.e0();
        a();
    }

    public static a b() {
        return b.f24571a;
    }

    private boolean b(int i7) {
        return i7 == f24561m || i7 == f24562n;
    }

    public void a(String str, String str2, CampaignEx campaignEx, String str3, boolean z3, boolean z7, int i7) {
        if (!c(i7) || TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace("?" + f24555e, "").replace("&" + f24555e, "");
        if (this.f24566a == null) {
            this.f24566a = new ConcurrentHashMap<>();
        }
        com.mbridge.msdk.click.retry.b bVarRemove = this.f24566a.remove(strReplace);
        if (bVarRemove == null) {
            bVarRemove = new com.mbridge.msdk.click.retry.b(str, str2);
            bVarRemove.b(i7);
            bVarRemove.a(z3);
            bVarRemove.b(z7);
            bVarRemove.a(campaignEx);
            bVarRemove.b(str3);
        } else if (bVarRemove.d() != com.mbridge.msdk.click.retry.b.f24572l) {
            bVarRemove.a(str2);
        }
        if ((!a(i7) || j == 0) && ((!b(i7) || k == 0) && i7 != f24565q)) {
            a(bVarRemove);
            return;
        }
        if (System.currentTimeMillis() < bVarRemove.c() + ((long) f24559i)) {
            a(strReplace, bVarRemove);
            if (bVarRemove.d() == com.mbridge.msdk.click.retry.b.k) {
                if (bVarRemove.e() <= f24557g) {
                    a(strReplace);
                    return;
                } else {
                    a(bVarRemove);
                    return;
                }
            }
            return;
        }
        if (bVarRemove.d() == com.mbridge.msdk.click.retry.b.k) {
            a(bVarRemove);
        }
    }

    private boolean c(int i7) {
        return a(i7) || b(i7) || i7 == f24565q;
    }

    private void a(com.mbridge.msdk.click.retry.b bVar) {
        String str;
        String requestIdNotice;
        try {
            CampaignEx campaignExA = bVar.a();
            if (campaignExA != null) {
                String requestId = campaignExA.getRequestId();
                requestIdNotice = campaignExA.getRequestIdNotice();
                str = requestId;
            } else {
                str = "";
                requestIdNotice = str;
            }
            a(com.mbridge.msdk.foundation.controller.c.m().d(), bVar.b().toString(), bVar.g(), str, requestIdNotice, bVar.h());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void a(Context context, String str, String str2, String str3, String str4, int i7) {
        f.a().a(context, str, str2, str3, str4, i7);
    }

    private void a(String str, com.mbridge.msdk.click.retry.b bVar) {
        if (this.f24567b == null) {
            this.f24567b = new com.mbridge.msdk.click.retry.c(f24558h);
        }
        this.f24567b.a(str, bVar);
    }

    private void a(String str) {
        Message messageObtainMessage = this.f24569d.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = str;
        this.f24569d.sendMessageDelayed(messageObtainMessage, f24556f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i7) {
        String string;
        com.mbridge.msdk.click.retry.c cVar = this.f24567b;
        if (cVar != null) {
            com.mbridge.msdk.click.retry.b bVarA = cVar.a(str);
            this.f24567b.b(str);
            if (bVarA == null) {
                com.mbridge.msdk.click.retry.b bVar = this.f24566a.get(str);
                if (bVar == null || System.currentTimeMillis() > bVar.c() + ((long) f24559i) || bVar.e() >= f24557g || i7 == com.mbridge.msdk.click.retry.b.f24572l) {
                    return;
                }
                a(str);
                return;
            }
            if (System.currentTimeMillis() <= bVarA.c() + ((long) f24559i)) {
                bVarA.a(i7);
                this.f24566a.put(str, bVarA);
                if (b1.c(str) == 0) {
                    StringBuilder sbC = AbstractC4428f.c(str, "?");
                    sbC.append(f24555e);
                    string = sbC.toString();
                } else {
                    StringBuilder sbC2 = AbstractC4428f.c(str, "&");
                    sbC2.append(f24555e);
                    string = sbC2.toString();
                }
                String str2 = string;
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), bVarA.a(), bVarA.f(), str2, bVarA.i(), bVarA.j(), bVarA.h());
                return;
            }
            if (i7 != com.mbridge.msdk.click.retry.b.f24572l) {
                a(bVarA);
            }
        }
    }

    private void a() {
        try {
            if (this.f24568c == null) {
                this.f24568c = new C0203a();
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                if (contextD != null) {
                    contextD.registerReceiver(this.f24568c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean a(int i7) {
        return i7 == f24564p || i7 == f24563o;
    }
}
