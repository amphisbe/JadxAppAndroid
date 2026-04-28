package com.bytedance.sdk.openadsdk.core.QgL.JXf;

import com.bytedance.sdk.component.utils.qQ;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends com.bytedance.sdk.openadsdk.ed.ed {
    public JXf(int i7, int i9) {
        super(i7, i9);
    }

    @Override // com.bytedance.sdk.openadsdk.ed.ed, com.bytedance.sdk.openadsdk.ed.ZAy
    public void ZAy(List<File> list) {
        int size = list.size();
        if (ZAy(0L, size)) {
            return;
        }
        for (File file : list) {
            qQ.JXf(file);
            size--;
            if (ZAy(file, 0L, size)) {
                return;
            }
        }
    }

    public JXf(int i7, int i9, boolean z3) {
        super(i7, i9);
        this.ZAy = z3;
    }
}
