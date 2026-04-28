package com.bytedance.adsdk.ugeno.pc.ZAy;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JXf {
    private List<pc> ZAy = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.pc.ZAy.JXf
    public void ZAy(pc pcVar) {
        this.ZAy.add(pcVar);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ZAy.JXf
    public void ZAy(String str) {
        if (this.ZAy.isEmpty()) {
            return;
        }
        Iterator<pc> it = this.ZAy.iterator();
        while (it.hasNext()) {
            it.next().ZAy(str);
        }
    }
}
