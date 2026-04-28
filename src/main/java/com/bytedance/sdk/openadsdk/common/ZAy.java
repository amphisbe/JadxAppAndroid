package com.bytedance.sdk.openadsdk.common;

import Z1.a;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.nZD;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static final HashMap<String, ZAy> ZAy = new HashMap<>();
    private static final HashMap<String, C0105ZAy> ed = new HashMap<>();
    private final Map<hjQ, Long> HFI = a.s();
    private final Context JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final C0105ZAy f18389pc;
    private final String ys;

    private ZAy(Context context, String str) {
        this.JXf = context;
        C0105ZAy c0105ZAy = ed.get(str);
        this.f18389pc = c0105ZAy == null ? new C0105ZAy(str) : c0105ZAy;
        this.ys = str;
    }

    public void JXf(String str) {
        this.f18389pc.HFI(str);
    }

    public String ed(String str) {
        try {
            String strEd = this.f18389pc.ed(str);
            if (TextUtils.isEmpty(strEd)) {
                return null;
            }
            return strEd;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean pc(String str) {
        return this.f18389pc.qQ(str);
    }

    public static ZAy ZAy(String str) {
        ZAy zAy;
        HashMap<String, ZAy> map = ZAy;
        ZAy zAy2 = map.get(str);
        if (zAy2 != null) {
            return zAy2;
        }
        synchronized (ZAy.class) {
            try {
                zAy = map.get(str);
                if (zAy == null) {
                    zAy = new ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), str);
                    map.put(str, zAy);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAy;
    }

    private String ed() {
        return CacheDirFactory.getICacheDir(0).ZAy();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0105ZAy {
        protected final String ZAy;
        private final HashSet<String> qQ = new HashSet<>();
        String ed = "material_data";
        String JXf = "has_played";

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        String f18390pc = "create_time";
        String ys = "in_use_process";
        String HFI = "req_id";

        public C0105ZAy(String str) {
            this.ZAy = TextUtils.isEmpty(str) ? "" : str;
        }

        public void CjQ(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(ZAy(str));
                this.qQ.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void HFI(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(ZAy(str), this.ys, nZD.ed(com.bytedance.sdk.openadsdk.core.uLe.ZAy()));
                this.qQ.add(str);
            } catch (Throwable unused) {
            }
        }

        public String JXf(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.pc.pc.ed(ZAy(str), this.HFI, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String ZAy(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return a.m(new StringBuilder(), this.ZAy, "_cache_", str);
        }

        public String ed(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.pc.pc.ed(ZAy(str), this.ed, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public long pc(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(ZAy(str), this.f18390pc, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public boolean qQ(String str) {
            try {
                String strZAy = ZAy(str);
                String strEd = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed(strZAy, this.ys, "");
                if (TextUtils.isEmpty(strEd)) {
                    return false;
                }
                if (strEd.equals(nZD.ed(com.bytedance.sdk.openadsdk.core.uLe.ZAy())) && !this.qQ.contains(str)) {
                    com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(strZAy, this.ys, "");
                    return false;
                }
            } catch (Throwable unused) {
            }
            return true;
        }

        public boolean ys(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(ZAy(str), this.JXf, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public void ZAy(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strZAy = ZAy(codeId);
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(strZAy, this.JXf, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(strZAy, this.f18390pc, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(strZAy, this.ed, str);
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(strZAy, this.ys, "");
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy(strZAy, this.HFI, str2);
                this.qQ.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public static void ZAy(String str, C0105ZAy c0105ZAy) {
        ed.put(str, c0105ZAy);
    }

    public void ZAy(String str, hjQ hjq) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJXf = this.f18389pc.JXf(str);
        String strUd = hjq != null ? hjq.Ud() : "";
        if (TextUtils.isEmpty(strJXf) || TextUtils.isEmpty(strUd) || strJXf.equals(strUd)) {
            this.f18389pc.CjQ(str);
        }
    }

    public void ZAy() {
        String str;
        File[] fileArrListFiles;
        try {
            boolean zQQ = com.bytedance.sdk.openadsdk.core.JEb.qQ(this.ys);
            if (zQQ) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.JXf.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.ZAy.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(ZAy.this.ys);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zQQ) {
                        try {
                            com.bytedance.sdk.component.utils.qQ.JXf(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.JXf.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(ed());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.qQ.JXf(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    public void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        hjQ hjqHFI;
        if ((zAy != null && zAy.HFI() != null && zAy.HFI().PU()) || zAy == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (hjqHFI = zAy.HFI()) == null || hjqHFI.Kf() == 2) {
            return;
        }
        try {
            this.f18389pc.ZAy(adSlot, zAy.bzE(), zAy.ed());
        } catch (Throwable unused) {
        }
    }

    public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, boolean z3) {
        if (zAy == null || !zAy.ys()) {
            return false;
        }
        if (z3) {
            Iterator<hjQ> it = zAy.pc().iterator();
            while (it.hasNext()) {
                if (!ZAy(it.next())) {
                    it.remove();
                }
            }
        }
        return zAy.ys();
    }

    public String ZAy(String str, long j) {
        long jPc = this.f18389pc.pc(str);
        boolean zYs = this.f18389pc.ys(str);
        if (System.currentTimeMillis() - jPc >= j || zYs) {
            return null;
        }
        return ed(str);
    }

    private boolean ZAy(hjQ hjq) {
        if (hjq != null) {
            return Ztl.uLe(hjq) || hjq.JA() != null;
        }
        return false;
    }
}
