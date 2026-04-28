package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import com.bytedance.sdk.component.ed.ZAy.CjQ;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements CjQ.ZAy {
    int JXf = 0;
    List<com.bytedance.sdk.component.ed.ZAy.CjQ> ZAy;
    QgL ed;

    public JXf(List<com.bytedance.sdk.component.ed.ZAy.CjQ> list, QgL qgL) {
        this.ZAy = list;
        this.ed = qgL;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.CjQ.ZAy
    public QgL ZAy() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.CjQ.ZAy
    public bzE ZAy(QgL qgL) throws IOException {
        this.ed = qgL;
        int i7 = this.JXf + 1;
        this.JXf = i7;
        if (i7 >= this.ZAy.size()) {
            return null;
        }
        return this.ZAy.get(this.JXf).ZAy(this);
    }
}
