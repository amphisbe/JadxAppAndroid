package com.bytedance.sdk.openadsdk.core.par.JXf;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.ys;
import com.bytedance.sdk.openadsdk.core.par.ZAy.ed;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import m.AbstractC3879d;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static final List<String> ZAy = Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_H263);
    private static final ConcurrentHashMap<String, Boolean> ed = new ConcurrentHashMap<>();

    private static double ed(String str) {
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1664118616) {
            return (iHashCode == 1331848029 && str.equals(MimeTypes.VIDEO_MP4)) ? 1.5d : 1.0d;
        }
        str.equals(MimeTypes.VIDEO_H263);
        return 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(hjQ hjq, File file, ys.ZAy zAy, long j) throws Throwable {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys(uLe.ZAy(), 0, 0);
        com.bytedance.sdk.openadsdk.core.par.ZAy ZAy2 = ysVar.ZAy((String) null, file, new ArrayList());
        if (ZAy2 != null) {
            zAy.ZAy(ZAy2.ZAy());
            zAy.ZAy(ZAy2.TH());
        }
        ed(hjq, zAy.JXf(), true, j);
        ZAy(hjq, "vast_url", ZAy2, jElapsedRealtime, ysVar.HFI);
        ed();
    }

    public static double ZAy(int i7, double d9, int i9, int i10, int i11, String str) {
        double dZAy = ZAy(i7, d9, i9, i10);
        return (1.0d / ((dZAy + 1.0d) + ZAy(i11))) * ed(str);
    }

    private static double ZAy(int i7, double d9, int i9, int i10) {
        return (d9 > 0.0d ? Math.abs(d9 - (i10 > 0 ? ((double) i9) / ((double) i10) : 0.0d)) : 0.0d) + (i7 > 0 ? Math.abs((i7 - i9) / i7) : 0.0d);
    }

    private static double ZAy(int i7) {
        int iMax = Math.max(i7, 0);
        if (700 > iMax || iMax > 1500) {
            return Math.min(Math.abs(700 - iMax) / 700.0f, Math.abs(1500 - iMax) / 1500.0f);
        }
        return 0.0d;
    }

    private static void ed() {
        File[] fileArrListFiles;
        File fileZAy = ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf());
        if (fileZAy == null || (fileArrListFiles = fileZAy.listFiles()) == null || fileArrListFiles.length <= 5) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.pc.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public int compare(File file, File file2) {
                if (file.lastModified() < file2.lastModified()) {
                    return -1;
                }
                return file.lastModified() > file2.lastModified() ? 1 : 0;
            }
        });
        int length = fileArrListFiles.length - 5;
        for (int i7 = 0; i7 < fileArrListFiles.length && i7 < length; i7++) {
            File file = fileArrListFiles[i7];
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void ZAy(hjQ hjq) throws Throwable {
        ys ysVarNoE;
        ArrayList<ys.ZAy> arrayListZAy;
        if (hjq == null || !ys.ZAy(hjq) || (ysVarNoE = hjq.noE()) == null || (arrayListZAy = ysVarNoE.ZAy()) == null || arrayListZAy.isEmpty()) {
            return;
        }
        for (ys.ZAy zAy : arrayListZAy) {
            String strPc = zAy.pc();
            if (!TextUtils.isEmpty(strPc)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.ys(uLe.ZAy(), 0, 0);
                com.bytedance.sdk.openadsdk.core.par.ZAy ZAy2 = ysVar.ZAy(strPc, (File) null, new ArrayList());
                if (ZAy2 != null) {
                    zAy.ZAy(ZAy2.ZAy());
                    zAy.ZAy(ZAy2.TH());
                }
                ZAy(hjq, "vast_content", ZAy2, jElapsedRealtime, ysVar.HFI);
            }
            ZAy(hjq, zAy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(hjQ hjq, final String str, final boolean z3, final long j) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, hjq.pc(), "track_url_request_result", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.pc.3
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", str);
                    jSONObject2.put("duration", j);
                    jSONObject2.put("success", z3);
                    jSONObject.put("ad_extra_data", jSONObject2);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ed(final hjQ hjq, final String str, final com.bytedance.sdk.openadsdk.core.par.ZAy zAy, final long j, final ed.ZAy zAy2) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new CjQ("vast_parser2") { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.pc.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    com.bytedance.sdk.openadsdk.core.par.ZAy zAy3 = zAy;
                    String str2 = "load_vast_fail";
                    if (zAy3 == null) {
                        ed.ZAy zAy4 = zAy2;
                        if (zAy4 != null) {
                            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, zAy4.ZAy);
                        }
                    } else if (TextUtils.isEmpty(zAy3.JEb()) || TextUtils.isEmpty(zAy.HFI()) || zAy.CjQ() <= 0.0d) {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -3);
                    } else {
                        str2 = "load_vast_success";
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.par.ZAy zAy5 = zAy;
                    if (zAy5 == null || zAy5.ed() == null || !TextUtils.isEmpty(zAy.ed().HFI())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, 1000);
                        jSONObject2.put("description", "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str, "load_vast_icon_fail", jSONObject2);
                    zAy.ZAy((com.bytedance.sdk.openadsdk.core.par.ed) null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) throws Throwable {
        List<hjQ> listPc = zAy.pc();
        if (listPc != null) {
            Iterator<hjQ> it = listPc.iterator();
            while (it.hasNext()) {
                ZAy(it.next());
            }
        }
    }

    private static void ZAy(final hjQ hjq, final ys.ZAy zAy) throws Throwable {
        File fileZAy;
        String strJXf = zAy.JXf();
        if (TextUtils.isEmpty(strJXf)) {
            return;
        }
        StringBuilder sbB = AbstractC4428f.b(strJXf);
        sbB.append(hjq.Ud());
        final String string = sbB.toString();
        ConcurrentHashMap<String, Boolean> concurrentHashMap = ed;
        if (concurrentHashMap.containsKey(string) || (fileZAy = ZAy(string)) == null) {
            return;
        }
        if (fileZAy.exists() && fileZAy.length() > 0) {
            ed(hjq, fileZAy, zAy, 0L);
            return;
        }
        concurrentHashMap.put(string, Boolean.TRUE);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.qQ.ed.ZAy zAyPc = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().pc();
        zAyPc.ed(strJXf);
        zAyPc.ZAy(fileZAy.getParent(), fileZAy.getName());
        zAyPc.JXf(strJXf);
        zAyPc.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.pc.1
            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) throws Throwable {
                if (edVar.HFI() && edVar.ys() != null && edVar.ys().exists()) {
                    pc.ed(hjq, edVar.ys(), zAy, SystemClock.elapsedRealtime() - jElapsedRealtime);
                } else {
                    pc.ed(hjq, zAy.JXf(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                pc.ed.remove(string);
            }

            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                pc.ed(hjq, zAy.JXf(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                pc.ed.remove(string);
            }
        });
    }

    public static File ZAy(String str) {
        String strZAy = com.bytedance.sdk.component.utils.ys.ZAy(str);
        if (strZAy == null) {
            return null;
        }
        return qQ.ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf(), AbstractC3879d.m(new File(CacheDirFactory.getRootDir()).getName(), "/vast/"), strZAy);
    }

    private static File ZAy(Context context, boolean z3) {
        return qQ.ZAy(context, z3, new File(CacheDirFactory.getRootDir()).getName() + "/vast/");
    }

    public static void ZAy(final hjQ hjq, final String str, final com.bytedance.sdk.openadsdk.core.par.ZAy zAy, final long j, final ed.ZAy zAy2) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new CjQ("vast_parser1") { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.pc.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    jSONObject.put(IPortraitService.FROM, str);
                    if (zAy != null) {
                        hjQ hjq2 = hjq;
                        com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq2, hjq2.pc(), "track_load_vast_success", jSONObject);
                        return;
                    }
                    ed.ZAy zAy3 = zAy2;
                    if (zAy3 != null) {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, zAy3.ZAy);
                    }
                    hjQ hjq3 = hjq;
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq3, hjq3.pc(), "track_load_vast_fail", jSONObject);
                } catch (Exception unused) {
                }
            }
        });
    }
}
