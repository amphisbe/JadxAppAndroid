package com.bytedance.sdk.component.adexpress.ZAy.ed;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy;
import com.bytedance.sdk.component.utils.lU;
import com.kuaishou.weapon.p0.bg;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf {
    public void JXf(List<ZAy.C0082ZAy> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<ZAy.C0082ZAy> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(ZAy(), com.bytedance.sdk.component.utils.ys.ZAy(it.next().ZAy()));
            File file2 = new File(file + bg.k);
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public abstract File ZAy();

    public boolean ZAy(Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy = map.get(it.next());
            if (zAy != null && !ZAy(zAy.HFI())) {
                return false;
            }
        }
        return true;
    }

    public List<ZAy.C0082ZAy> ed(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ZAy.C0082ZAy> arrayList3 = new ArrayList<>();
        if (zAy2 == null || zAy2.HFI().isEmpty()) {
            arrayList2.addAll(zAy.HFI());
        } else if (zAy.HFI().isEmpty()) {
            arrayList.addAll(zAy2.HFI());
        } else {
            for (ZAy.C0082ZAy c0082ZAy : zAy.HFI()) {
                if (!zAy2.HFI().contains(c0082ZAy) && c0082ZAy != null && c0082ZAy.ZAy() != null && c0082ZAy.ed() != null) {
                    arrayList2.add(c0082ZAy);
                }
            }
            for (ZAy.C0082ZAy c0082ZAy2 : zAy2.HFI()) {
                if (!zAy.HFI().contains(c0082ZAy2)) {
                    arrayList.add(c0082ZAy2);
                }
            }
        }
        if (ZAy(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public boolean ZAy(List<ZAy.C0082ZAy> list) {
        if (list == null || list.size() <= 0 || ZAy() == null) {
            return false;
        }
        for (ZAy.C0082ZAy c0082ZAy : list) {
            String strZAy = com.bytedance.sdk.component.utils.ys.ZAy(c0082ZAy.ZAy());
            if (TextUtils.isEmpty(strZAy)) {
                return false;
            }
            File file = new File(ZAy(), strZAy);
            String strZAy2 = com.bytedance.sdk.component.utils.ys.ZAy(file);
            if (!file.exists() || !file.isFile() || c0082ZAy.ed() == null || !c0082ZAy.ed().equals(strZAy2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean JXf(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy2) {
        if (zAy != null) {
            try {
                if (!TextUtils.isEmpty(zAy.JXf())) {
                    if (zAy2 == null) {
                        return false;
                    }
                    String strQQ = zAy.qQ();
                    String strQQ2 = zAy2.qQ();
                    if ((!TextUtils.isEmpty(strQQ2) && !strQQ2.equals(strQQ)) || ZAy(zAy.JXf(), zAy2.JXf())) {
                        return true;
                    }
                    Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy = zAy.ZAy();
                    Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy2 = zAy2.ZAy();
                    if (mapZAy.isEmpty()) {
                        return !mapZAy2.isEmpty();
                    }
                    if (mapZAy2.isEmpty()) {
                        return false;
                    }
                    return ZAy(mapZAy, mapZAy2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    public boolean ZAy(ZAy.ed edVar) {
        if (edVar == null || ZAy() == null) {
            return false;
        }
        List<Pair<String, String>> listEd = edVar.ed();
        if (listEd == null || listEd.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = listEd.iterator();
        while (it.hasNext()) {
            File file = new File(ZAy(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    public void ed(List<ZAy.C0082ZAy> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<ZAy.C0082ZAy> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(ZAy(), com.bytedance.sdk.component.utils.ys.ZAy(it.next().ZAy()));
            File file2 = new File(file + bg.k);
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<ZAy.C0082ZAy> ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy2) {
        Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy = zAy.ZAy();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ZAy.C0082ZAy> arrayList3 = new ArrayList<>();
        if (mapZAy.size() == 0) {
            if (zAy2 != null && zAy2.ZAy().size() != 0) {
                Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy2 = zAy2.ZAy();
                Iterator<String> it = mapZAy2.keySet().iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy3 = mapZAy2.get(it.next());
                    if (zAy3 != null) {
                        arrayList.addAll(zAy3.HFI());
                    }
                }
            }
        } else if (zAy2 != null && zAy2.ZAy().size() != 0) {
            Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> mapZAy3 = zAy2.ZAy();
            for (String str : mapZAy.keySet()) {
                com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy4 = mapZAy.get(str);
                com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy5 = mapZAy3.get(str);
                if (zAy5 == null && zAy4 != null) {
                    arrayList2.addAll(zAy4.HFI());
                } else if (zAy4 == null && zAy5 != null) {
                    arrayList.addAll(zAy5.HFI());
                } else if (zAy4 != null) {
                    for (ZAy.C0082ZAy c0082ZAy : zAy4.HFI()) {
                        if (c0082ZAy != null && !zAy5.HFI().contains(c0082ZAy) && c0082ZAy.ed() != null && c0082ZAy.ZAy() != null) {
                            arrayList2.add(c0082ZAy);
                        }
                    }
                    for (ZAy.C0082ZAy c0082ZAy2 : zAy5.HFI()) {
                        if (c0082ZAy2 != null && !zAy4.HFI().contains(c0082ZAy2)) {
                            arrayList.add(c0082ZAy2);
                        }
                    }
                }
            }
        } else if (mapZAy.size() != 0) {
            Iterator<String> it2 = mapZAy.keySet().iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy6 = mapZAy.get(it2.next());
                if (zAy6 != null) {
                    arrayList2.addAll(zAy6.HFI());
                }
            }
        }
        if (ZAy(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public static void ed(File file, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy, String str) {
        if (zAy == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (zAy.HFI() != null) {
            Iterator<ZAy.C0082ZAy> it = zAy.HFI().iterator();
            while (it.hasNext()) {
                try {
                    new File(file, com.bytedance.sdk.component.utils.ys.ZAy(it.next().ZAy())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private boolean ZAy(List<ZAy.C0082ZAy> list, List<ZAy.C0082ZAy> list2) {
        for (ZAy.C0082ZAy c0082ZAy : list) {
            String strZAy = c0082ZAy.ZAy();
            String strZAy2 = com.bytedance.sdk.component.utils.ys.ZAy(strZAy);
            File file = new File(ZAy(), strZAy2);
            File file2 = new File(file + bg.k);
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            com.bytedance.sdk.component.qQ.ed.ZAy zAyHFI = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().HFI();
            zAyHFI.ed(strZAy);
            zAyHFI.ZAy(ZAy().getAbsolutePath(), strZAy2);
            com.bytedance.sdk.component.qQ.ed edVarZAy = zAyHFI.ZAy();
            list2.add(c0082ZAy);
            if (edVarZAy == null || !edVarZAy.HFI() || edVarZAy.ys() == null || !edVarZAy.ys().exists()) {
                JXf(list2);
                return false;
            }
        }
        return true;
    }

    public boolean ZAy(String str) {
        File file = new File(ZAy().getAbsoluteFile(), AbstractC3879d.m(com.bytedance.sdk.component.utils.ys.ZAy(str), ".zip"));
        com.bytedance.sdk.component.qQ.ed.ZAy zAyHFI = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().HFI();
        zAyHFI.ed(str);
        zAyHFI.ZAy(file.getParent(), file.getName());
        com.bytedance.sdk.component.qQ.ed edVarZAy = zAyHFI.ZAy();
        if (edVarZAy.HFI() && edVarZAy.ys() != null && edVarZAy.ys().exists()) {
            File fileYs = edVarZAy.ys();
            try {
                lU.ZAy(fileYs.getAbsolutePath(), file.getParent());
                if (!fileYs.exists()) {
                    return true;
                }
                fileYs.delete();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void ZAy(int i7) {
        if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().pc() != null) {
            com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().pc().ZAy(i7);
        }
    }

    public static void ZAy(File file, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy, String str) {
        FileOutputStream fileOutputStream;
        if (zAy == null) {
            return;
        }
        String strCMH = zAy.cMH();
        if (TextUtils.isEmpty(strCMH)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + bg.k);
        if (file3.exists()) {
            file3.delete();
        }
        try {
            fileOutputStream = new FileOutputStream(file3);
            try {
                fileOutputStream.write(strCMH.getBytes("utf-8"));
                if (file2.exists()) {
                    file2.delete();
                }
                file3.renameTo(file2);
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
            } catch (Throwable unused2) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
            }
        } catch (Throwable unused4) {
            fileOutputStream = null;
        }
    }

    private static boolean ZAy(Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> map, Map<String, com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy = map.get(str);
            if (zAy == null) {
                return true;
            }
            com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy2 = map2.get(str);
            if (zAy2 == null) {
                return false;
            }
            if (ZAy(zAy.JXf(), zAy2.JXf())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ZAy(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "\\."
            java.lang.String[] r7 = r7.split(r0)
            java.lang.String[] r6 = r6.split(r0)
            int r0 = r7.length
            int r1 = r6.length
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = r1
        L12:
            if (r2 >= r0) goto L42
            r3 = r7[r2]
            int r3 = r3.length()
            r4 = r6[r2]
            int r4 = r4.length()
            int r3 = r3 - r4
            r4 = 1
            if (r3 != 0) goto L3f
            r3 = r7[r2]
            r5 = r6[r2]
            int r3 = r3.compareTo(r5)
            if (r3 <= 0) goto L2f
            return r4
        L2f:
            if (r3 >= 0) goto L32
            return r1
        L32:
            int r3 = r0 + (-1)
            if (r2 != r3) goto L3c
            int r7 = r7.length
            int r6 = r6.length
            if (r7 <= r6) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            int r2 = r2 + 1
            goto L12
        L3f:
            if (r3 <= 0) goto L42
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.ZAy.ed.JXf.ZAy(java.lang.String, java.lang.String):boolean");
    }

    public static boolean ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy, String str) {
        if (zAy == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(zAy.JXf())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return ZAy(zAy.JXf(), str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
