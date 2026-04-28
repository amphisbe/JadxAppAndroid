package com.bytedance.sdk.openadsdk.VN.ZAy;

import Z1.a;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.NJ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.lU;
import com.bytedance.sdk.openadsdk.VN.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.settings.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.vodsetting.Module;
import com.kuaishou.weapon.p0.bg;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static volatile JXf ZAy;
    private String JXf;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18331pc;
    private final Set<String> ys = Collections.synchronizedSet(new HashSet());

    private String HFI() {
        if (TextUtils.isEmpty(this.f18331pc)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(pc());
            String strI = e.i(sb2, File.separator, "pregames");
            File file = new File(strI);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.f18331pc = strI;
        }
        return this.f18331pc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        Dvk.ZAy(new CjQ("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.JXf.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.VN.ed.ZAy zAyEd = com.bytedance.sdk.openadsdk.VN.ed.ZAy.ed(com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("pag_plb_config", "model", ""));
                if (zAyEd != null) {
                    JXf.this.ZAy(zAyEd, null, 0);
                }
            }
        });
    }

    private String pc() {
        if (TextUtils.isEmpty(this.ed)) {
            try {
                File file = new File(uLe.ZAy().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.ed = file.getAbsolutePath();
            } catch (Throwable th) {
                VN.JXf("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.ed;
    }

    private String ys() {
        if (TextUtils.isEmpty(this.JXf)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(pc());
            String strI = e.i(sb2, File.separator, Module.COMMON);
            File file = new File(strI);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.JXf = strI;
        }
        return this.JXf;
    }

    public void ed() {
        if (JEb.ZAy() && com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res_enable", 0) == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("pag_plb_config", "last_update_time", 0L);
            final String strZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res", "");
            long jZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res_fetch_interval", Constants.ONE_HOUR);
            if (jZAy <= 0 || jZAy > 259200000) {
                jZAy = bg.f21111s;
            }
            if (jCurrentTimeMillis < jZAy || TextUtils.isEmpty(strZAy)) {
                return;
            }
            int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res_delay_fetch_time", 0);
            if (iZAy <= 0) {
                ed(strZAy);
            } else {
                bzE.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.JXf.3
                    @Override // java.lang.Runnable
                    public void run() {
                        JXf.this.ed(strZAy);
                    }
                }, iZAy);
            }
        }
    }

    private static String JXf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return "";
        }
        return "." + str.substring(iLastIndexOf + 1);
    }

    public static JXf ZAy() {
        if (ZAy == null) {
            synchronized (JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(final String str) {
        Dvk.ZAy(new CjQ("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.JXf.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
                try {
                    edVarJXf.ed(com.bytedance.sdk.openadsdk.CjQ.pc.ZAy(edVarJXf, str));
                    com.bytedance.sdk.component.qQ.ed edVarZAy = edVarJXf.ZAy();
                    if (edVarZAy == null || !edVarZAy.HFI()) {
                        return;
                    }
                    String strPc = edVarZAy.pc();
                    com.bytedance.sdk.openadsdk.VN.ed.ZAy zAyEd = com.bytedance.sdk.openadsdk.VN.ed.ZAy.ed(strPc);
                    com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                    if (zAyEd != null) {
                        com.bytedance.sdk.openadsdk.VN.ed.ZAy zAyEd2 = com.bytedance.sdk.openadsdk.VN.ed.ZAy.ed(com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("pag_plb_config", "model", ""));
                        if (zAyEd2 != null && zAyEd.ZAy().equals(zAyEd2.ZAy())) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("pag_plb_config", "model", strPc);
                        JXf.this.ZAy(zAyEd, zAyEd2, 1);
                    }
                } catch (Exception e2) {
                    VN.JXf("PlayableResManager", e2.getMessage());
                }
            }
        });
    }

    public void ZAy(Map<String, String> map) {
        File[] fileArrListFiles;
        if (JEb.ZAy() && com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res_enable", 0) == 1) {
            String strHFI = HFI();
            if (!TextUtils.isEmpty(strHFI)) {
                File file = new File(strHFI);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            try {
                                File fileZAy = com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy(file2);
                                if (fileZAy != null && fileZAy.exists()) {
                                    map.put(file2.getName(), fileZAy.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res_delay_fetch_time", 0);
            if (iZAy <= 0) {
                JXf();
            } else {
                bzE.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.JXf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JXf.this.JXf();
                    }
                }, iZAy);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ZAy(com.bytedance.sdk.openadsdk.VN.ed.ZAy zAy, com.bytedance.sdk.openadsdk.VN.ed.ZAy zAy2, int i7) {
        List<ZAy.C0099ZAy> listJXf = null;
        ZAy(zAy.ed(), zAy2 == null ? null : zAy2.ed(), 1, i7);
        List<ZAy.C0099ZAy> listJXf2 = zAy.JXf();
        if (zAy2 != null) {
            listJXf = zAy2.JXf();
        }
        ZAy(listJXf2, listJXf, 2, i7);
    }

    private void ZAy(List<ZAy.C0099ZAy> list, List<ZAy.C0099ZAy> list2, int i7, int i9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strYs = i7 == 1 ? ys() : HFI();
        for (ZAy.C0099ZAy c0099ZAy : list) {
            String strZAy = c0099ZAy.ZAy();
            String strZAy2 = NJ.ZAy(strZAy);
            if (!TextUtils.isEmpty(strZAy2)) {
                if (i7 == 1) {
                    StringBuilder sbB = AbstractC4428f.b(strZAy2);
                    sbB.append(JXf(strZAy));
                    strZAy2 = sbB.toString();
                }
                String str = strZAy2;
                File file = new File(strYs, str);
                boolean zExists = file.exists();
                if (i9 == 1) {
                    if (zExists && list2 != null && list2.contains(c0099ZAy)) {
                        com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.JXf(file);
                    } else {
                        ZAy(strZAy, strYs, str, i7, file, zExists);
                    }
                } else if (!zExists) {
                    ZAy(strZAy, strYs, str, i7, file, zExists);
                }
            }
        }
    }

    private void ZAy(final String str, final String str2, final String str3, final int i7, final File file, final boolean z3) {
        String strConcat;
        if (this.ys.contains(str)) {
            return;
        }
        if (i7 == 2) {
            strConcat = AbstractC3879d.m(str3, ".zip");
        } else {
            strConcat = z3 ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.ys.add(str);
        com.bytedance.sdk.component.qQ.ed.ZAy zAyPc = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().pc();
        zAyPc.ed(str);
        zAyPc.ZAy(str2, strConcat);
        final com.bytedance.sdk.component.qQ.ed edVarZAy = zAyPc.ZAy();
        this.ys.remove(str);
        if (edVarZAy == null || !edVarZAy.HFI() || edVarZAy.ys() == null || !edVarZAy.ys().exists()) {
            File file2 = new File(a.m(AbstractC4428f.b(str2), File.separator, str3, bg.k));
            if (file2.exists()) {
                try {
                    file2.delete();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            return;
        }
        if (i7 == 2) {
            Dvk.ed(new CjQ("downloadZip") { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.JXf.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (z3) {
                            file.delete();
                        }
                        String str4 = str2 + File.separator + str3;
                        lU.ZAy(edVarZAy.ys().getAbsolutePath(), str4);
                        File file3 = new File(str4);
                        File fileZAy = com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy(file3);
                        if (fileZAy != null && fileZAy.exists()) {
                            com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().JXf().put(file3.getName(), fileZAy.getAbsolutePath());
                        }
                        com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ed(file3);
                    } catch (Throwable th) {
                        VN.JXf("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i7), ", url=", str);
                    }
                    try {
                        edVarZAy.ys().delete();
                    } catch (Throwable unused2) {
                    }
                }
            });
        } else if (z3) {
            file.delete();
            edVarZAy.ys().renameTo(file);
        }
    }

    public WebResourceResponse ZAy(String str) {
        if (JEb.ZAy() && com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_res_enable", 0) == 1) {
            String strZAy = NJ.ZAy(str);
            if (TextUtils.isEmpty(strZAy)) {
                return null;
            }
            String strYs = ys();
            StringBuilder sbB = AbstractC4428f.b(strZAy);
            sbB.append(JXf(str));
            File file = new File(strYs, sbB.toString());
            if (file.exists()) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                    if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                        return null;
                    }
                    return new WebResourceResponse(mimeTypeFromExtension, "UTF-8", new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
