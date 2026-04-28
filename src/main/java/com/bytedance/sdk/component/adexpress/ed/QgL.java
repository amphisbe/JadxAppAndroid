package com.bytedance.sdk.component.adexpress.ed;

import com.bytedance.sdk.component.adexpress.ed.cMH;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class QgL implements cMH.ZAy {
    private JEb JXf;
    GEA ZAy;
    private List<cMH> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AtomicBoolean f18225pc = new AtomicBoolean(false);

    public QgL(List<cMH> list, JEb jEb) {
        this.ed = list;
        this.JXf = jEb;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public boolean JXf() {
        return this.f18225pc.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public void ZAy() {
        this.JXf.pc();
        Iterator<cMH> it = this.ed.iterator();
        while (it.hasNext() && !it.next().ZAy(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public boolean ed(cMH cmh) {
        int iIndexOf = this.ed.indexOf(cmh);
        return iIndexOf < this.ed.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public GEA ed() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public void ZAy(cMH cmh) {
        int iIndexOf = this.ed.indexOf(cmh);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.ed.size()) {
                return;
            }
        } while (!this.ed.get(iIndexOf).ZAy(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public void ZAy(GEA gea) {
        this.ZAy = gea;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH.ZAy
    public void ZAy(boolean z3) {
        this.f18225pc.getAndSet(z3);
    }
}
