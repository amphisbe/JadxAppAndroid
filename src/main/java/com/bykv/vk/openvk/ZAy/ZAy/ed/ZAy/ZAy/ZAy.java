package com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed {
    private String ZAy = "video_reward_full";
    private String ed = "video_brand";
    private String JXf = "video_splash";

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f16646pc = "video_default";
    private String ys = null;
    private String HFI = null;
    private String qQ = null;
    private String CjQ = null;
    private String JEb = null;

    private List<com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ZAy> HFI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ZAy(new File(ZAy()).listFiles(), com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.JXf()));
        arrayList.add(new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ZAy(new File(ed()).listFiles(), com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed()));
        arrayList.add(new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ZAy(new File(ys()).listFiles(), com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.pc()));
        arrayList.add(new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ZAy(new File(JXf()).listFiles(), com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ys()));
        return arrayList;
    }

    private Set<String> qQ() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy zAy : com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.ZAy.values()) {
            if (zAy != null && zAy.ZAy() != null) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXfZAy = zAy.ZAy();
                hashSet.add(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.ed(jXfZAy.ys(), jXfZAy.uLe()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.JXf(jXfZAy.ys(), jXfZAy.uLe()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed.ed edVar : com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed.JXf.ZAy.values()) {
            if (edVar != null && edVar.ZAy() != null) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXfZAy2 = edVar.ZAy();
                hashSet.add(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.ed(jXfZAy2.ys(), jXfZAy2.uLe()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.JXf(jXfZAy2.ys(), jXfZAy2.uLe()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public String JXf() {
        if (this.JEb == null) {
            this.JEb = this.ys + File.separator + this.f16646pc;
            File file = new File(this.JEb);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.JEb;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public void ZAy(String str) {
        this.ys = str;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public String ed() {
        if (this.CjQ == null) {
            this.CjQ = this.ys + File.separator + this.JXf;
            File file = new File(this.CjQ);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.CjQ;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public synchronized void pc() {
        try {
            Set<String> setQQ = null;
            for (com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ZAy zAy : HFI()) {
                File[] fileArrZAy = zAy.ZAy();
                if (fileArrZAy != null && fileArrZAy.length >= zAy.ed()) {
                    if (setQQ == null) {
                        setQQ = qQ();
                    }
                    int iEd = zAy.ed() - 2;
                    if (iEd < 0) {
                        iEd = 0;
                    }
                    ZAy(zAy.ZAy(), iEd, setQQ);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String ys() {
        if (this.qQ == null) {
            this.qQ = this.ys + File.separator + this.ed;
            File file = new File(this.qQ);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.qQ;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public String ZAy() {
        if (this.HFI == null) {
            this.HFI = this.ys + File.separator + this.ZAy;
            File file = new File(this.HFI);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.HFI;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public long ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        if (TextUtils.isEmpty(jXf.ys()) || TextUtils.isEmpty(jXf.uLe())) {
            return 0L;
        }
        return com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.ZAy(jXf.ys(), jXf.uLe());
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed
    public boolean ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        if (TextUtils.isEmpty(jXf.ys()) || TextUtils.isEmpty(jXf.uLe())) {
            return false;
        }
        return new File(jXf.ys(), jXf.uLe()).exists();
    }

    private static void ZAy(File[] fileArr, int i7, Set<String> set) {
        if (i7 >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i7) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.ZAy.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i7 < listAsList.size()) {
                        File file = (File) listAsList.get(i7);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i7)).delete();
                        }
                        i7++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
