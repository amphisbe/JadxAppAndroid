package com.bytedance.sdk.openadsdk.ed;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy {
    private int JXf;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private volatile boolean f18615pc;

    public ed(int i7, int i9) {
        this.ed = 15;
        this.JXf = 3;
        if (i7 <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.ed = i7;
        this.JXf = i9;
    }

    private void JXf(List<File> list) {
        long jEd = ed(list);
        int size = list.size();
        if (ZAy(jEd, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jEd -= length;
            }
            if (ZAy(file, jEd, size)) {
                return;
            }
        }
    }

    private void pc(List<File> list) {
        long jEd;
        int size;
        boolean zZAy;
        if (list != null) {
            try {
                if (list.size() == 0 || (zZAy = ZAy((jEd = ed(list)), (size = list.size())))) {
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !zZAy) {
                        ((Long) entry.getKey()).getClass();
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            jEd -= length;
                        }
                        if (ZAy(file2, jEd, size)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ed.ZAy
    public boolean ZAy(long j, int i7) {
        return i7 <= this.ed;
    }

    @Override // com.bytedance.sdk.openadsdk.ed.ZAy
    public boolean ZAy(File file, long j, int i7) {
        return i7 <= this.JXf;
    }

    @Override // com.bytedance.sdk.openadsdk.ed.ZAy
    public void ZAy(List<File> list) {
        if (this.f18615pc) {
            pc(list);
            this.f18615pc = false;
        } else {
            JXf(list);
        }
    }

    public ed(int i7, int i9, boolean z3) {
        this.ed = 15;
        this.JXf = 3;
        if (i7 > 0) {
            this.ed = i7;
            this.JXf = i9;
            this.f18615pc = z3;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
