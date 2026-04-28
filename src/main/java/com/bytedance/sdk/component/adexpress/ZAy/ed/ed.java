package com.bytedance.sdk.component.adexpress.ZAy.ed;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy;
import com.bytedance.sdk.component.adexpress.pc.JEb;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    static Object ZAy = new Object();

    private static String HFI() {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyPc = pc();
        if (zAyPc == null) {
            return null;
        }
        return zAyPc.pc();
    }

    public static String JXf() {
        return HFI.JXf();
    }

    public static void ZAy() {
        ys.ed();
    }

    public static void ed() {
        try {
            CjQ.pc();
            File fileCjQ = ys.CjQ();
            if (fileCjQ == null || !fileCjQ.exists()) {
                return;
            }
            if (fileCjQ.getParentFile() != null) {
                com.bytedance.sdk.component.utils.qQ.JXf(fileCjQ.getParentFile());
            } else {
                com.bytedance.sdk.component.utils.qQ.JXf(fileCjQ);
            }
        } catch (Throwable unused) {
        }
    }

    public static com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy pc() {
        return ys.ed().HFI();
    }

    private static File qQ(String str) {
        List<Pair<String, String>> listEd;
        ZAy.ed edVarYs = pc().ys();
        if (edVarYs == null || (listEd = edVarYs.ed()) == null || listEd.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : listEd) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(ys.CjQ(), (String) pair.first);
            }
        }
        return null;
    }

    public static boolean ys() {
        return ys.ed().ys();
    }

    public static com.bytedance.sdk.component.adexpress.ZAy.JXf.ed JXf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVarZAy = qQ.ZAy().ZAy(str);
        if (edVarZAy != null) {
            edVarZAy.ZAy(Long.valueOf(System.currentTimeMillis()));
            ZAy(edVarZAy);
        }
        return edVarZAy;
    }

    public static com.bytedance.sdk.component.adexpress.ZAy.JXf.ed ZAy(String str) {
        return qQ.ZAy().ZAy(str);
    }

    public static String pc(String str) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy;
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyPc = pc();
        if (zAyPc == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return HFI();
        }
        Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy = zAyPc.ZAy();
        if (mapZAy == null || mapZAy.size() <= 0 || (zAy = mapZAy.get(str)) == null) {
            return null;
        }
        return zAy.pc();
    }

    private static boolean ys(String str) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyPc;
        List<ZAy.C0082ZAy> listHFI;
        if (!ys() || (zAyPc = pc()) == null || (listHFI = zAyPc.HFI()) == null) {
            return false;
        }
        for (ZAy.C0082ZAy c0082ZAy : listHFI) {
            if (c0082ZAy != null && TextUtils.equals(str, c0082ZAy.ZAy())) {
                return true;
            }
        }
        return false;
    }

    private static File HFI(String str) {
        if (!ys()) {
            return null;
        }
        for (ZAy.C0082ZAy c0082ZAy : pc().HFI()) {
            if (c0082ZAy.ZAy() != null && c0082ZAy.ZAy().equals(str)) {
                File file = new File(ys.CjQ(), com.bytedance.sdk.component.utils.ys.ZAy(c0082ZAy.ZAy()));
                String strZAy = com.bytedance.sdk.component.utils.ys.ZAy(file);
                if (c0082ZAy.ed() == null || !c0082ZAy.ed().equals(strZAy)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static void ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.pc pcVar) {
        qQ.ZAy().ZAy(pcVar, pcVar.HFI);
    }

    private static void ZAy(final com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVar) {
        com.bytedance.sdk.component.adexpress.pc.pc.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.ZAy.ed.ed.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ed.ZAy) {
                    HFI.ZAy().ZAy(edVar, true);
                }
            }
        }, 10);
    }

    public static ZAy ZAy(String str, JEb.ZAy zAy, String str2, String str3) {
        File fileHFI;
        ZAy zAy2 = new ZAy();
        if (TextUtils.isEmpty(str3)) {
            fileHFI = null;
        } else {
            fileHFI = ed(str3, str);
            if (fileHFI != null) {
                zAy2.ZAy(1);
            }
        }
        if (fileHFI == null && (fileHFI = qQ(str)) != null) {
            zAy2.ZAy(3);
        }
        if (fileHFI == null && (fileHFI = HFI(str)) != null) {
            zAy2.ZAy(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!ZAy(str, str3)) {
                zAy2.ZAy(4);
            }
        } else if (!ys(str)) {
            zAy2.ZAy(6);
        }
        zAy2.ed();
        if (fileHFI != null) {
            try {
                zAy2.ZAy(new WebResourceResponse(zAy.ZAy(), "utf-8", new FileInputStream(fileHFI)));
            } catch (Throwable unused) {
            }
        }
        return zAy2;
    }

    public static Set<String> ed(String str) {
        return qQ.ZAy().ed(str);
    }

    private static File ed(String str, String str2) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy;
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyPc = pc();
        if (zAyPc == null || !ys()) {
            return null;
        }
        Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy = zAyPc.ZAy();
        if (mapZAy.size() == 0 || (zAy = mapZAy.get(str)) == null) {
            return null;
        }
        for (ZAy.C0082ZAy c0082ZAy : zAy.HFI()) {
            if (c0082ZAy.ZAy() != null && c0082ZAy.ZAy().equals(str2)) {
                File file = new File(ys.CjQ(), com.bytedance.sdk.component.utils.ys.ZAy(c0082ZAy.ZAy()));
                String strZAy = com.bytedance.sdk.component.utils.ys.ZAy(file);
                if (c0082ZAy.ed() == null || !c0082ZAy.ed().equals(strZAy)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static boolean ed(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    private static boolean ZAy(String str, String str2) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyPc;
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy;
        if (!ys() || (zAyPc = pc()) == null) {
            return false;
        }
        Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy = zAyPc.ZAy();
        if (mapZAy.size() == 0 || (zAy = mapZAy.get(str2)) == null) {
            return false;
        }
        for (ZAy.C0082ZAy c0082ZAy : zAy.HFI()) {
            if (c0082ZAy != null && TextUtils.equals(str, c0082ZAy.ZAy())) {
                return true;
            }
        }
        return false;
    }

    public static boolean ZAy(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }
}
