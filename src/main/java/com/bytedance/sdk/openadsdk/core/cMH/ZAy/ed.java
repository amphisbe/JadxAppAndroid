package com.bytedance.sdk.openadsdk.core.cMH.ZAy;

import android.text.TextUtils;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static volatile ed ZAy;

    public interface ZAy {
        void ZAy(int i7, String str, String str2);

        void ZAy(JSONObject jSONObject, String str);
    }

    private void ed(String str, String str2, String str3, String str4, String str5) {
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy();
        zAy.JXf(str).ys(str3).pc(str4).ed(str2).ZAy(str5).ZAy(Long.valueOf(System.currentTimeMillis()));
        JXf.ZAy().ZAy(zAy);
        ed();
    }

    public static ed ZAy() {
        if (ZAy == null) {
            synchronized (ed.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ed();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAy, String str) {
        if (zAy == null || TextUtils.isEmpty(zAy.ZAy())) {
            return;
        }
        StringBuilder sbC = AbstractC4428f.c(str, "_");
        sbC.append(zAy.ZAy());
        final String string = sbC.toString();
        final String strJXf = zAy.JXf();
        final String strEd = zAy.ed();
        final String strPc = zAy.pc();
        String strYs = zAy.ys();
        if (TextUtils.isEmpty(strYs)) {
            if (str.equals("ad")) {
                strYs = JEb.ed().pc();
            } else if (str.equals("adv3")) {
                strYs = JEb.ed().pc() + "_v3";
            }
        }
        final String str2 = strYs;
        Dvk.ZAy(new CjQ("saveUGenTemplate") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.1
            @Override // java.lang.Runnable
            public void run() {
                ed.this.ZAy(string, strJXf, strEd, strPc, str2);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        int iPc = uLe.pc().pc();
        if (iPc <= 0) {
            iPc = 100;
        }
        List<com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy> listEd = JXf.ZAy().ed();
        if (listEd == null || listEd.isEmpty() || iPc >= listEd.size()) {
            if (listEd == null) {
                return;
            }
            listEd.size();
            return;
        }
        int size = (int) (listEd.size() - (iPc * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy zAy : listEd) {
            treeMap.put(zAy.pc(), zAy);
        }
        HashSet hashSet = new HashSet();
        int i7 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i7 < size) {
                i7++;
                com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy zAy2 = (com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy) entry.getValue();
                if (zAy2 != null) {
                    hashSet.add(zAy2.ZAy());
                }
            }
        }
        ZAy(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, String str2, String str3, String str4, String str5) {
        if (ZAy(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            ed(str2, str3, str5, str4, str);
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            ZAy(str2, str, str3, str5, (ZAy) null);
        } else {
            ed(str2, str3, str5, str4, str);
        }
    }

    public void ZAy(String str, String str2, String str3, String str4, String str5, final ZAy zAy) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (zAy != null) {
                zAy.ZAy(1, "id  or md5 is empty", "net");
                return;
            }
            return;
        }
        String strN = AbstractC3879d.n(str, "_", str3);
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy ZAy2 = ZAy(strN, str4);
        if (ZAy2 != null && !TextUtils.isEmpty(ZAy2.ys())) {
            ZAy(ZAy2);
            if (zAy != null) {
                try {
                    zAy.ZAy(new JSONObject(ZAy2.ys()), "local");
                    return;
                } catch (JSONException unused) {
                    zAy.ZAy(2, "parse json exception data is " + ZAy2.ys(), "local");
                    return;
                }
            }
            return;
        }
        ZAy(str2, strN, str4, str5, new ZAy() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.2
            @Override // com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy
            public void ZAy(JSONObject jSONObject, String str6) {
                ZAy zAy2 = zAy;
                if (zAy2 != null) {
                    zAy2.ZAy(jSONObject, str6);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy
            public void ZAy(int i7, String str6, String str7) {
                ZAy zAy2 = zAy;
                if (zAy2 != null) {
                    zAy2.ZAy(i7, str6, str7);
                }
            }
        });
    }

    private void ZAy(final String str, final String str2, final String str3, final String str4, final ZAy zAy) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            if (zAy != null) {
                zAy.ZAy(1, "template url or id  or md5 is empty", "net");
            }
        } else {
            com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
            edVarJXf.ed(str);
            edVarJXf.ZAy(7);
            edVarJXf.ZAy("load_ug_t");
            edVarJXf.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.3
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                    if (edVar == null) {
                        return;
                    }
                    if (!edVar.HFI()) {
                        ZAy zAy2 = zAy;
                        if (zAy2 != null) {
                            zAy2.ZAy(3, "net code error code is " + edVar.ZAy() + " message is " + edVar.ed(), "net");
                            return;
                        }
                        return;
                    }
                    String strPc = edVar.pc();
                    if (TextUtils.isEmpty(strPc)) {
                        ZAy zAy3 = zAy;
                        if (zAy3 != null) {
                            zAy3.ZAy(3, "net data is null", "net");
                            return;
                        }
                        return;
                    }
                    JXf.ZAy().ZAy(new com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy().ZAy(str2).ed(str3).JXf(str).ys(str4).pc(strPc).ZAy(Long.valueOf(System.currentTimeMillis())));
                    ed.this.ed();
                    if (zAy != null) {
                        try {
                            zAy.ZAy(new JSONObject(strPc), "net");
                        } catch (JSONException unused) {
                            zAy.ZAy(2, "parse json exception data is".concat(String.valueOf(strPc)), "net");
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                    ZAy zAy2 = zAy;
                    if (zAy2 != null) {
                        zAy2.ZAy(3, "net error " + iOException.getMessage(), "net");
                    }
                }
            });
        }
    }

    public Set<com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy> ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return JXf.ZAy().ZAy(str);
    }

    public String ZAy(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy ZAy2 = ZAy(AbstractC3879d.n(str, "_", str2), str3);
        if (ZAy2 == null) {
            return null;
        }
        ZAy(ZAy2);
        return ZAy2.ys();
    }

    private com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return JXf.ZAy().ZAy(str, str2);
    }

    private void ZAy(final com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy zAy) {
        zAy.ZAy(Long.valueOf(System.currentTimeMillis()));
        Dvk.ZAy(new CjQ("updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.4
            @Override // java.lang.Runnable
            public void run() {
                JXf.ZAy().ZAy(zAy);
            }
        }, 10);
    }

    public void ZAy(Set<String> set) {
        try {
            JXf.ZAy().ZAy(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
