package com.mbridge.msdk.interstitial.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.interstitial.controller.a;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.ss.ttm.player.MediaPlayer;
import com.vungle.ads.internal.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a.b f26068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f26069i;
    private Handler j;

    /* JADX INFO: renamed from: com.mbridge.msdk.interstitial.adapter.a$a, reason: collision with other inner class name */
    public class HandlerC0226a extends Handler {
        public HandlerC0226a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            Object obj2;
            try {
                int i7 = message.what;
                if (i7 != 3) {
                    if (i7 == 4 && a.this.f26068h != null && (obj2 = message.obj) != null && (obj2 instanceof String)) {
                        a.this.f26068h.a(a.this.f26065e, (String) obj2);
                    }
                } else if (a.this.f26068h != null && (obj = message.obj) != null && (obj instanceof String)) {
                    a.this.f26068h.b(a.this.f26065e, (String) obj);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public class b extends com.mbridge.msdk.interstitial.request.b {
        public b() {
        }

        @Override // com.mbridge.msdk.interstitial.request.b
        public void a(CampaignUnit campaignUnit) {
            try {
                a.this.a(campaignUnit);
            } catch (Exception e2) {
                e2.printStackTrace();
                a.this.b("can't show because unknow error");
                a.this.m();
            }
        }

        @Override // com.mbridge.msdk.interstitial.request.b
        public void b(int i7, String str) {
            p0.b("IntersAdapter", str);
            a.this.b(str);
            a.this.m();
        }
    }

    public class c extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f26073b;

        public c(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.f26072a = campaignEx;
            this.f26073b = context;
        }

        @Override // com.mbridge.msdk.foundation.same.c.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(str, cVar, this.f26072a, this.f26073b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f26075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f26076b;

        public d(List list, List list2) {
            this.f26075a = list;
            this.f26076b = list2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = this.f26075a;
            if (list == null || list.size() <= 0) {
                a.this.b("no ads available");
            } else {
                a aVar = a.this;
                aVar.a(aVar.f26062b, (List<CampaignEx>) a.this.a((List<CampaignEx>) this.f26075a));
                CampaignEx campaignEx = (CampaignEx) this.f26075a.get(0);
                a.this.c(campaignEx != null ? campaignEx.getRequestId() : "");
            }
            j.a(g.a(a.this.f26061a)).a();
            List list2 = this.f26076b;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            a.this.c((List<CampaignEx>) this.f26076b);
        }
    }

    public a(Context context, String str, String str2, String str3, boolean z3) {
        this.f26061a = context;
        this.f26062b = str;
        this.f26063c = str2;
        this.f26067g = str3;
        this.f26065e = z3;
        l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), str);
        this.f26069i = lVarE;
        if (lVarE == null) {
            this.f26069i = l.h(this.f26062b);
        }
        i();
    }

    private int g() {
        try {
            Map<String, Integer> map = com.mbridge.msdk.interstitial.controller.a.f26083q;
            int iIntValue = (TextUtils.isEmpty(this.f26062b) || map == null || !map.containsKey(this.f26062b)) ? 1 : map.get(this.f26062b).intValue();
            if (iIntValue <= 0) {
                return 1;
            }
            return iIntValue;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    private String h() {
        try {
            if (!TextUtils.isEmpty(com.mbridge.msdk.interstitial.controller.a.f26081o)) {
                return com.mbridge.msdk.interstitial.controller.a.f26081o;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private void i() {
        this.j = new HandlerC0226a(Looper.getMainLooper());
    }

    private e l() {
        String strB = com.mbridge.msdk.foundation.controller.c.m().b();
        String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.c.m().b() + com.mbridge.msdk.foundation.controller.c.m().c());
        int i7 = this.f26065e ? 3 : 2;
        this.f26066f = 1;
        if (this.f26069i.e() > 0) {
            this.f26066f = this.f26069i.e();
        }
        int iF = this.f26069i.f() > 0 ? this.f26069i.f() : 1;
        String strA = com.mbridge.msdk.foundation.same.buffer.b.a(this.f26062b, Constants.PLACEMENT_TYPE_INTERSTITIAL);
        this.f26064d = b();
        String strH = h();
        if (TextUtils.isEmpty(this.f26067g)) {
            this.f26067g = "0";
        }
        e eVar = new e();
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.APP_ID, strB);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f26062b);
        if (!TextUtils.isEmpty(this.f26063c)) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.PLACEMENT_ID, this.f26063c);
        }
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "sign", md5);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "category", this.f26067g);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "req_type", i7 + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ad_num", iF + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "tnum", this.f26066f + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, e.f25663g, strA);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, e.f25664h, c());
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, e.f25665i, strH);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ad_type", "279");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "offset", this.f26064d + "");
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            if (TextUtils.isEmpty(this.f26062b)) {
                return;
            }
            com.mbridge.msdk.interstitial.controller.a.a(this.f26062b, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void n() {
        try {
            this.f26064d += this.f26066f;
            if (this.f26064d > g()) {
                this.f26064d = 0;
            }
            if (TextUtils.isEmpty(this.f26062b)) {
                return;
            }
            com.mbridge.msdk.interstitial.controller.a.a(this.f26062b, this.f26064d);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean f() {
        return this.f26065e;
    }

    public void j() {
        if (this.f26061a == null) {
            b("context is null");
            return;
        }
        if (TextUtils.isEmpty(this.f26062b)) {
            b("unitid is null");
            return;
        }
        l lVar = this.f26069i;
        if (lVar == null) {
            b("unitSetting is null please call load");
            return;
        }
        if (lVar.f() <= 0) {
            b("controller don't request ad");
            return;
        }
        a();
        List<CampaignEx> listE = e();
        if (listE == null || listE.size() <= 0) {
            k();
        } else {
            CampaignEx campaignEx = listE.get(0);
            c(campaignEx != null ? campaignEx.getRequestId() : "");
        }
    }

    public void k() {
        try {
            if (this.f26061a == null) {
                b("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f26062b)) {
                b("unitid is null");
                return;
            }
            if (this.f26069i == null) {
                b("unitSetting is null please call load");
                return;
            }
            e eVarL = l();
            if (eVarL == null) {
                b("request parameter is null");
                return;
            }
            String strD = u0.d(this.f26062b);
            if (!TextUtils.isEmpty(strD)) {
                eVarL.a("j", strD);
            }
            com.mbridge.msdk.interstitial.request.a aVar = new com.mbridge.msdk.interstitial.request.a(this.f26061a);
            b bVar = new b();
            bVar.setUnitId(this.f26062b);
            bVar.setPlacementId(this.f26063c);
            bVar.setAdType(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS);
            aVar.choiceV3OrV5BySetting(1, eVarL, bVar, "", 30000L);
        } catch (Exception e2) {
            e2.printStackTrace();
            b("can't show because unknow error");
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (this.j != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = str;
            messageObtain.what = 3;
            this.j.sendMessage(messageObtain);
        }
    }

    private List<CampaignEx> e() {
        try {
            if (com.mbridge.msdk.interstitial.cache.a.a() != null) {
                return com.mbridge.msdk.interstitial.cache.a.a().a(this.f26062b, 1);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public CampaignEx d() {
        try {
            if (TextUtils.isEmpty(this.f26062b)) {
                return null;
            }
            a();
            List<CampaignEx> listE = e();
            if (listE != null && listE.size() > 0) {
                for (int i7 = 0; i7 < listE.size(); i7++) {
                    CampaignEx campaignEx = listE.get(i7);
                    if (campaignEx != null && (!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || !TextUtils.isEmpty(campaignEx.getMraid()))) {
                        return campaignEx;
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.j != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 4;
                this.j.sendMessage(messageObtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, List<CampaignEx> list) {
        if (com.mbridge.msdk.interstitial.cache.a.a() != null) {
            com.mbridge.msdk.interstitial.cache.a.a().a(str, list);
        }
    }

    private String c() {
        String strA;
        strA = "";
        try {
            JSONArray jSONArrayB = u0.b(this.f26061a, this.f26062b);
            strA = jSONArrayB.length() > 0 ? u0.a(jSONArrayB) : "";
            p0.c("IntersAdapter", "get excludes:" + strA);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return strA;
    }

    private void a() {
        try {
            if (com.mbridge.msdk.interstitial.cache.a.a() != null) {
                com.mbridge.msdk.setting.g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (gVarD == null) {
                    gVarD = h.b().a();
                }
                com.mbridge.msdk.interstitial.cache.a.a().a(gVarD.Z() * 1000, this.f26062b);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private List<CampaignEx> b(List<CampaignEx> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int iE = this.f26069i.e();
                    for (int i7 = 0; i7 < list.size() && i7 < this.f26066f && arrayList.size() < iE; i7++) {
                        CampaignEx campaignEx = list.get(i7);
                        int i9 = 1;
                        if ((campaignEx == null || campaignEx.getOfferType() != 1 || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && campaignEx != null && ((!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || campaignEx.isMraid()) && campaignEx.getOfferType() != 99)) {
                            if (u0.c(campaignEx)) {
                                if (!u0.c(this.f26061a, campaignEx.getPackageName())) {
                                    i9 = 2;
                                }
                                campaignEx.setRtinsType(i9);
                            }
                            if (com.mbridge.msdk.foundation.same.c.b(this.f26061a, campaignEx)) {
                                arrayList.add(campaignEx);
                            } else {
                                u0.a(this.f26062b, campaignEx, com.mbridge.msdk.foundation.same.a.f25496x);
                            }
                            a(campaignEx, null, this.f26061a, null);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<CampaignEx> list) {
        if (this.f26061a == null || list == null || list.size() == 0) {
            return;
        }
        j jVarA = j.a(g.a(this.f26061a));
        for (int i7 = 0; i7 < list.size(); i7++) {
            CampaignEx campaignEx = list.get(i7);
            if (campaignEx != null && jVarA != null && !jVarA.a(campaignEx.getId())) {
                com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                gVar.a(campaignEx.getId());
                gVar.b(campaignEx.getFca());
                gVar.c(campaignEx.getFcb());
                gVar.a(0);
                gVar.d(0);
                gVar.a(System.currentTimeMillis());
                jVarA.b(gVar);
            }
        }
    }

    public void a(a.b bVar) {
        this.f26068h = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit) {
        if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
            ArrayList<CampaignEx> ads = campaignUnit.getAds();
            List<CampaignEx> listB = b(ads);
            a(campaignUnit.getSessionId());
            n();
            a(ads, listB);
            return;
        }
        b("no server ads available");
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.f26061a, cVar, new c(campaignEx, context, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(List<CampaignEx> list, List<CampaignEx> list2) {
        new Thread(new d(list2, list)).start();
    }

    private int b() {
        int i7 = 0;
        try {
            int iA = !TextUtils.isEmpty(this.f26062b) ? com.mbridge.msdk.interstitial.controller.a.a(this.f26062b) : 0;
            if (iA <= g()) {
                i7 = iA;
            }
            p0.c("IntersAdapter", "getCurrentOffset:" + i7);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CampaignEx> a(List<CampaignEx> list) throws Throwable {
        FileOutputStream fileOutputStream;
        ArrayList arrayList = new ArrayList(list.size());
        for (CampaignEx campaignEx : list) {
            if (campaignEx.isMraid() && !TextUtils.isEmpty(campaignEx.getMraid())) {
                com.mbridge.msdk.foundation.same.report.g.a("m_download_start", campaignEx, "", this.f26062b, "5");
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        String strB = com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(b1.b(campaignEx.getMraid()));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        File file = new File(strB, md5.concat(".html"));
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            String strB2 = com.mbridge.msdk.setting.util.a.a().b();
                            if (!TextUtils.isEmpty(strB2)) {
                                sb2.append("<script>");
                                sb2.append(strB2);
                                sb2.append("</script>");
                            }
                            sb2.append(campaignEx.getMraid());
                            fileOutputStream.write(sb2.toString().getBytes());
                            fileOutputStream.flush();
                            campaignEx.setMraid(file.getAbsolutePath());
                            com.mbridge.msdk.foundation.same.report.g.a("m_download_end", campaignEx, "", this.f26062b, "5");
                            try {
                                fileOutputStream.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } catch (Exception e10) {
                            e = e10;
                            fileOutputStream2 = fileOutputStream;
                            e.printStackTrace();
                            campaignEx.setMraid("");
                            com.mbridge.msdk.foundation.same.report.g.a("m_download_end", campaignEx, e.getMessage(), this.f26062b, "5");
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
                File file2 = new File(campaignEx.getMraid());
                if (!file2.exists() || !file2.isFile() || !file2.canRead()) {
                    b("mraid resource write fail");
                }
            }
            arrayList.add(campaignEx);
        }
        return arrayList;
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        p0.c("IntersAdapter", "onload sessionId:" + str);
        com.mbridge.msdk.interstitial.controller.a.f26081o = str;
    }
}
