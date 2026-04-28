package com.bytedance.sdk.openadsdk.core.QgL.JXf;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.lU;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.component.utils.ys;
import com.bytedance.sdk.openadsdk.VN.ZAy.pc;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.just.agentweb.DefaultWebClient;
import com.vungle.ads.internal.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile ZAy ZAy;
    private String ed;
    private final Map<hjQ, ed> JXf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Map<String, JSONObject> f18491pc = new ConcurrentHashMap();
    private final AtomicBoolean ys = new AtomicBoolean(false);
    private final Set<String> HFI = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.qQ.ed.ZAy> qQ = new ConcurrentHashMap<>();
    private final Map<String, String> CjQ = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0113ZAy {
        void ZAy(boolean z3);
    }

    public static class ed {
        long JXf;
        long ZAy;
        long ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        long f18493pc;

        private ed() {
        }

        public ed JXf(long j) {
            this.JXf = j;
            return this;
        }

        public long ZAy() {
            return this.ed - this.ZAy;
        }

        public long ed() {
            return this.f18493pc - this.JXf;
        }

        public ed pc(long j) {
            this.f18493pc = j;
            return this;
        }

        public ed ZAy(long j) {
            this.ZAy = j;
            return this;
        }

        public ed ed(long j) {
            this.ed = j;
            return this;
        }
    }

    private ZAy() {
    }

    public static void JXf(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File pc(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return ys(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private boolean ys(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public void ed() {
        if (this.ys.get()) {
            return;
        }
        Dvk.ZAy(new CjQ("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strPc = ZAy.this.pc();
                    if (!TextUtils.isEmpty(strPc)) {
                        File file = new File(strPc);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    try {
                                        File fileZAy = ZAy.ZAy(file2);
                                        if (fileZAy != null && fileZAy.exists()) {
                                            ZAy.this.CjQ.put(file2.getName(), fileZAy.getAbsolutePath());
                                        }
                                        ZAy.this.ZAy(ZAy.this.pc(fileZAy), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                com.bytedance.sdk.openadsdk.VN.ZAy.JXf.ZAy().ZAy(ZAy.this.CjQ);
                ZAy.this.ys.set(true);
            }
        });
    }

    private String ys() {
        if (TextUtils.isEmpty(this.ed)) {
            try {
                File file = new File(uLe.ZAy().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.ed = file.getAbsolutePath();
            } catch (Throwable th) {
                VN.JXf("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.ed;
    }

    public static void ed(File file) {
        JXf(file);
        try {
            JEb.ed().bzE().ZAy(file);
        } catch (Throwable unused) {
        }
    }

    public static ZAy ZAy() {
        if (ZAy == null) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String pc() {
        File file = new File(ys(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public void ed(hjQ hjq) {
        if (hjq == null || hjq.JA() == null || TextUtils.isEmpty(hjq.JA().TH()) || !com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.qQ.ed.ZAy zAy = this.qQ.get(hjq.JA().TH());
        if (zAy != null) {
            zAy.ed();
        }
    }

    public Map<String, String> JXf() {
        return this.CjQ;
    }

    public boolean ZAy(hjQ hjq) {
        if (this.ys.get() && hjq != null && hjq.JA() != null && hjq.JA().TH() != null) {
            try {
                if (!TextUtils.isEmpty(this.CjQ.get(ys.ZAy(hjq.JA().TH())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ZAy(File file, boolean z3) {
        byte[] bArrPc;
        String strEd;
        try {
            if (!ys(file) || (bArrPc = qQ.pc(file)) == null || bArrPc.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                strEd = com.bytedance.sdk.component.utils.ZAy.JXf(new String(bArrPc));
            } else {
                strEd = com.bytedance.sdk.component.pc.ZAy.ed(new String(bArrPc), com.bytedance.sdk.openadsdk.core.ZAy.ed());
            }
            if (TextUtils.isEmpty(strEd)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strEd);
            if (z3 && jSONObject.length() > 0) {
                this.f18491pc.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse ZAy(String str, String str2, String str3) {
        String mimeTypeFromExtension;
        File fileZAy;
        try {
            WebResourceResponse webResourceResponseZAy = com.bytedance.sdk.openadsdk.VN.ZAy.JXf.ZAy().ZAy(str3);
            if (webResourceResponseZAy != null) {
                return webResourceResponseZAy;
            }
            if (this.ys.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                try {
                    if ((str3.startsWith(DefaultWebClient.HTTP_SCHEME) || str3.startsWith(DefaultWebClient.HTTPS_SCHEME)) && str3.contains("?")) {
                        str3 = str3.split("\\?")[0];
                        if (str3.endsWith("/")) {
                            str3 = str3.substring(0, str3.length() - 1);
                        }
                    }
                    mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str3));
                } catch (Throwable unused) {
                    mimeTypeFromExtension = null;
                }
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    return null;
                }
                String strZAy = ys.ZAy(str);
                if (TextUtils.isEmpty(strZAy)) {
                    return null;
                }
                String str4 = this.CjQ.get(strZAy);
                if (!TextUtils.isEmpty(str4)) {
                    fileZAy = new File(str4);
                } else {
                    fileZAy = ZAy(new File(pc(), strZAy));
                    if (fileZAy != null && fileZAy.exists()) {
                        this.CjQ.put(strZAy, fileZAy.getAbsolutePath());
                    }
                }
                if (fileZAy != null && fileZAy.exists()) {
                    String strZAy2 = ZAy(str2);
                    if (TextUtils.isEmpty(strZAy2)) {
                        return null;
                    }
                    String strReplace = str3.replace(strZAy2, "");
                    if (!TextUtils.isEmpty(strReplace) && !strReplace.startsWith(DefaultWebClient.HTTPS_SCHEME) && !strReplace.startsWith(DefaultWebClient.HTTP_SCHEME)) {
                        File file = new File(fileZAy, strReplace);
                        if (file.exists() && ZAy(strZAy, strReplace, file) && file.getCanonicalPath().startsWith(fileZAy.getCanonicalPath())) {
                            return new WebResourceResponse(mimeTypeFromExtension, "utf-8", new FileInputStream(file));
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            VN.ZAy("PlayableCache", "playable intercept error: ", th);
        }
        return null;
    }

    public static File ZAy(File file) {
        File[] fileArrListFiles;
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile() && Constants.AD_INDEX_FILE_NAME.equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : fileArrListFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return ZAy(file3);
                }
            }
        }
        return null;
    }

    private String ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            String str3 = strArrSplit[0];
            if (str3 != null && str3.endsWith(Constants.AD_INDEX_FILE_NAME)) {
                str = strArrSplit[0];
            }
        }
        return str.replace(Constants.AD_INDEX_FILE_NAME, "");
    }

    private boolean ZAy(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.f18491pc.get(str);
            if (jSONObject == null) {
                return true;
            }
            String strOptString = jSONObject.optString(str2);
            if (strOptString != null && strOptString.equalsIgnoreCase(ys.ZAy(file))) {
                return true;
            }
        }
        return false;
    }

    public void ZAy(final hjQ hjq, final InterfaceC0113ZAy interfaceC0113ZAy) {
        File file;
        if (pc.ZAy().ed() && hjq != null && Ztl.HFI(hjq) && hjq.qzz() != null && !TextUtils.isEmpty(hjq.qzz().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, -705, "server bidding pre render");
            ZAy(interfaceC0113ZAy, false);
            return;
        }
        if (hjq != null && hjq.JA() != null && !TextUtils.isEmpty(hjq.JA().TH())) {
            final String strTH = hjq.JA().TH();
            if (this.HFI.contains(strTH)) {
                return;
            }
            this.JXf.put(hjq, new ed().ZAy(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq);
            String strZAy = ys.ZAy(strTH);
            final File file2 = new File(pc(), strZAy);
            String str = this.CjQ.get(strZAy);
            if (TextUtils.isEmpty(str)) {
                file = ZAy(file2);
                if (file != null && file.exists()) {
                    this.CjQ.put(strZAy, file.getAbsolutePath());
                }
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, -702, (String) null);
                JXf(file2);
                this.JXf.remove(hjq);
                ZAy(interfaceC0113ZAy, true);
                return;
            }
            try {
                qQ.JXf(file2);
            } catch (Throwable unused) {
            }
            this.HFI.add(strTH);
            File file3 = new File(ys(), AbstractC3879d.m(strZAy, ".zip"));
            com.bytedance.sdk.component.qQ.ed.ZAy zAyPc = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().pc();
            this.qQ.put(strTH, zAyPc);
            zAyPc.ed(strTH);
            zAyPc.ZAy(file3.getParent(), file3.getName());
            zAyPc.ZAy(7);
            zAyPc.ZAy("playable_download");
            zAyPc.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.2
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, final com.bytedance.sdk.component.qQ.ed edVar) {
                    ZAy.this.HFI.remove(strTH);
                    ZAy.this.qQ.remove(strTH);
                    final ed edVar2 = (ed) ZAy.this.JXf.remove(hjq);
                    if (edVar2 != null) {
                        edVar2.ed(System.currentTimeMillis());
                    }
                    if (edVar.HFI() && edVar.ys() != null && edVar.ys().exists()) {
                        Dvk.ed(new CjQ("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean z3;
                                long jZAy;
                                long jEd;
                                try {
                                    ed edVar3 = edVar2;
                                    if (edVar3 != null) {
                                        edVar3.JXf(System.currentTimeMillis());
                                    }
                                    lU.ZAy(edVar.ys().getAbsolutePath(), file2.getAbsolutePath());
                                    ed edVar4 = edVar2;
                                    if (edVar4 != null) {
                                        edVar4.pc(System.currentTimeMillis());
                                    }
                                    ed edVar5 = edVar2;
                                    if (edVar5 != null) {
                                        jZAy = edVar5.ZAy();
                                        jEd = edVar2.ed();
                                    } else {
                                        jZAy = 0;
                                        jEd = 0;
                                    }
                                    com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, jZAy, jEd);
                                    ZAy.ed(file2);
                                    z3 = true;
                                    try {
                                        File fileZAy = ZAy.ZAy(file2);
                                        if (fileZAy != null && fileZAy.exists()) {
                                            ZAy.this.CjQ.put(file2.getName(), fileZAy.getAbsolutePath());
                                        }
                                        ZAy.this.ZAy(ZAy.this.pc(fileZAy), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th) {
                                    VN.ZAy("PlayableCache", "unzip error: ", th);
                                    com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, -704, th.getMessage());
                                    z3 = false;
                                }
                                try {
                                    edVar.ys().delete();
                                } catch (Throwable unused3) {
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                ZAy.this.ZAy(interfaceC0113ZAy, z3);
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, edVar.ZAy() != 0 ? edVar.ZAy() : -700, (String) null);
                        ZAy.this.ZAy(interfaceC0113ZAy, false);
                    }
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                    ZAy.this.HFI.remove(strTH);
                    ZAy.this.qQ.remove(strTH);
                    ZAy.this.JXf.remove(hjq);
                    com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, -700, iOException.getMessage());
                    ZAy.this.ZAy(interfaceC0113ZAy, false);
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.core.QgL.JXf.ed.ZAy(hjq, -701, (String) null);
        ZAy(interfaceC0113ZAy, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final InterfaceC0113ZAy interfaceC0113ZAy, final boolean z3) {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0113ZAy interfaceC0113ZAy2 = interfaceC0113ZAy;
                if (interfaceC0113ZAy2 != null) {
                    interfaceC0113ZAy2.ZAy(z3);
                }
            }
        });
    }
}
