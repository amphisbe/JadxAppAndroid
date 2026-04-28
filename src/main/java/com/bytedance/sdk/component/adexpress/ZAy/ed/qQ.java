package com.bytedance.sdk.component.adexpress.ZAy.ed;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private static volatile qQ ZAy;
    private AtomicBoolean ed = new AtomicBoolean(false);

    private qQ() {
    }

    private JSONObject JXf(String str) {
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
        if (JXf == null) {
            return null;
        }
        com.bytedance.sdk.component.qQ.ed.ed edVarQQ = JXf.qQ();
        edVarQQ.ed(str);
        com.bytedance.sdk.component.qQ.ed edVarZAy = edVarQQ.ZAy();
        if (edVarZAy != null) {
            try {
                if (edVarZAy.HFI() && edVarZAy.pc() != null) {
                    return new JSONObject(edVarZAy.pc());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Set<String> ed(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HFI.ZAy().ed(str);
    }

    public static qQ ZAy() {
        if (ZAy == null) {
            synchronized (qQ.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new qQ();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    private void ed() {
        if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() == null) {
            return;
        }
        int iZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ZAy();
        if (iZAy <= 0) {
            iZAy = 100;
        }
        List<com.bytedance.sdk.component.adexpress.ZAy.JXf.ed> listEd = HFI.ZAy().ed();
        if (listEd == null || listEd.isEmpty() || iZAy >= listEd.size()) {
            if (listEd == null) {
                return;
            }
            listEd.size();
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVar : listEd) {
            treeMap.put(edVar.qQ(), edVar);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listEd.size() - (iZAy * 0.75f));
        int i7 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i7 < size) {
                i7++;
                ((Long) entry.getKey()).getClass();
                com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVar2 = (com.bytedance.sdk.component.adexpress.ZAy.JXf.ed) entry.getValue();
                if (edVar2 != null) {
                    hashSet.add(edVar2.ed());
                }
            }
        }
        ZAy(hashSet);
        this.ed.set(false);
    }

    public com.bytedance.sdk.component.adexpress.ZAy.JXf.ed ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HFI.ZAy().ZAy(str);
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.pc pcVar, String str) {
        String strCjQ;
        if (pcVar == null) {
            return;
        }
        final String str2 = pcVar.ZAy;
        final String str3 = pcVar.JXf;
        final String str4 = pcVar.ed;
        final String str5 = pcVar.f18183pc;
        final String str6 = pcVar.ys;
        if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() != null) {
            strCjQ = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().CjQ();
        } else {
            strCjQ = "";
        }
        final String str7 = TextUtils.isEmpty(str) ? strCjQ : str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.pc.pc.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.ZAy.ed.qQ.1
            @Override // java.lang.Runnable
            public void run() {
                qQ.this.ZAy(str2, str3, str4, str5, str6, str7);
            }
        }, 10);
    }

    private void ed(String str, String str2, String str3, String str4, String str5, String str6) {
        HFI.ZAy().ZAy(new com.bytedance.sdk.component.adexpress.ZAy.JXf.ed().ZAy(str).ed(str2).JXf(str3).pc(str4).ys(str5).HFI(str6).ZAy(Long.valueOf(System.currentTimeMillis())), false);
        ed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ZAy(String str, String str2, String str3, String str4, String str5, String str6) {
        if (ZAy(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                ed(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            ZAy(str2, str6, str);
        } else {
            ed(str6, str, str3, str2, str4, str5);
        }
        boolean zZAy = CjQ.ZAy(str5);
        if (!ed.ys() || zZAy) {
            ys.ed().ZAy(true);
        }
    }

    private void ZAy(String str, String str2, String str3) {
        JSONObject jSONObjectJXf;
        if (TextUtils.isEmpty(str) || (jSONObjectJXf = JXf(str)) == null) {
            return;
        }
        String strOptString = jSONObjectJXf.optString("md5");
        String strOptString2 = jSONObjectJXf.optString("version");
        String strOptString3 = jSONObjectJXf.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVarZAy = new com.bytedance.sdk.component.adexpress.ZAy.JXf.ed().ZAy(str2).ed(str3).JXf(strOptString).pc(str).ys(strOptString3).HFI(strOptString2).ZAy(Long.valueOf(System.currentTimeMillis()));
        HFI.ZAy().ZAy(edVarZAy, false);
        ed();
        if (CjQ.ZAy(strOptString2)) {
            edVarZAy.HFI(strOptString2);
            ys.ed().ZAy(true);
        }
    }

    public void ZAy(Set<String> set) {
        try {
            HFI.ZAy().ZAy(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
