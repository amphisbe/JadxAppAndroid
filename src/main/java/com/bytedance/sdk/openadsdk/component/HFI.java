package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.component.ys.CjQ;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.cMH;
import com.bytedance.sdk.component.ys.par;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.ZAy;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.RMZ;
import com.bytedance.sdk.openadsdk.core.model.Vgq;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.nZD;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.bytedance.sdk.openadsdk.utils.uLe;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private static volatile HFI JXf = null;
    private static String ZAy = "/openad_image_cache";
    private static String ed = "openad_image_cache";
    private final Context HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.ed.ed f18397pc;
    private final Map<String, AtomicInteger> qQ = new ConcurrentHashMap();
    private final lw<com.bytedance.sdk.openadsdk.pc.ZAy> ys;

    public interface JXf {
        void ZAy(Object obj);
    }

    public interface ZAy {
        void ZAy();

        void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar);
    }

    public interface ed {
        void ZAy();

        void ZAy(int i7, String str);
    }

    private HFI(Context context) {
        if (context != null) {
            this.HFI = context.getApplicationContext();
        } else {
            this.HFI = uLe.ZAy();
        }
        this.f18397pc = new com.bytedance.sdk.openadsdk.ed.ed(10, 8, true);
        this.ys = uLe.JXf();
        if (com.bytedance.sdk.openadsdk.JEb.pc.ed()) {
            ZAy = e.i(new StringBuilder(), ZAy, "_p");
            ed = e.i(new StringBuilder(), ed, "_p");
        }
        com.bytedance.sdk.openadsdk.common.ZAy.ZAy("tt_openad_materialMeta_new", new ZAy.C0105ZAy("tt_openad_materialMeta_new") { // from class: com.bytedance.sdk.openadsdk.component.HFI.1
            @Override // com.bytedance.sdk.openadsdk.common.ZAy.C0105ZAy
            public String ZAy(String str) {
                return "tt_openad_materialMeta_new";
            }

            @Override // com.bytedance.sdk.openadsdk.common.ZAy.C0105ZAy
            public String ed(String str) {
                return com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.ZAy.C0105ZAy
            public void ZAy(AdSlot adSlot, String str, String str2) {
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad_materialMeta_new", "material".concat(String.valueOf(adSlot.getCodeId())), str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.qQ.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.qQ.put(adSlot.getCodeId(), atomicInteger);
    }

    public void HFI(int i7) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad_materialMeta_new", "material".concat(String.valueOf(i7)));
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad_materialMeta", "material".concat(String.valueOf(i7)));
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "material_expiration_time".concat(String.valueOf(i7)));
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "video_has_cached".concat(String.valueOf(i7)));
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "image_has_cached".concat(String.valueOf(i7)));
    }

    public hjQ pc(int i7) {
        hjQ hjqYs = ys(i7);
        long jZAy = com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "material_expiration_time".concat(String.valueOf(i7)), -1L);
        if (System.currentTimeMillis() / 1000 < jZAy && hjqYs != null) {
            return hjqYs;
        }
        if (hjqYs == null && jZAy == -1) {
            return null;
        }
        HFI(i7);
        if (hjqYs == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(hjqYs);
        return null;
    }

    public hjQ ys(int i7) {
        String strEd = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("tt_openad_materialMeta", "material".concat(String.valueOf(i7)), null);
        if (!TextUtils.isEmpty(strEd)) {
            try {
                JSONObject jSONObjectZAy = uLe.JXf().ZAy(new JSONObject(strEd));
                if (jSONObjectZAy == null || !jSONObjectZAy.has("creatives")) {
                    return com.bytedance.sdk.openadsdk.core.ed.ZAy(jSONObjectZAy);
                }
                return null;
            } catch (Exception e2) {
                VN.JXf("TTAppOpenAdCacheManager", e2.getMessage());
            }
        }
        return null;
    }

    public String JXf(int i7) {
        String strEd = com.bytedance.sdk.openadsdk.common.ZAy.ZAy("tt_openad_materialMeta_new").ed(String.valueOf(i7));
        long jZAy = com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "material_expiration_time".concat(String.valueOf(i7)), -1L);
        if (System.currentTimeMillis() / 1000 < jZAy) {
            return strEd;
        }
        if (jZAy == -1) {
            return null;
        }
        HFI(i7);
        ZAy(strEd);
        return null;
    }

    public static HFI ZAy(Context context) {
        if (JXf == null) {
            synchronized (HFI.class) {
                try {
                    if (JXf == null) {
                        JXf = new HFI(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return JXf;
    }

    private void ed(final hjQ hjq, final AdSlot adSlot, final RMZ rmz, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        final int iMwh = hjq.mwh();
        ZAy(hjq, rmz, new ZAy() { // from class: com.bytedance.sdk.openadsdk.component.HFI.10
            @Override // com.bytedance.sdk.openadsdk.component.HFI.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar) {
                com.bytedance.sdk.openadsdk.component.ys.ZAy zAy2 = new com.bytedance.sdk.openadsdk.component.ys.ZAy(iMwh, hjq, zAy);
                HFI.this.ZAy(zAy2);
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(zAy2.ed(), 1, rmz);
                HFI.this.ed(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.HFI.ZAy
            public void ZAy() {
                HFI.this.ed(adSlot);
            }
        });
    }

    public void ed(int i7) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "image_has_cached".concat(String.valueOf(i7)), Boolean.TRUE);
    }

    private int JXf(AdSlot adSlot) {
        StringBuilder sb2 = new StringBuilder("material_expiration_time");
        sb2.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", sb2.toString(), -1L) == -1 ? 0 : 1;
    }

    public String ed() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return e.i(AbstractC4428f.c(name, "/"), ed, "/");
        }
        return e.i(AbstractC4428f.c(name, "/"), ZAy, "/");
    }

    public static void ZAy(hjQ hjq, JXf jXf) {
        ZAy(hjq, jXf, 0);
    }

    public static void ZAy(hjQ hjq, final JXf jXf, final int i7) {
        String strCMH = hjq.JA().cMH();
        if (TextUtils.isEmpty(strCMH)) {
            return;
        }
        cMH cmhPc = com.bytedance.sdk.openadsdk.JEb.pc.ZAy(strCMH).ZAy(hjq.JA().JXf()).ed(hjq.JA().ed()).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy()));
        if (i7 > 0) {
            cmhPc.JXf(2).ZAy(new CjQ() { // from class: com.bytedance.sdk.openadsdk.component.HFI.5
                @Override // com.bytedance.sdk.component.ys.CjQ
                public Bitmap ZAy(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(uLe.ZAy(), bitmap, i7);
                }
            });
        } else {
            cmhPc.JXf(1);
        }
        cmhPc.ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, strCMH, new NJ() { // from class: com.bytedance.sdk.openadsdk.component.HFI.6
            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(int i9, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(par parVar) {
                JXf jXf2;
                if (parVar == null || parVar.ed() == null || parVar.JXf() == null || (jXf2 = jXf) == null) {
                    return;
                }
                jXf2.ZAy(parVar.ed());
            }
        }));
    }

    public void ZAy(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.qQ.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (atomicInteger.get() + JXf(adSlot) > 0) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.qQ.put(adSlot.getCodeId(), atomicInteger);
        final RMZ rmz = new RMZ();
        rmz.ZAy(OB.ed());
        Vgq vgq = new Vgq();
        vgq.par = rmz;
        vgq.f18545pc = 2;
        vgq.JEb = 2;
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            this.ys.ZAy(adSlot, vgq, 3, (com.bytedance.sdk.openadsdk.core.VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.HFI.7
                @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(int i7, String str) {
                    HFI.this.ed(adSlot);
                }

                @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                    HFI.this.ZAy(zAy, jXf, adSlot, rmz);
                }
            });
        } else {
            this.ys.ZAy(adSlot, vgq, 3, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.HFI.8
                @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(int i7, String str) {
                    HFI.this.ed(adSlot);
                }

                @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                    HFI.this.ZAy(zAy, jXf, adSlot, rmz);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf, AdSlot adSlot, RMZ rmz) {
        if (zAy != null && zAy.pc() != null && !zAy.pc().isEmpty()) {
            hjQ hjq = zAy.pc().get(0);
            if (hjq != null && hjq.zJF()) {
                com.bytedance.sdk.openadsdk.component.ys.ZAy zAy2 = new com.bytedance.sdk.openadsdk.component.ys.ZAy(hjq.mwh(), hjq, zAy);
                ZAy(zAy2);
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(zAy2.ed(), 1, rmz);
                ed(adSlot);
                return;
            }
            if (hjQ.ys(hjq)) {
                ZAy(hjq, adSlot, rmz, zAy);
                return;
            } else {
                ed(hjq, adSlot, rmz, zAy);
                return;
            }
        }
        jXf.ZAy(-3);
        jXf.JXf(2);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
    }

    private void ZAy(final hjQ hjq, final AdSlot adSlot, final RMZ rmz, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        final int iMwh = hjq.mwh();
        ZAy(hjq, adSlot, rmz, new ed() { // from class: com.bytedance.sdk.openadsdk.component.HFI.9
            @Override // com.bytedance.sdk.openadsdk.component.HFI.ed
            public void ZAy() {
                com.bytedance.sdk.openadsdk.component.ys.ZAy zAy2 = new com.bytedance.sdk.openadsdk.component.ys.ZAy(iMwh, hjq, zAy);
                HFI.this.ZAy(zAy2);
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(zAy2.ed(), 1, rmz);
                HFI.this.ed(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.HFI.ed
            public void ZAy(int i7, String str) {
                HFI.this.ed(adSlot);
            }
        });
    }

    public void ZAy(final hjQ hjq, AdSlot adSlot, final RMZ rmz, final ed edVar) {
        final OB obEd = OB.ed();
        final int iMwh = hjq.mwh();
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
        String strPar = edVarJA.par();
        String strBzE = edVarJA.bzE();
        if (TextUtils.isEmpty(strBzE)) {
            strBzE = com.bytedance.sdk.component.utils.ys.ZAy(strPar);
        }
        final File fileZAy = com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy(strBzE);
        if (fileZAy.exists()) {
            com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy(fileZAy);
            ZAy(iMwh);
            long jPc = obEd.pc();
            if (rmz != null) {
                rmz.ZAy(jPc);
                rmz.ZAy(1);
            }
            edVar.ZAy();
            ZAy(hjq, (JXf) null);
            return;
        }
        if (uLe.pc().ycf(String.valueOf(iMwh)) && !YF.pc(uLe.ZAy())) {
            edVar.ZAy(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(fileZAy.getParent(), hjq);
        edVarZAy.ZAy("material_meta", hjq);
        edVarZAy.ZAy("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new ZAy.InterfaceC0046ZAy() { // from class: com.bytedance.sdk.openadsdk.component.HFI.11
            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
                HFI.this.ZAy(iMwh);
                long jPc2 = obEd.pc();
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ed(hjq, jPc2, true);
                RMZ rmz2 = rmz;
                if (rmz2 != null) {
                    rmz2.ZAy(jPc2);
                    rmz.ZAy(2);
                }
                edVar.ZAy();
                HFI.ZAy(hjq, (JXf) null);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
            public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
                long jPc2 = obEd.pc();
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ed(hjq, jPc2, false);
                RMZ rmz2 = rmz;
                if (rmz2 != null) {
                    rmz2.ZAy(jPc2);
                }
                edVar.ZAy(i7, str);
                try {
                    if (fileZAy.exists() && fileZAy.isFile()) {
                        com.bytedance.sdk.component.utils.qQ.JXf(fileZAy);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void ZAy(final hjQ hjq, final RMZ rmz, final ZAy zAy) {
        final OB obEd = OB.ed();
        final int iMwh = hjq.mwh();
        com.bytedance.sdk.openadsdk.core.model.YF yf = hjq.sSc().get(0);
        String strQQ = yf.qQ();
        String strZAy = yf.ZAy();
        int iEd = yf.ed();
        int iJXf = yf.JXf();
        String strZAy2 = TextUtils.isEmpty(strQQ) ? com.bytedance.sdk.component.utils.ys.ZAy(strZAy) : strQQ;
        if (TextUtils.isEmpty(strZAy2)) {
            if (zAy != null) {
                zAy.ZAy();
                return;
            }
            return;
        }
        File fileEd = com.bytedance.sdk.openadsdk.component.qQ.ZAy.ed(strZAy2);
        if (ZAy(strZAy, strQQ)) {
            ed(iMwh);
            long jPc = obEd.pc();
            if (rmz != null) {
                rmz.ZAy(jPc);
                rmz.ZAy(1);
            }
            zAy.ZAy(null);
            return;
        }
        com.bytedance.sdk.openadsdk.utils.uLe.ZAy(new com.bytedance.sdk.openadsdk.YF.ZAy(strZAy, yf.qQ()), iEd, iJXf, new uLe.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.HFI.12
            @Override // com.bytedance.sdk.openadsdk.utils.uLe.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar) {
                if (!edVar.ys()) {
                    com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(hjq, obEd.pc(), false);
                    zAy.ZAy();
                    return;
                }
                HFI.this.ed(iMwh);
                long jPc2 = obEd.pc();
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(hjq, jPc2, true);
                RMZ rmz2 = rmz;
                if (rmz2 != null) {
                    rmz2.ZAy(jPc2);
                    rmz.ZAy(2);
                }
                zAy.ZAy(edVar);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.uLe.ZAy
            public void ZAy() {
                com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(hjq, obEd.pc(), false);
                zAy.ZAy();
            }
        }, fileEd.getParent());
    }

    public void ZAy(int i7) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "video_has_cached".concat(String.valueOf(i7)), Boolean.TRUE);
    }

    public void ZAy(final com.bytedance.sdk.openadsdk.component.ys.ZAy zAy) {
        bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.HFI.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (zAy.ed() == null || hjQ.qQ(zAy.ed()) || zAy.ed().PU()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad", "material_expiration_time" + zAy.ZAy(), Long.valueOf(zAy.ed().wiN()));
                    if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
                        com.bytedance.sdk.openadsdk.common.ZAy.ZAy("tt_openad_materialMeta_new").ZAy(zAy.ed().qzz(), zAy.JXf());
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad_materialMeta", "material" + zAy.ZAy(), com.bytedance.sdk.component.utils.ZAy.ZAy(zAy.ed().Hfu()).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void ZAy(final String str) {
        Dvk.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("opencache") { // from class: com.bytedance.sdk.openadsdk.component.HFI.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.ZAy zAyEd;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("cypher")) {
                        jSONObject = com.bytedance.sdk.openadsdk.core.uLe.JXf().ZAy(jSONObject);
                    }
                    if (jSONObject == null || !jSONObject.has("creatives") || (zAyEd = com.bytedance.sdk.openadsdk.core.model.ZAy.ed(jSONObject)) == null || !zAyEd.ys()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(zAyEd.HFI());
                } catch (Throwable unused) {
                }
            }
        });
    }

    public String ZAy(hjQ hjq) {
        if (hjq != null && hjq.JA() != null && !TextUtils.isEmpty(hjq.JA().par())) {
            String strPar = hjq.JA().par();
            String strBzE = hjq.JA().bzE();
            if (TextUtils.isEmpty(strBzE)) {
                strBzE = com.bytedance.sdk.component.utils.ys.ZAy(strPar);
            }
            File fileZAy = com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy(strBzE);
            if (fileZAy.exists() && fileZAy.isFile()) {
                return fileZAy.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean ZAy(String str, String str2) {
        boolean z3;
        File file;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.ys.ZAy(str);
            }
            File fileEd = com.bytedance.sdk.openadsdk.component.qQ.ZAy.ed(str2);
            InputStream inputStreamZAy = com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str, str2);
            if (inputStreamZAy != null) {
                try {
                    inputStreamZAy.close();
                } catch (IOException e2) {
                    VN.JXf("TTAppOpenAdCacheManager", e2.getMessage());
                }
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                if (com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str, str2, fileEd.getParent())) {
                    return true;
                }
                if (com.bytedance.sdk.openadsdk.JEb.pc.ed()) {
                    file = new File(fileEd.getPath());
                } else {
                    file = new File(fileEd.getPath() + ".0");
                }
                if (file.exists()) {
                    return true;
                }
            }
            return z3;
        } catch (Exception e10) {
            VN.JXf("TTAppOpenAdCacheManager", e10.getMessage());
            return false;
        }
    }

    public void ZAy() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad_materialMeta_new");
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.HFI.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.HFI.4
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains(HFI.ed) || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.qQ.JXf(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
