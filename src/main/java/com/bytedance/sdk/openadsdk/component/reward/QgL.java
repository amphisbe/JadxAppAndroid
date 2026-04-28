package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.common.ZAy;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    private static volatile QgL ZAy;
    private final ZAy.C0105ZAy JXf;
    private final Context ed;

    private QgL(Context context) {
        this.ed = context == null ? uLe.ZAy() : context.getApplicationContext();
        this.JXf = new ZAy.C0105ZAy("sp_reward_video");
    }

    public void ZAy(String str, hjQ hjq) {
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            com.bytedance.sdk.openadsdk.common.ZAy.ZAy("sp_reward_video_new").ZAy(str, hjq);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJXf = this.JXf.JXf(str);
        String strUd = hjq != null ? hjq.Ud() : "";
        if (TextUtils.isEmpty(strJXf) || TextUtils.isEmpty(strUd) || strJXf.equals(strUd)) {
            this.JXf.CjQ(str);
        }
    }

    public com.bytedance.sdk.openadsdk.core.model.ZAy ed(String str, boolean z3) {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyEd;
        long jPc = this.JXf.pc(str);
        boolean zYs = this.JXf.ys(str);
        boolean zQQ = this.JXf.qQ(str);
        int iEd = ys.ed();
        if (System.currentTimeMillis() - jPc < 10500000 && !zYs && (!z3 || iEd != 2 || !zQQ)) {
            try {
                String strEd = this.JXf.ed(str);
                if (!TextUtils.isEmpty(strEd)) {
                    JSONObject jSONObject = new JSONObject(strEd);
                    if (jSONObject.has("cypher")) {
                        jSONObject = uLe.JXf().ZAy(jSONObject);
                    }
                    if (jSONObject.has("creatives")) {
                        zAyEd = com.bytedance.sdk.openadsdk.core.model.ZAy.ed(jSONObject);
                    } else {
                        hjQ hjqZAy = com.bytedance.sdk.openadsdk.core.ed.ZAy(jSONObject);
                        com.bytedance.sdk.openadsdk.core.model.ZAy zAy = new com.bytedance.sdk.openadsdk.core.model.ZAy();
                        zAy.ZAy(hjqZAy);
                        zAyEd = zAy;
                    }
                    if (zAyEd != null && zAyEd.ys()) {
                        Iterator<hjQ> it = zAyEd.pc().iterator();
                        while (it.hasNext()) {
                            if (!ZAy(it.next())) {
                                it.remove();
                            }
                        }
                        if (zAyEd.ys() && zAyEd.HFI() != null) {
                            if (zAyEd.HFI().qzz() != null) {
                                return zAyEd;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void ZAy() {
        File[] fileArrListFiles;
        String str;
        File[] fileArrListFiles2;
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            com.bytedance.sdk.openadsdk.common.ZAy.ZAy("sp_reward_video_new").ZAy();
            return;
        }
        try {
            boolean zQQ = com.bytedance.sdk.openadsdk.core.JEb.qQ("sp_reward_video");
            if (zQQ) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.ed.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.QgL.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_reward_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
                    if (zQQ) {
                        try {
                            com.bytedance.sdk.component.utils.qQ.JXf(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.ed.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.ed.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.QgL.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("reward_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.qQ.JXf(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        hjQ hjqHFI;
        if (zAy == null || zAy.HFI() == null || !zAy.HFI().PU()) {
            if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
                com.bytedance.sdk.openadsdk.common.ZAy.ZAy("sp_reward_video_new").ZAy(adSlot, zAy);
                return;
            }
            if (zAy == null || zAy.CjQ() || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (hjqHFI = zAy.HFI()) == null || hjqHFI.Kf() == 2) {
                return;
            }
            String strEd = zAy.ed();
            synchronized (zAy) {
                try {
                    if (!zAy.CjQ()) {
                        try {
                            this.JXf.ZAy(adSlot, zAy.TH().toString(), strEd);
                        } catch (Throwable unused) {
                            zAy.JEb();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static QgL ZAy(Context context) {
        if (ZAy == null) {
            synchronized (QgL.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new QgL(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public String ZAy(String str, boolean z3) {
        com.bytedance.sdk.openadsdk.common.ZAy ZAy2 = com.bytedance.sdk.openadsdk.common.ZAy.ZAy("sp_reward_video_new");
        String strZAy = ZAy2.ZAy(str, 10500000L);
        if (z3 && !TextUtils.isEmpty(strZAy) && ys.ed() == 2 && ZAy2.pc(str)) {
            return null;
        }
        return strZAy;
    }

    public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        return com.bytedance.sdk.openadsdk.common.ZAy.ZAy("sp_reward_video_new").ZAy(zAy, true);
    }

    private boolean ZAy(hjQ hjq) {
        if (hjq != null) {
            return Ztl.JXf(hjq) || hjq.JA() != null;
        }
        return false;
    }

    public void ZAy(String str) {
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            com.bytedance.sdk.openadsdk.common.ZAy.ZAy("sp_reward_video_new").JXf(str);
        } else {
            this.JXf.HFI(str);
        }
    }
}
