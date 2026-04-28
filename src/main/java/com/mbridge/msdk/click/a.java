package com.mbridge.msdk.click;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.MIMManager;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.ss.ttm.player.C;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f24420n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Map<String, Long> f24421o = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Set<String> f24422p = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.db.g f24425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f24426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.click.e f24427e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.report.h f24429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.setting.g f24430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f24431i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private j f24433m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private NativeListener.NativeTrackingListener f24428f = null;
    private boolean j = false;
    private boolean k = true;

    public class b implements g {
        @Override // com.mbridge.msdk.click.g
        public void a(Object obj) {
        }

        @Override // com.mbridge.msdk.click.g
        public void b(Object obj) {
        }

        @Override // com.mbridge.msdk.click.g
        public void a(Object obj, String str) {
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f24439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24440c;

        public c(boolean z3, boolean z7, CampaignEx campaignEx) {
            this.f24438a = z3;
            this.f24439b = z7;
            this.f24440c = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f24438a && !a.f24420n && !a.this.f24432l && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER && !this.f24439b) {
                a.this.d(this.f24440c);
            }
            if (this.f24438a || a.this.f24428f == null || a.f24420n || a.this.f24432l || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                return;
            }
            a.this.f24428f.onShowLoading(this.f24440c);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Campaign f24449b;

        public e(boolean z3, Campaign campaign) {
            this.f24448a = z3;
            this.f24449b = campaign;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f24448a && !a.f24420n && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                a.this.a();
            }
            if (a.this.f24428f == null || a.f24420n || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                return;
            }
            a.this.f24428f.onDismissLoading(this.f24449b);
        }
    }

    public a(Context context, String str) {
        this.f24425c = null;
        this.f24426d = null;
        com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(str);
        this.f24430h = gVarD;
        if (gVarD == null) {
            this.f24430h = com.mbridge.msdk.setting.h.b().a();
        }
        this.f24431i = this.f24430h.J0();
        Context applicationContext = context.getApplicationContext();
        this.f24426d = applicationContext;
        this.f24423a = str;
        if (this.f24425c == null) {
            this.f24425c = com.mbridge.msdk.foundation.db.g.a(applicationContext);
        }
        this.f24429g = new com.mbridge.msdk.foundation.same.report.h(this.f24426d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "" : "2000138" : "2000139" : "2000137" : "2000136";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(this.f24426d, (Class<?>) LoadingActivity.class);
            intent.setFlags(C.ENCODING_PCM_MU_LAW);
            intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            this.f24426d.startActivity(intent);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonClickControl", "Exception", e2);
            }
        }
    }

    public void c() {
        try {
            this.f24428f = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            String currentLocalRid = campaignEx.getCurrentLocalRid();
            if (campaignEx.getLocalAllowTrackClick() == 0) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
                    if (cVarB != null) {
                        cVarB.a(cVarB.o() + "m_check_local_c");
                    }
                } catch (Exception unused) {
                    p0.b("CommonClickControl", "sendClickStateToAnl error");
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVarB2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
            cVarB2.a(campaignEx);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_check_local_c", cVarB2);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonClickControl", th.getMessage(), th);
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, boolean z3, boolean z7) {
        if (context == null) {
            return;
        }
        new com.mbridge.msdk.click.e(context.getApplicationContext()).a(str, campaignEx, null, str2, z3, z7, com.mbridge.msdk.click.retry.a.f24560l);
    }

    public boolean b(CampaignEx campaignEx) {
        Long l9;
        if (campaignEx == null) {
            return true;
        }
        try {
            if (2 != campaignEx.getLinkType() && 3 != campaignEx.getLinkType()) {
                return true;
            }
            String id = campaignEx.getId();
            Map<String, Long> map = f24421o;
            if (map == null) {
                return true;
            }
            if (map.containsKey(id) && (l9 = f24421o.get(id)) != null) {
                if (l9.longValue() > System.currentTimeMillis() || f24422p.contains(campaignEx.getId())) {
                    return false;
                }
            }
            f24421o.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + ((long) (campaignEx.getClickTimeOutInterval() * 1000))));
            return true;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            e2.printStackTrace();
            return true;
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, boolean z3, boolean z7, int i7) {
        if (context == null) {
            return;
        }
        int i9 = TextUtils.isEmpty(str2) ? -1 : str2.startsWith("tcp") ? 1 : 0;
        a(i7, campaignEx, i9);
        new com.mbridge.msdk.click.e(context.getApplicationContext()).a(str, campaignEx, new C0202a(i9, str2, i7, campaignEx), str2, z3, z7, i7);
    }

    private static void a(int i7, CampaignEx campaignEx, int i9) {
        if (campaignEx != null) {
            try {
                String strB = b(i7);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("net_ty", Integer.valueOf(i9));
                eVar.a("result", 3);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(strB, campaignEx, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private int b() {
        try {
            com.mbridge.msdk.setting.g gVar = this.f24430h;
            if (gVar != null) {
                return gVar.V();
            }
            return 1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.click.a$a, reason: collision with other inner class name */
    public class C0202a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24437d;

        public C0202a(int i7, String str, int i9, CampaignEx campaignEx) {
            this.f24434a = i7;
            this.f24435b = str;
            this.f24436c = i9;
            this.f24437d = campaignEx;
        }

        @Override // com.mbridge.msdk.click.g
        public void a(Object obj) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 2);
                eVar.a("net_ty", String.valueOf(this.f24434a));
                if (obj != null && (obj instanceof JumpLoaderResult)) {
                    JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                    String str = jumpLoaderResult.getStatusCode() + "";
                    eVar.a("status_code", str);
                    if (str.startsWith("2")) {
                        eVar.a("result", 1);
                    } else {
                        String exceptionMsg = jumpLoaderResult.getExceptionMsg();
                        if (TextUtils.isEmpty(exceptionMsg)) {
                            exceptionMsg = "UNKNOWN EXCEPTION and Status Code is : ".concat(str);
                        }
                        eVar.a("failingURL", b1.d(this.f24435b));
                        eVar.a("reason", exceptionMsg);
                    }
                }
                String strB = a.b(this.f24436c);
                if (this.f24437d != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(strB, this.f24437d, eVar);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonClickControl", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.click.g
        public void b(Object obj) {
        }

        @Override // com.mbridge.msdk.click.g
        public void a(Object obj, String str) {
            try {
                String strB = a.b(this.f24436c);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 2);
                if (obj instanceof JumpLoaderResult) {
                    JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                    String exceptionMsg = jumpLoaderResult.getExceptionMsg();
                    if (!TextUtils.isEmpty(exceptionMsg)) {
                        str = exceptionMsg;
                    }
                    eVar.a("reason", str);
                    eVar.a("status_code", Integer.valueOf(jumpLoaderResult.getStatusCode()));
                }
                eVar.a(Module.ResponseKey.Code, "");
                eVar.a("failingURL", b1.d(this.f24435b));
                eVar.a("net_ty", String.valueOf(this.f24434a));
                if (this.f24437d != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(strB, this.f24437d, eVar);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("CommonClickControl", e2.getMessage());
                }
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String[] strArr, boolean z3, boolean z7) {
        if (context == null || campaignEx == null || TextUtils.isEmpty(str) || strArr == null) {
            return;
        }
        com.mbridge.msdk.click.e eVar = new com.mbridge.msdk.click.e(context.getApplicationContext());
        for (String str2 : strArr) {
            eVar.a(str, campaignEx, new b(), str2, z3, z7, com.mbridge.msdk.click.retry.a.f24560l);
        }
    }

    public class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f24443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Boolean f24444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f24445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f24446e;

        public d(CampaignEx campaignEx, boolean z3, Boolean bool, List list, boolean z7) {
            this.f24442a = campaignEx;
            this.f24443b = z3;
            this.f24444c = bool;
            this.f24445d = list;
            this.f24446e = z7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16, types: [int] */
        /* JADX WARN: Type inference failed for: r1v25 */
        @Override // com.mbridge.msdk.click.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(java.lang.Object r12) {
            /*
                r11 = this;
                java.util.Set<java.lang.String> r0 = com.mbridge.msdk.click.a.f24422p
                if (r0 == 0) goto Ld
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f24442a
                java.lang.String r1 = r1.getId()
                r0.remove(r1)
            Ld:
                java.lang.String r0 = "CommonClickControl"
                r1 = 0
                if (r12 == 0) goto L64
                boolean r2 = r12 instanceof com.mbridge.msdk.click.entity.JumpLoaderResult     // Catch: java.lang.Throwable -> L58
                if (r2 == 0) goto L64
                com.mbridge.msdk.click.entity.JumpLoaderResult r12 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r12     // Catch: java.lang.Throwable -> L58
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f24442a     // Catch: java.lang.Throwable -> L4b
                r1.setJumpResult(r12)     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.click.a r3 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r11.f24442a     // Catch: java.lang.Throwable -> L4b
                boolean r6 = r11.f24443b     // Catch: java.lang.Throwable -> L4b
                boolean r7 = com.mbridge.msdk.click.a.d(r3)     // Catch: java.lang.Throwable -> L4b
                java.lang.Boolean r8 = r11.f24444c     // Catch: java.lang.Throwable -> L4b
                java.util.List r9 = r11.f24445d     // Catch: java.lang.Throwable -> L4b
                r5 = r12
                com.mbridge.msdk.click.a.a(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4b
                boolean r1 = r12.isjumpDone()     // Catch: java.lang.Throwable -> L4b
                if (r1 == 0) goto L4d
                com.mbridge.msdk.click.a r1 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.foundation.db.g r1 = com.mbridge.msdk.click.a.e(r1)     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.foundation.db.d r1 = com.mbridge.msdk.foundation.db.d.a(r1)     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r11.f24442a     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.click.a r3 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L4b
                java.lang.String r3 = com.mbridge.msdk.click.a.f(r3)     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.click.b.a(r1, r2, r3)     // Catch: java.lang.Throwable -> L4b
                goto L4d
            L4b:
                r1 = move-exception
                goto L5c
            L4d:
                com.mbridge.msdk.click.a r1 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L4b
                boolean r2 = r11.f24446e     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r11.f24442a     // Catch: java.lang.Throwable -> L4b
                com.mbridge.msdk.click.a.a(r1, r2, r3)     // Catch: java.lang.Throwable -> L4b
            L56:
                r1 = r12
                goto L64
            L58:
                r12 = move-exception
                r10 = r1
                r1 = r12
                r12 = r10
            L5c:
                java.lang.String r1 = r1.getMessage()
                com.mbridge.msdk.foundation.tools.p0.b(r0, r1)
                goto L56
            L64:
                com.mbridge.msdk.foundation.same.report.metrics.e r12 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch: java.lang.Throwable -> L80
                r12.<init>()     // Catch: java.lang.Throwable -> L80
                java.lang.String r2 = "result"
                java.lang.String r3 = "1"
                r12.a(r2, r3)     // Catch: java.lang.Throwable -> L80
                if (r1 == 0) goto L82
                java.lang.String r2 = "status_code"
                int r1 = r1.getStatusCode()     // Catch: java.lang.Throwable -> L80
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L80
                r12.a(r2, r1)     // Catch: java.lang.Throwable -> L80
                goto L82
            L80:
                r12 = move-exception
                goto Lad
            L82:
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f24442a     // Catch: java.lang.Throwable -> L80
                if (r1 == 0) goto L97
                java.lang.String r1 = r1.getClickURL()     // Catch: java.lang.Throwable -> L80
                boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L80
                if (r2 != 0) goto L97
                java.lang.String r2 = "tcp"
                boolean r1 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L80
                goto L98
            L97:
                r1 = -1
            L98:
                java.lang.String r2 = "net_ty"
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L80
                r12.a(r2, r1)     // Catch: java.lang.Throwable -> L80
                com.mbridge.msdk.foundation.same.report.metrics.d r1 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Throwable -> L80
                java.lang.String r2 = "2000138"
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r11.f24442a     // Catch: java.lang.Throwable -> L80
                r1.a(r2, r3, r12)     // Catch: java.lang.Throwable -> L80
                goto Lb8
            Lad:
                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r1 == 0) goto Lb8
                java.lang.String r12 = r12.getMessage()
                com.mbridge.msdk.foundation.tools.p0.b(r0, r12)
            Lb8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.d.a(java.lang.Object):void");
        }

        @Override // com.mbridge.msdk.click.g
        public void b(Object obj) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
        /* JADX WARN: Type inference failed for: r6v10, types: [int] */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v9 */
        @Override // com.mbridge.msdk.click.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(java.lang.Object r6, java.lang.String r7) {
            /*
                r5 = this;
                java.util.Set<java.lang.String> r0 = com.mbridge.msdk.click.a.f24422p
                if (r0 == 0) goto Ld
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r5.f24442a
                java.lang.String r1 = r1.getId()
                r0.remove(r1)
            Ld:
                java.lang.String r0 = "CommonClickControl"
                r1 = 0
                if (r6 == 0) goto L2a
                boolean r2 = r6 instanceof com.mbridge.msdk.click.entity.JumpLoaderResult     // Catch: java.lang.Throwable -> L28
                if (r2 == 0) goto L2a
                r2 = r6
                com.mbridge.msdk.click.entity.JumpLoaderResult r2 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r2     // Catch: java.lang.Throwable -> L28
                com.mbridge.msdk.click.a r1 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L25
                com.mbridge.msdk.click.entity.JumpLoaderResult r6 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r6     // Catch: java.lang.Throwable -> L25
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r5.f24442a     // Catch: java.lang.Throwable -> L25
                r4 = 1
                com.mbridge.msdk.click.a.a(r1, r6, r3, r4)     // Catch: java.lang.Throwable -> L25
                r1 = r2
                goto L2a
            L25:
                r6 = move-exception
                r1 = r2
                goto L47
            L28:
                r6 = move-exception
                goto L47
            L2a:
                com.mbridge.msdk.click.a r6 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L28
                com.mbridge.msdk.out.NativeListener$NativeTrackingListener r6 = com.mbridge.msdk.click.a.c(r6)     // Catch: java.lang.Throwable -> L28
                if (r6 == 0) goto L3d
                com.mbridge.msdk.click.a r6 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L28
                com.mbridge.msdk.out.NativeListener$NativeTrackingListener r6 = com.mbridge.msdk.click.a.c(r6)     // Catch: java.lang.Throwable -> L28
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.f24442a     // Catch: java.lang.Throwable -> L28
                r6.onRedirectionFailed(r2, r7)     // Catch: java.lang.Throwable -> L28
            L3d:
                com.mbridge.msdk.click.a r6 = com.mbridge.msdk.click.a.this     // Catch: java.lang.Throwable -> L28
                boolean r7 = r5.f24446e     // Catch: java.lang.Throwable -> L28
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.f24442a     // Catch: java.lang.Throwable -> L28
                com.mbridge.msdk.click.a.a(r6, r7, r2)     // Catch: java.lang.Throwable -> L28
                goto L4e
            L47:
                java.lang.String r6 = r6.getMessage()
                com.mbridge.msdk.foundation.tools.p0.b(r0, r6)
            L4e:
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r5.f24442a     // Catch: java.lang.Throwable -> L63
                if (r6 == 0) goto L65
                java.lang.String r6 = r6.getClickURL()     // Catch: java.lang.Throwable -> L63
                boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L63
                if (r7 != 0) goto L65
                java.lang.String r7 = "tcp"
                boolean r6 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> L63
                goto L66
            L63:
                r6 = move-exception
                goto L96
            L65:
                r6 = -1
            L66:
                com.mbridge.msdk.foundation.same.report.metrics.e r7 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch: java.lang.Throwable -> L63
                r7.<init>()     // Catch: java.lang.Throwable -> L63
                java.lang.String r2 = "result"
                java.lang.String r3 = "2"
                r7.a(r2, r3)     // Catch: java.lang.Throwable -> L63
                java.lang.String r2 = "net_ty"
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L63
                r7.a(r2, r6)     // Catch: java.lang.Throwable -> L63
                if (r1 == 0) goto L8a
                java.lang.String r6 = "status_code"
                int r1 = r1.getStatusCode()     // Catch: java.lang.Throwable -> L63
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L63
                r7.a(r6, r1)     // Catch: java.lang.Throwable -> L63
            L8a:
                com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Throwable -> L63
                java.lang.String r1 = "2000138"
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.f24442a     // Catch: java.lang.Throwable -> L63
                r6.a(r1, r2, r7)     // Catch: java.lang.Throwable -> L63
                goto La1
            L96:
                boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r7 == 0) goto La1
                java.lang.String r6 = r6.getMessage()
                com.mbridge.msdk.foundation.tools.p0.b(r0, r6)
            La1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.d.a(java.lang.Object, java.lang.String):void");
        }
    }

    public void a(String str) {
        this.f24423a = str;
    }

    public void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f24428f = nativeTrackingListener;
    }

    public void a(j jVar) {
        this.f24433m = jVar;
    }

    public void a(boolean z3) {
        this.k = z3;
    }

    public void a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (nativeAdListener != null && campaignEx != null) {
            nativeAdListener.onAdClick(campaignEx);
        }
        a(campaignEx);
    }

    public void a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            if (b(campaignEx)) {
                c(campaignEx);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000149", campaignEx);
                String noticeUrl = campaignEx.getNoticeUrl();
                com.mbridge.msdk.foundation.db.d dVarA = com.mbridge.msdk.foundation.db.d.a(this.f24425c);
                dVarA.a();
                JumpLoaderResult jumpLoaderResultB = dVarA.b(campaignEx.getId(), this.f24423a);
                if (jumpLoaderResultB != null) {
                    if (jumpLoaderResultB.getNoticeurl() != null) {
                        jumpLoaderResultB.setNoticeurl(null);
                    }
                    campaignEx.setJumpResult(jumpLoaderResultB);
                    com.mbridge.msdk.click.b.a(dVarA, campaignEx, this.f24423a);
                }
                ArrayList arrayList = new ArrayList();
                AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
                if (u0.b(campaignEx)) {
                    MIMManager.b().a(campaignEx);
                    arrayList.add(CampaignEx.JSON_KEY_DEEP_LINK_URL);
                    if (com.mbridge.msdk.click.c.d(this.f24426d, campaignEx.getDeepLinkURL())) {
                        NativeListener.NativeTrackingListener nativeTrackingListener = this.f24428f;
                        if (nativeTrackingListener != null) {
                            nativeTrackingListener.onStartRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        com.mbridge.msdk.click.b.a(this.f24426d, this.f24423a, campaignEx, noticeUrl + "&opdptype=1", -1);
                        com.mbridge.msdk.click.b.a(campaignEx);
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f24428f;
                        if (nativeTrackingListener2 != null) {
                            nativeTrackingListener2.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        a(campaignEx, 3, 1, arrayList);
                        return;
                    }
                    noticeUrl = noticeUrl + "&opdptype=0";
                    MIMManager.b().b(campaignEx);
                }
                String str = noticeUrl;
                if (campaignEx.getLinkType() == 12) {
                    NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f24428f;
                    if (nativeTrackingListener3 != null) {
                        nativeTrackingListener3.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    com.mbridge.msdk.click.b.a(this.f24426d, this.f24423a, campaignEx, str, -1);
                    a(this.f24426d, campaignEx, arrayList);
                    NativeListener.NativeTrackingListener nativeTrackingListener4 = this.f24428f;
                    if (nativeTrackingListener4 != null) {
                        nativeTrackingListener4.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                if (appletsModel != null && appletsModel.isSupportWxScheme()) {
                    if (appletsModel.isRequestSuccess()) {
                        if (com.mbridge.msdk.click.c.d(this.f24426d, appletsModel.getDeepLink())) {
                            NativeListener.NativeTrackingListener nativeTrackingListener5 = this.f24428f;
                            if (nativeTrackingListener5 != null) {
                                nativeTrackingListener5.onStartRedirection(campaignEx, campaignEx.getClickURL());
                            }
                            if (this.f24426d != null) {
                                Intent intent = new Intent();
                                intent.setAction("mb_dp_close_broadcast_receiver");
                                try {
                                    this.f24426d.sendBroadcast(intent);
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        p0.b("CommonClickControl", e2.getMessage());
                                    }
                                }
                            }
                            com.mbridge.msdk.click.b.a(this.f24426d, this.f24423a, campaignEx, str + "&opdptype=1", -1);
                            com.mbridge.msdk.click.b.a(campaignEx);
                            NativeListener.NativeTrackingListener nativeTrackingListener6 = this.f24428f;
                            if (nativeTrackingListener6 != null) {
                                nativeTrackingListener6.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                                return;
                            }
                            return;
                        }
                        str = str + "&opdptype=0";
                    } else {
                        if (appletsModel.isRequesting()) {
                            NativeListener.NativeTrackingListener nativeTrackingListener7 = this.f24428f;
                            if (nativeTrackingListener7 != null) {
                                nativeTrackingListener7.onStartRedirection(campaignEx, campaignEx.getClickURL());
                            }
                            appletsModel.setAppletSchemeCallBack(a(this.f24428f, campaignEx, appletsModel, this));
                            return;
                        }
                        if (appletsModel.can(1)) {
                            if (appletsModel.isRequestTimesMaxPerDay()) {
                                if (!TextUtils.isEmpty(appletsModel.getReBuildClickUrl())) {
                                    campaignEx.setClickURL(appletsModel.getReBuildClickUrl());
                                }
                            } else {
                                NativeListener.NativeTrackingListener nativeTrackingListener8 = this.f24428f;
                                if (nativeTrackingListener8 != null) {
                                    nativeTrackingListener8.onStartRedirection(campaignEx, campaignEx.getClickURL());
                                }
                                appletsModel.requestWxAppletsScheme(1, a(this.f24428f, campaignEx, appletsModel, this));
                                return;
                            }
                        }
                    }
                }
                if (com.mbridge.msdk.util.b.b()) {
                    com.mbridge.msdk.click.b.a(this.f24426d, this.f24423a, campaignEx, str, -1);
                }
                if (!campaignEx.getUserActivation() && com.mbridge.msdk.click.c.a(this.f24426d, campaignEx.getPackageName())) {
                    com.mbridge.msdk.click.c.b(this.f24426d, campaignEx.getPackageName());
                    if (com.mbridge.msdk.util.b.a()) {
                        com.mbridge.msdk.click.b.a(this.f24426d, this.f24423a, campaignEx, str, com.mbridge.msdk.foundation.same.a.f25464N);
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener9 = this.f24428f;
                    if (nativeTrackingListener9 != null) {
                        nativeTrackingListener9.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    if (com.mbridge.msdk.util.b.a()) {
                        a(campaignEx, true, Boolean.TRUE, (List<String>) arrayList);
                    } else {
                        a(campaignEx, true, (Boolean) null, (List<String>) arrayList);
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener10 = this.f24428f;
                    if (nativeTrackingListener10 != null) {
                        nativeTrackingListener10.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        t0.a(this.f24428f);
                        return;
                    }
                    return;
                }
                int linkType = campaignEx.getLinkType();
                int iB = b();
                if (com.mbridge.msdk.util.b.a() && linkType != 3) {
                    com.mbridge.msdk.click.b.a(this.f24426d, this.f24423a, campaignEx, str, -1);
                }
                boolean z3 = linkType == 8 || linkType == 9 || linkType == 4;
                String clickURL = campaignEx.getClickURL();
                if (!TextUtils.isEmpty(clickURL) && (clickURL.startsWith("market://") || clickURL.startsWith("https://play.google.com/"))) {
                    arrayList.add("google_play");
                    NativeListener.NativeTrackingListener nativeTrackingListener11 = this.f24428f;
                    if (nativeTrackingListener11 != null) {
                        nativeTrackingListener11.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    if (t0.a.a(this.f24426d, campaignEx.getClickURL(), this.f24428f)) {
                        a(jumpLoaderResultB, campaignEx, false);
                        NativeListener.NativeTrackingListener nativeTrackingListener12 = this.f24428f;
                        if (nativeTrackingListener12 != null) {
                            nativeTrackingListener12.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        a(campaignEx, 1, 1, arrayList);
                        return;
                    }
                    a(iB, campaignEx.getClickURL(), campaignEx, this.f24428f, arrayList);
                    a(jumpLoaderResultB, campaignEx, false);
                    NativeListener.NativeTrackingListener nativeTrackingListener13 = this.f24428f;
                    if (nativeTrackingListener13 != null) {
                        nativeTrackingListener13.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                if (!z3) {
                    if (linkType == 2) {
                        if (com.mbridge.msdk.util.b.a()) {
                            a(campaignEx, false, Boolean.TRUE, (List<String>) arrayList);
                            return;
                        } else {
                            a(campaignEx, false, (Boolean) null, (List<String>) arrayList);
                            return;
                        }
                    }
                    if (linkType == 3) {
                        arrayList.add("apk");
                        if (com.mbridge.msdk.util.b.a()) {
                            a(campaignEx, false, Boolean.TRUE, (List<String>) arrayList);
                            a(campaignEx, 2, 1, arrayList);
                            return;
                        } else {
                            a(campaignEx, false, (Boolean) null, (List<String>) arrayList);
                            return;
                        }
                    }
                    String clickURL2 = campaignEx.getClickURL();
                    NativeListener.NativeTrackingListener nativeTrackingListener14 = this.f24428f;
                    if (nativeTrackingListener14 != null) {
                        nativeTrackingListener14.onStartRedirection(campaignEx, clickURL2);
                    }
                    if (TextUtils.isEmpty(clickURL2)) {
                        NativeListener.NativeTrackingListener nativeTrackingListener15 = this.f24428f;
                        if (nativeTrackingListener15 != null) {
                            nativeTrackingListener15.onRedirectionFailed(campaignEx, clickURL2);
                        }
                        a(jumpLoaderResultB, campaignEx, true);
                        return;
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener16 = this.f24428f;
                    if (nativeTrackingListener16 != null) {
                        nativeTrackingListener16.onFinishRedirection(campaignEx, clickURL2);
                    }
                    t0.a(this.f24426d, clickURL2, this.f24428f, campaignEx, arrayList);
                    if (com.mbridge.msdk.util.b.a()) {
                        a(jumpLoaderResultB, campaignEx, false);
                        return;
                    } else {
                        a(jumpLoaderResultB, campaignEx, true);
                        return;
                    }
                }
                String clickURL3 = campaignEx.getClickURL();
                NativeListener.NativeTrackingListener nativeTrackingListener17 = this.f24428f;
                if (nativeTrackingListener17 != null) {
                    nativeTrackingListener17.onStartRedirection(campaignEx, clickURL3);
                }
                if (TextUtils.isEmpty(clickURL3)) {
                    NativeListener.NativeTrackingListener nativeTrackingListener18 = this.f24428f;
                    if (nativeTrackingListener18 != null) {
                        nativeTrackingListener18.onRedirectionFailed(campaignEx, clickURL3);
                    }
                    a(jumpLoaderResultB, campaignEx, true);
                    return;
                }
                if (linkType == 8) {
                    if (campaignEx.getAabEntity() != null && campaignEx.getAabEntity().getHlp() == 1) {
                        BaseTrackingListener baseTrackingListener = this.f24428f;
                        if (baseTrackingListener == null && (baseTrackingListener = this.f24433m) != null) {
                            baseTrackingListener.onStartRedirection(campaignEx, clickURL3);
                        }
                        t0.a(this.f24426d, clickURL3, campaignEx, this, baseTrackingListener, arrayList);
                    } else {
                        t0.a(this.f24426d, clickURL3, campaignEx, this.f24428f, arrayList);
                        NativeListener.NativeTrackingListener nativeTrackingListener19 = this.f24428f;
                        if (nativeTrackingListener19 != null) {
                            nativeTrackingListener19.onFinishRedirection(campaignEx, clickURL3);
                        }
                    }
                    a(jumpLoaderResultB, campaignEx, false);
                    return;
                }
                if (linkType == 9) {
                    t0.a(this.f24426d, clickURL3, this.f24428f, campaignEx, arrayList);
                    a(jumpLoaderResultB, campaignEx, false);
                    NativeListener.NativeTrackingListener nativeTrackingListener20 = this.f24428f;
                    if (nativeTrackingListener20 != null) {
                        nativeTrackingListener20.onFinishRedirection(campaignEx, clickURL3);
                        return;
                    }
                    return;
                }
                if (linkType == 4) {
                    if (iB == 2) {
                        t0.a(this.f24426d, clickURL3, campaignEx, this.f24428f, arrayList);
                    } else {
                        t0.a(this.f24426d, clickURL3, this.f24428f, campaignEx, arrayList);
                    }
                }
                NativeListener.NativeTrackingListener nativeTrackingListener21 = this.f24428f;
                if (nativeTrackingListener21 != null) {
                    nativeTrackingListener21.onFinishRedirection(campaignEx, clickURL3);
                }
                a(jumpLoaderResultB, campaignEx, false);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonClickControl", th.getMessage(), th);
            }
        }
    }

    private AppletSchemeCallBack a(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a aVar) {
        return new h(nativeTrackingListener, campaignEx, appletsModel, aVar);
    }

    private void a(Context context, CampaignEx campaignEx, List<String> list) {
        if (context == null) {
            com.mbridge.msdk.foundation.same.report.j.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, 2, "context is null", this.f24423a);
            return;
        }
        boolean z3 = l0.D() == 1;
        boolean z7 = l0.D(context) == 1;
        if (z3 && z7) {
            String ghId = campaignEx.getGhId();
            String ghPath = campaignEx.getGhPath();
            String bindId = campaignEx.getBindId();
            String strI = com.mbridge.msdk.foundation.controller.c.m().i();
            if (!TextUtils.isEmpty(ghId)) {
                try {
                    if (!TextUtils.isEmpty(strI)) {
                        bindId = strI;
                    }
                    Object objD = l0.d(bindId);
                    Class<?> cls = Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
                    Object objNewInstance = cls.newInstance();
                    cls.getField("userName").set(objNewInstance, ghId);
                    cls.getField(MBridgeConstans.DYNAMIC_VIEW_WX_PATH).set(objNewInstance, ghPath);
                    cls.getField("miniprogramType").set(objNewInstance, cls.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
                    Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("sendReq", Class.forName("com.tencent.mm.opensdk.modelbase.BaseReq")).invoke(objD, objNewInstance);
                    com.mbridge.msdk.foundation.same.report.j.a(context, campaignEx, 1, "", this.f24423a);
                    return;
                } catch (Throwable th) {
                    com.mbridge.msdk.foundation.same.report.j.a(context, campaignEx, 2, th.getMessage(), this.f24423a);
                    a(campaignEx, list);
                    return;
                }
            }
            a(campaignEx, list);
            com.mbridge.msdk.foundation.same.report.j.a(context, campaignEx, 2, "ghid is empty", this.f24423a);
            return;
        }
        com.mbridge.msdk.foundation.same.report.j.a(context, campaignEx, 2, "integrated:" + z3 + "-hasWx:" + z7, this.f24423a);
        a(campaignEx, list);
    }

    private void a(CampaignEx campaignEx, List<String> list) {
        if (b() == 2) {
            t0.a(this.f24426d, campaignEx.getClickURL(), campaignEx, this.f24428f, list);
        } else {
            t0.a(this.f24426d, campaignEx.getClickURL(), this.f24428f, campaignEx, list);
        }
    }

    private void a(CampaignEx campaignEx, boolean z3, Boolean bool, List<String> list) {
        boolean z7;
        try {
            this.f24424b = System.currentTimeMillis();
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f24428f;
            if (nativeTrackingListener == null || z3) {
                z7 = true;
            } else {
                nativeTrackingListener.onStartRedirection(campaignEx, campaignEx.getClickURL());
                z7 = !this.f24428f.onInterceptDefaultLoadingDialog();
            }
            this.f24432l = false;
            boolean z10 = true;
            if (campaignEx.getJumpResult() != null) {
                if (!z3) {
                    a(campaignEx, campaignEx.getJumpResult(), true, this.j, bool, list);
                }
                this.f24432l = true;
                this.j = false;
                z10 = false;
            }
            if (!com.mbridge.msdk.foundation.db.d.a(this.f24425c).c(campaignEx.getId(), this.f24423a) || campaignEx.getJumpResult() == null) {
                com.mbridge.msdk.foundation.db.d dVarA = com.mbridge.msdk.foundation.db.d.a(this.f24425c);
                dVarA.a();
                JumpLoaderResult jumpLoaderResultB = dVarA.b(campaignEx.getId(), this.f24423a);
                if (jumpLoaderResultB != null && !z3) {
                    campaignEx.setJumpResult(jumpLoaderResultB);
                    if (z10) {
                        a(campaignEx, jumpLoaderResultB, z10, this.j, bool, list);
                        this.f24432l = true;
                        this.j = false;
                        z10 = false;
                    }
                } else {
                    if (campaignEx.getClick_mode().equals("6") && !campaignEx.getPackageName().isEmpty() && campaignEx.getLinkType() == 2 && !z3) {
                        boolean zA = t0.a.a(this.f24426d, "market://details?id=" + campaignEx.getPackageName(), this.f24428f);
                        if (list != null) {
                            list.add("google_play");
                        }
                        if (zA) {
                            a(campaignEx, 1, 1, list);
                        }
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f24428f;
                        if (nativeTrackingListener2 != null && z10) {
                            nativeTrackingListener2.onDismissLoading(campaignEx);
                            this.f24428f.onFinishRedirection(campaignEx, null);
                        }
                        this.f24432l = true;
                        z10 = false;
                    }
                    if (z3) {
                        this.f24432l = true;
                        this.j = false;
                        z10 = false;
                    }
                }
                new Handler(Looper.getMainLooper()).post(new c(z7, z3, campaignEx));
                com.mbridge.msdk.click.e eVar = this.f24427e;
                if (eVar != null) {
                    eVar.a();
                }
                Set<String> set = f24422p;
                if (set != null && set.contains(campaignEx.getId())) {
                    NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f24428f;
                    if (nativeTrackingListener3 != null) {
                        nativeTrackingListener3.onDismissLoading(campaignEx);
                        this.f24428f.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                Set<String> set2 = f24422p;
                if (set2 != null) {
                    set2.add(campaignEx.getId());
                }
                com.mbridge.msdk.click.e eVar2 = new com.mbridge.msdk.click.e(this.f24426d);
                this.f24427e = eVar2;
                eVar2.a(this.f24423a, campaignEx, new d(campaignEx, z10, bool, list, z7));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z3, Campaign campaign) {
        new Handler(Looper.getMainLooper()).post(new e(z3, campaign));
    }

    public void a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, int i7, boolean z3) {
        if (campaignEx == null || jumpLoaderResult == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f24424b;
            com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e();
            int iS = l0.s(this.f24426d);
            eVar.e(iS);
            eVar.h(l0.a(this.f24426d, iS));
            eVar.i(campaignEx.getRequestId());
            eVar.j(campaignEx.getRequestIdNotice());
            eVar.a(i7);
            eVar.c(jCurrentTimeMillis + "");
            eVar.a(campaignEx.getId());
            eVar.f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                eVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), "utf-8"));
            }
            eVar.b((this.f24424b / 1000) + "");
            eVar.c(Integer.parseInt(campaignEx.getLandingType()));
            eVar.d(campaignEx.getLinkType());
            eVar.k(this.f24423a);
            eVar.f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                eVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), "utf-8"));
            }
            if (this.f24431i) {
                eVar.b(jumpLoaderResult.getStatusCode());
                if (!TextUtils.isEmpty(jumpLoaderResult.getHeader())) {
                    eVar.f(URLEncoder.encode(jumpLoaderResult.getHeader(), "utf-8"));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                    eVar.d(URLEncoder.encode(jumpLoaderResult.getContent(), "UTF-8"));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getExceptionMsg())) {
                    eVar.e(URLEncoder.encode(jumpLoaderResult.getExceptionMsg(), "utf-8"));
                }
            }
            if (z3) {
                this.f24429g.a("click_jump_error", eVar, this.f24423a);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(eVar);
            ArrayList<JSONObject> arrayListA = com.mbridge.msdk.foundation.entity.e.a(arrayList);
            if (arrayListA == null || arrayListA.isEmpty()) {
                return;
            }
            Iterator<JSONObject> it = arrayListA.iterator();
            while (it.hasNext()) {
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(it.next());
            }
        } catch (Throwable th) {
            p0.b("CommonClickControl", th.getMessage());
        }
    }

    public void a(Campaign campaign, String str) {
        try {
            if (!TextUtils.isEmpty(str) && campaign != null) {
                CampaignEx campaignEx = campaign instanceof CampaignEx ? (CampaignEx) campaign : null;
                if (!str.startsWith("market://") && !str.startsWith("https://play.google.com/")) {
                    com.mbridge.msdk.click.b.a(str, this.f24426d, this.f24423a, campaignEx, this.f24428f);
                    return;
                }
                if (t0.a.a(this.f24426d, str, this.f24428f) || campaignEx == null) {
                    return;
                }
                if (!TextUtils.isEmpty(campaignEx.getPackageName())) {
                    t0.a.a(this.f24426d, "market://details?id=" + campaignEx.getPackageName(), this.f24428f);
                    return;
                }
                if (b() == 2) {
                    t0.a(this.f24426d, campaignEx.getClickURL(), campaignEx, this.f24428f, new ArrayList());
                } else {
                    t0.a(this.f24426d, campaignEx.getClickURL(), this.f24428f, campaignEx, new ArrayList());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean z3) {
        a(jumpLoaderResult, campaignEx, 1, z3);
    }

    private void a(int i7, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener, List<String> list) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (i7 == 2) {
                    t0.a(this.f24426d, str, campaignEx, nativeTrackingListener, list);
                } else {
                    t0.a(this.f24426d, str, nativeTrackingListener, campaignEx, list);
                }
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonClickControl", th.getMessage(), th);
            }
        }
    }

    private boolean a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z3, int i7, List<String> list) {
        boolean z7 = true;
        boolean z10 = false;
        if (z3) {
            try {
                int i9 = Integer.parseInt(campaignEx.getLandingType());
                if (i9 == 1) {
                    t0.a(this.f24426d, jumpLoaderResult.getUrl(), this.f24428f, campaignEx, list);
                } else if (i9 == 2) {
                    t0.a(this.f24426d, jumpLoaderResult.getUrl(), campaignEx, this.f24428f, list);
                } else if (campaignEx.getPackageName() != null) {
                    if (t0.a.a(this.f24426d, "market://details?id=" + campaignEx.getPackageName(), this.f24428f)) {
                        if (list != null) {
                            try {
                                list.add("google_play");
                            } catch (Throwable th) {
                                th = th;
                                if (MBridgeConstans.DEBUG) {
                                    p0.b("CommonClickControl", th.getMessage(), th);
                                }
                                return z7;
                            }
                        }
                        a(campaignEx, 1, 1, list);
                    } else {
                        a(i7, jumpLoaderResult.getUrl(), campaignEx, this.f24428f, list);
                    }
                } else {
                    a(i7, jumpLoaderResult.getUrl(), campaignEx, this.f24428f, list);
                }
                z10 = true;
            } catch (Throwable th2) {
                th = th2;
                z7 = false;
            }
        }
        if (z10) {
            a(jumpLoaderResult, campaignEx, true);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f24428f;
            if (nativeTrackingListener == null) {
                return z10;
            }
            nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            return z10;
        }
        a(jumpLoaderResult, campaignEx, true);
        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f24428f;
        if (nativeTrackingListener2 == null || !z3) {
            return z10;
        }
        nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.mbridge.msdk.foundation.entity.CampaignEx r6, com.mbridge.msdk.click.entity.JumpLoaderResult r7, boolean r8, java.util.List<java.lang.String> r9) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L26
            boolean r8 = com.mbridge.msdk.util.b.a()     // Catch: java.lang.Throwable -> L18
            if (r8 == 0) goto L1a
            android.content.Context r8 = r5.f24426d     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = r5.f24423a     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = r6.getNoticeUrl()     // Catch: java.lang.Throwable -> L18
            int r4 = com.mbridge.msdk.foundation.same.a.f25463M     // Catch: java.lang.Throwable -> L18
            com.mbridge.msdk.click.b.a(r8, r2, r6, r3, r4)     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r6 = move-exception
            goto L4c
        L1a:
            android.content.Context r8 = r5.f24426d     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = r6.getClickURL()     // Catch: java.lang.Throwable -> L18
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r3 = r5.f24428f     // Catch: java.lang.Throwable -> L18
            com.mbridge.msdk.foundation.tools.t0.a(r8, r2, r3, r6, r9)     // Catch: java.lang.Throwable -> L18
            r1 = r0
        L26:
            r5.a(r7, r6, r0)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L37
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r8 = r5.f24428f     // Catch: java.lang.Throwable -> L18
            if (r8 == 0) goto L59
            java.lang.String r7 = r7.getUrl()     // Catch: java.lang.Throwable -> L18
            r8.onFinishRedirection(r6, r7)     // Catch: java.lang.Throwable -> L18
            goto L59
        L37:
            boolean r8 = com.mbridge.msdk.util.b.a()     // Catch: java.lang.Throwable -> L18
            if (r8 == 0) goto L40
            r5.a(r7, r6, r0)     // Catch: java.lang.Throwable -> L18
        L40:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r8 = r5.f24428f     // Catch: java.lang.Throwable -> L18
            if (r8 == 0) goto L59
            java.lang.String r7 = r7.getUrl()     // Catch: java.lang.Throwable -> L18
            r8.onRedirectionFailed(r6, r7)     // Catch: java.lang.Throwable -> L18
            goto L59
        L4c:
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r7 == 0) goto L59
            java.lang.String r7 = r6.getMessage()
            java.lang.String r8 = "CommonClickControl"
            com.mbridge.msdk.foundation.tools.p0.b(r8, r7, r6)
        L59:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.click.entity.JumpLoaderResult, boolean, java.util.List):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000c, B:6:0x0011, B:10:0x001d, B:12:0x0027, B:14:0x002d, B:18:0x0042, B:21:0x0050, B:23:0x0056, B:26:0x006a, B:28:0x006e, B:30:0x0080, B:33:0x008a, B:35:0x0094, B:37:0x009e, B:40:0x00ae, B:42:0x00bc, B:49:0x0101, B:52:0x0107, B:75:0x0177, B:77:0x0185, B:79:0x018d, B:83:0x0195, B:78:0x018a, B:44:0x00ce, B:46:0x00d8, B:48:0x00f2, B:56:0x0116, B:58:0x012d, B:61:0x0133, B:64:0x013f, B:66:0x0145, B:68:0x0149, B:70:0x014f, B:72:0x0161, B:74:0x0170, B:85:0x019f, B:87:0x01a6), top: B:91:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.mbridge.msdk.foundation.entity.CampaignEx r17, com.mbridge.msdk.click.entity.JumpLoaderResult r18, boolean r19, boolean r20, java.lang.Boolean r21, java.util.List<java.lang.String> r22) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.click.entity.JumpLoaderResult, boolean, boolean, java.lang.Boolean, java.util.List):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0017 -> B:15:0x0018). Please report as a decompilation issue!!! */
    private boolean a(int i7, String str) {
        boolean z3;
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (i7 == 2) {
            z3 = t0.a.b(str);
        } else if (!TextUtils.isEmpty(str)) {
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            this.f24426d.sendBroadcast(intent);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonClickControl", "Exception", e2);
            }
        }
    }

    private void a(CampaignEx campaignEx, int i7, int i9, List<String> list) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", Integer.valueOf(i7));
            eVar.a("result", Integer.valueOf(i9));
            if (list != null) {
                eVar.a("click_path", list.toString());
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000150", campaignEx, eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CommonClickControl", e2.getMessage());
            }
        }
    }
}
