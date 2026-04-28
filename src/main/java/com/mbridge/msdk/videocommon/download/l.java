package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f30415c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> f30417e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f30420h;
    private String j;
    private com.mbridge.msdk.videocommon.setting.c k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30423m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private k f30426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30427q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<CampaignEx> f30413a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30414b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f30416d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f30418f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> f30419g = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30421i = 3600;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f30422l = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    com.mbridge.msdk.setting.l f30424n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    com.mbridge.msdk.setting.l f30425o = null;

    public class a implements c {
        public a() {
        }

        @Override // com.mbridge.msdk.videocommon.download.c
        public void onProgress(long j, int i7) {
            if (i7 == 5 || i7 == 4) {
                l.this.f30414b = true;
                l.this.d();
            }
            if (i7 == 2) {
                l.this.f30414b = true;
            }
        }
    }

    public l(Context context, List<CampaignEx> list, String str, int i7) {
        this.f30423m = 1;
        try {
            boolean zB = j.a().b(i7);
            this.f30427q = zB;
            if (zB) {
                this.j = str;
                this.f30423m = i7;
                this.f30426p = new k(list, str, i7);
                return;
            }
        } catch (Exception unused) {
            this.f30426p = null;
            this.f30427q = false;
        }
        this.f30420h = com.mbridge.msdk.foundation.controller.c.m().d();
        List<CampaignEx> list2 = this.f30413a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.j = str;
        this.f30423m = i7;
        a(this.f30413a);
    }

    private boolean a(CampaignEx.c cVar) {
        return true;
    }

    public CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> c() {
        k kVar;
        return (!this.f30427q || (kVar = this.f30426p) == null) ? this.f30419g : kVar.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:11:0x0016, B:13:0x001f, B:16:0x0025, B:17:0x002b, B:19:0x0031, B:22:0x003a, B:23:0x0042, B:25:0x0048, B:28:0x0058, B:31:0x005f, B:33:0x0065, B:34:0x0067, B:37:0x0073, B:38:0x0083, B:40:0x0094, B:42:0x0098, B:43:0x00a0, B:44:0x00a4, B:50:0x00b9, B:52:0x00bd, B:53:0x00d1, B:55:0x00d5, B:57:0x00db, B:59:0x00df, B:61:0x00e3, B:62:0x00f7, B:64:0x00fb, B:76:0x0129, B:78:0x012e, B:80:0x0134, B:84:0x016b, B:85:0x016f, B:87:0x0174, B:91:0x017c, B:95:0x0182, B:97:0x0186, B:98:0x018f, B:100:0x0193, B:104:0x019d, B:105:0x01a1, B:107:0x01c3, B:111:0x01c9, B:113:0x01cd, B:117:0x01db, B:121:0x01e4, B:123:0x01ef, B:125:0x01f3, B:128:0x01f7, B:131:0x01fd, B:133:0x0208, B:137:0x0210, B:138:0x0215, B:144:0x0222, B:143:0x021f, B:65:0x0100, B:67:0x0104, B:71:0x0119, B:72:0x011f, B:74:0x0123, B:145:0x0227), top: B:152:0x0016, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.d():void");
    }

    public void e() {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.k();
            return;
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.f30419g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.f30419g) {
                            if (map != null) {
                                Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                                while (it.hasNext()) {
                                    com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                                    if (value != null && value.j() == 1) {
                                        value.c("playing and stop download");
                                        value.b();
                                        this.f30419g.remove(map);
                                        return;
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("UnitCacheCtroller", th.getMessage());
                }
            }
        }
    }

    public void f(CampaignEx campaignEx) {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.h(campaignEx);
            return;
        }
        List<CampaignEx> list = this.f30413a;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        a(this.f30413a);
    }

    public void b(List<CampaignEx> list) {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.a(list);
            return;
        }
        List<CampaignEx> list2 = this.f30413a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        a(this.f30413a);
    }

    private int c(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.f30425o == null) {
                    this.f30425o = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return this.f30425o.C();
            }
            if (campaignEx.getAdType() == 42) {
                return a((CampaignEx) null);
            }
            if (this.k == null) {
                this.k = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j, false);
            }
            return this.k.w();
        } catch (Throwable th) {
            p0.b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.a(aVar);
        } else {
            this.f30415c = aVar;
        }
    }

    public class b implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f30429a;

        public b(CampaignEx campaignEx) {
            this.f30429a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            if (l.this.f30415c != null) {
                l.this.f30415c.a(str);
            }
            if (l.this.f30417e == null || l.this.f30417e.size() <= 0 || this.f30429a == null) {
                return;
            }
            com.mbridge.msdk.videocommon.listener.a aVar = (com.mbridge.msdk.videocommon.listener.a) l.this.f30417e.get(this.f30429a.getRequestId() + "_" + this.f30429a.getSecondRequestIndex());
            if (aVar != null) {
                aVar.a(str);
                l.this.f30417e.remove(this.f30429a.getRequestId() + "_" + this.f30429a.getSecondRequestIndex());
            }
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            if (l.this.f30415c != null) {
                l.this.f30415c.a(str, str2);
            }
            CampaignEx campaignEx = this.f30429a;
            if (campaignEx == null || campaignEx.getRsIgnoreCheckRule() == null || this.f30429a.getRsIgnoreCheckRule().size() <= 0 || !this.f30429a.getRsIgnoreCheckRule().contains(0)) {
                if (l.this.f30417e == null || l.this.f30417e.size() <= 0 || this.f30429a == null) {
                    return;
                }
                com.mbridge.msdk.videocommon.listener.a aVar = (com.mbridge.msdk.videocommon.listener.a) l.this.f30417e.get(this.f30429a.getRequestId() + "_" + this.f30429a.getSecondRequestIndex());
                if (aVar != null) {
                    aVar.a(str, str2);
                    l.this.f30417e.remove(this.f30429a.getRequestId() + "_" + this.f30429a.getSecondRequestIndex());
                    return;
                }
                return;
            }
            p0.c("UnitCacheCtroller", "Is not check video download status");
        }
    }

    public void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.a(str, aVar);
            return;
        }
        if (this.f30417e == null) {
            this.f30417e = new ConcurrentHashMap<>();
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f30417e.put(str, aVar);
    }

    public void b() {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.a();
            return;
        }
        if (r0.a().a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.f30419g) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i7 = 0;
                    while (i7 < this.f30419g.size()) {
                        Map<String, com.mbridge.msdk.videocommon.download.a> map = this.f30419g.get(i7);
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value != null) {
                                if (jCurrentTimeMillis - value.i() > this.f30421i * 1000 && value.j() == 1) {
                                    value.c("download timeout");
                                    value.c(this.f30422l);
                                    value.b();
                                    this.f30419g.remove(map);
                                    i7--;
                                }
                                if (value.j() != 1 && value.j() != 5 && value.j() != 0) {
                                    value.b();
                                    this.f30419g.remove(map);
                                    i7--;
                                }
                            }
                        }
                        i7++;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:85|86|117|91|(1:93)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d4, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0202, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0204, code lost:
    
        com.mbridge.msdk.foundation.tools.p0.b("UnitCacheCtroller", r4.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x020e, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0213, code lost:
    
        throw r12;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r12) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.a(java.util.List):void");
    }

    private void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("cache", 1);
                eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(b(campaignEx)));
                if (b(campaignEx) == 100) {
                    eVar.a("resumed_breakpoint", "2");
                } else {
                    eVar.a("resumed_breakpoint", "1");
                }
                eVar.a("resource_type", 4);
                eVar.a("scenes", "1");
                eVar.a("url", campaignEx.getVideoUrlEncode());
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_download_start", campaignEx, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public l(Context context, CampaignEx campaignEx, String str, int i7) {
        this.f30423m = 1;
        try {
            boolean zB = j.a().b(i7);
            this.f30427q = zB;
            if (zB) {
                this.j = str;
                this.f30423m = i7;
                this.f30426p = new k(campaignEx, str, i7);
                return;
            }
        } catch (Exception unused) {
            this.f30426p = null;
            this.f30427q = false;
        }
        this.f30420h = com.mbridge.msdk.foundation.controller.c.m().d();
        List<CampaignEx> list = this.f30413a;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.j = str;
        this.f30423m = i7;
        a(this.f30413a);
    }

    private int b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return c(campaignEx);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163 A[Catch: all -> 0x0035, Exception -> 0x0038, TRY_ENTER, TryCatch #1 {Exception -> 0x0038, blocks: (B:11:0x001b, B:15:0x0027, B:32:0x0073, B:33:0x0078, B:35:0x0080, B:36:0x0090, B:38:0x0096, B:40:0x00a4, B:44:0x00b0, B:45:0x00ba, B:47:0x00c0, B:54:0x00e2, B:57:0x00ea, B:60:0x00f1, B:62:0x0101, B:63:0x0109, B:91:0x0163, B:93:0x0175, B:99:0x0186, B:101:0x018c, B:146:0x0234, B:103:0x0199, B:107:0x01a3, B:109:0x01a9, B:117:0x01b5, B:119:0x01c2, B:121:0x01cc, B:123:0x01d9, B:129:0x01ff, B:131:0x0205, B:133:0x020b, B:137:0x0216, B:145:0x022c, B:148:0x0239, B:151:0x0244, B:153:0x0248, B:155:0x0252, B:157:0x0258, B:161:0x0260, B:164:0x026a, B:166:0x0274, B:168:0x027a, B:67:0x0117, B:69:0x011d, B:71:0x0127, B:74:0x0133, B:76:0x0139, B:78:0x013f, B:79:0x0143, B:81:0x0149, B:85:0x0151, B:87:0x015b, B:23:0x003b, B:25:0x0047, B:31:0x005d, B:174:0x029b, B:29:0x0051), top: B:185:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0186 A[Catch: all -> 0x0035, Exception -> 0x0038, TRY_ENTER, TryCatch #1 {Exception -> 0x0038, blocks: (B:11:0x001b, B:15:0x0027, B:32:0x0073, B:33:0x0078, B:35:0x0080, B:36:0x0090, B:38:0x0096, B:40:0x00a4, B:44:0x00b0, B:45:0x00ba, B:47:0x00c0, B:54:0x00e2, B:57:0x00ea, B:60:0x00f1, B:62:0x0101, B:63:0x0109, B:91:0x0163, B:93:0x0175, B:99:0x0186, B:101:0x018c, B:146:0x0234, B:103:0x0199, B:107:0x01a3, B:109:0x01a9, B:117:0x01b5, B:119:0x01c2, B:121:0x01cc, B:123:0x01d9, B:129:0x01ff, B:131:0x0205, B:133:0x020b, B:137:0x0216, B:145:0x022c, B:148:0x0239, B:151:0x0244, B:153:0x0248, B:155:0x0252, B:157:0x0258, B:161:0x0260, B:164:0x026a, B:166:0x0274, B:168:0x027a, B:67:0x0117, B:69:0x011d, B:71:0x0127, B:74:0x0133, B:76:0x0139, B:78:0x013f, B:79:0x0143, B:81:0x0149, B:85:0x0151, B:87:0x015b, B:23:0x003b, B:25:0x0047, B:31:0x005d, B:174:0x029b, B:29:0x0051), top: B:185:0x001b, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.mbridge.msdk.videocommon.download.a b(int r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.b(int, boolean):com.mbridge.msdk.videocommon.download.a");
    }

    private boolean d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private void a() {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.f30419g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i7 = 0;
                    while (i7 < this.f30419g.size()) {
                        try {
                            Map<String, com.mbridge.msdk.videocommon.download.a> map = this.f30419g.get(i7);
                            Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                                if (value != null && value.c() != null && value.o()) {
                                    value.t();
                                    this.f30419g.remove(map);
                                    i7--;
                                }
                            }
                            i7++;
                        } finally {
                        }
                    }
                }
            } catch (Throwable unused) {
                p0.b("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0193 A[Catch: all -> 0x00c1, Exception -> 0x0138, TryCatch #1 {all -> 0x00c1, blocks: (B:11:0x0025, B:12:0x002a, B:14:0x0032, B:15:0x0042, B:17:0x0048, B:19:0x0056, B:22:0x0065, B:23:0x006f, B:25:0x0075, B:28:0x007f, B:30:0x0089, B:32:0x0093, B:34:0x00a1, B:36:0x00af, B:38:0x00b9, B:48:0x00de, B:51:0x00e6, B:54:0x00f0, B:56:0x0100, B:58:0x010c, B:94:0x0184, B:96:0x0193, B:98:0x0199, B:100:0x01a8, B:102:0x01b0, B:104:0x01ba, B:106:0x01c1, B:108:0x01c7, B:110:0x01cb, B:114:0x01cf, B:116:0x01d8, B:118:0x01de, B:120:0x01e8, B:122:0x01f6, B:143:0x0247, B:147:0x0250, B:149:0x0254, B:151:0x025e, B:153:0x0264, B:156:0x026c, B:186:0x02ce, B:187:0x02d1, B:170:0x0293, B:172:0x029d, B:174:0x02a3, B:176:0x02a9, B:139:0x0231, B:61:0x011a, B:63:0x0120, B:65:0x012a, B:73:0x013e, B:75:0x0144, B:77:0x014a, B:78:0x0150, B:80:0x0156, B:82:0x015c, B:84:0x0163, B:86:0x016d, B:88:0x0173), top: B:203:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.mbridge.msdk.videocommon.download.a> a(java.lang.String r26, int r27, boolean r28, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r29, boolean r30, com.mbridge.msdk.foundation.same.report.metrics.e r31) {
        /*
            Method dump skipped, instruction units count: 753
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.a(java.lang.String, int, boolean, java.util.List, boolean, com.mbridge.msdk.foundation.same.report.metrics.e):java.util.List");
    }

    private boolean b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !d(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
            return z0.b(H5DownLoadManager.getInstance().getH5ResAddress(str)) || z0.b(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str));
        }
        p0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
        return true;
    }

    public void b(String str) {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            kVar.c(str);
            return;
        }
        try {
            synchronized (this.f30419g) {
                try {
                    if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.f30419g) != null && copyOnWriteArrayList.size() > 0) {
                        for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.f30419g) {
                            if (map != null) {
                                for (Map.Entry<String, com.mbridge.msdk.videocommon.download.a> entry : map.entrySet()) {
                                    if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                        this.f30419g.remove(map);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("UnitCacheCtroller", e2.getMessage());
            }
        }
    }

    public boolean a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            CampaignEx campaignEx = list.get(i7);
            if (campaignEx == null || !a(new com.mbridge.msdk.videocommon.download.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, str, this.f30422l), b(campaignEx), false) || !a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i7) {
        long jH = aVar.h();
        long jE = aVar.e();
        if (TextUtils.isEmpty(aVar.d())) {
            p0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i7 == 0) {
            if (aVar.c() != null && !TextUtils.isEmpty(aVar.c().getVideoUrlEncode())) {
                return true;
            }
        } else if (jE > 0 && jH * 100 >= jE * ((long) i7)) {
            if (i7 != 100 || aVar.j() == 5) {
                return true;
            }
            aVar.b();
            return false;
        }
        return false;
    }

    public static boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i7, boolean z3) {
        long jH = aVar.h();
        long jE = aVar.e();
        if (TextUtils.isEmpty(aVar.d())) {
            p0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx campaignExC = aVar.c();
        if (campaignExC != null) {
            if (campaignExC.getRsIgnoreCheckRule() != null && campaignExC.getRsIgnoreCheckRule().size() > 0 && campaignExC.getRsIgnoreCheckRule().contains(0)) {
                p0.c("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (campaignExC.getIsTimeoutCheckVideoStatus() == 1 && campaignExC.getVideoCheckType() == 1) {
                return true;
            }
            if (z3 && campaignExC.getVideoCheckType() == 1) {
                if (i7 == 0) {
                    return true;
                }
                if ((jE != 0 || jH != 0) && jH >= ((long) (i7 / 100)) * jE) {
                    campaignExC.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return a(aVar, i7);
    }

    private boolean a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !u0.l(str)) || z0.a(str) || b(str, campaignEx);
            }
            p0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            p0.b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    private boolean a(int i7, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
            p0.c("UnitCacheCtroller", "Is not check template download status");
            return true;
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0) {
            p0.a("UnitCacheCtroller", "check template 下载情况：" + H5DownLoadManager.getInstance().getH5ResAddress(str));
            if (H5DownLoadManager.getInstance().getH5ResAddress(str) == null) {
                return false;
            }
        }
        return true;
    }

    public com.mbridge.msdk.videocommon.download.a a(int i7, boolean z3) {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            return kVar.d();
        }
        try {
            return b(i7, z3);
        } catch (Throwable th) {
            p0.b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public com.mbridge.msdk.videocommon.download.a a(String str) {
        k kVar;
        if (this.f30427q && (kVar = this.f30426p) != null) {
            return kVar.a(str);
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.f30419g;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                try {
                    for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.f30419g) {
                        if (map != null && map.containsKey(str)) {
                            return map.get(str);
                        }
                    }
                } catch (Throwable unused) {
                    p0.b("UnitCacheCtroller", "failed to get campaignTast by cid");
                }
                return null;
            } finally {
            }
        }
    }

    private boolean a(CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList) {
        try {
            for (Map<String, com.mbridge.msdk.videocommon.download.a> map : copyOnWriteArrayList) {
                if (map != null) {
                    Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().j() == 1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private int a(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.setting.l lVar = this.f30424n;
            if (lVar != null) {
                return lVar.C();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("UnitCacheCtroller", e2.getMessage());
            }
        }
        return 100;
    }
}
