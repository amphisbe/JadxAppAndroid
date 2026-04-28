package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private final List<nZD> ZAy = new ArrayList();

    public void ZAy(nZD nzd) {
        this.ZAy.add(nzd);
    }

    public void ZAy(Path path) {
        for (int size = this.ZAy.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.ed.HFI.HFI.ZAy(path, this.ZAy.get(size));
        }
    }
}
