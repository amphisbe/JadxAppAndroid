package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.utils.VN;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf {
    private static int JXf = 20;
    private boolean CjQ;
    private final Context ZAy;
    private boolean ys;
    protected final List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ed = new ArrayList();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> f18129pc = new ArrayList();
    private boolean HFI = false;
    private volatile boolean qQ = false;
    private final Runnable JEb = new Runnable() { // from class: com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf.1
        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (JXf.this) {
                try {
                    JXf.this.qQ = false;
                    if (JXf.this.ed.isEmpty()) {
                        JXf.this.HFI = false;
                        return;
                    }
                    if (JXf.this.ys) {
                        Iterator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> it = JXf.this.ed.iterator();
                        while (it.hasNext()) {
                            JXf.this.f18129pc.add(it.next());
                        }
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(JXf.this.ed);
                    }
                    JXf.this.ed.clear();
                    JXf.this.HFI = false;
                    if (arrayList != null) {
                        JXf.this.pc(arrayList);
                        return;
                    }
                    JXf jXf = JXf.this;
                    jXf.pc(jXf.f18129pc);
                    JXf.this.f18129pc.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public JXf(Context context) {
        this.CjQ = true;
        this.ZAy = context;
        try {
            com.bytedance.sdk.component.HFI.ZAy.ys ysVarNJ = CjQ.qQ().NJ();
            if (ysVarNJ != null) {
                this.CjQ = ysVarNJ.NJ();
                this.ys = ysVarNJ.uLe();
                JXf = ysVarNJ.YF();
            }
            VN.ZAy("DBInsertMemRepo", "enableOpt:" + this.CjQ + ",BATCH_SIZE:" + JXf, Boolean.valueOf(this.ys));
        } catch (Throwable unused) {
        }
    }

    public long HFI() {
        return 10000L;
    }

    public synchronized void JXf(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> it = this.ed.iterator();
                    while (it.hasNext()) {
                        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy next = it.next();
                        if (next != null) {
                            String strJXf = next.JXf();
                            if (!TextUtils.isEmpty(strJXf) && list.contains(strJXf)) {
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    ed();
                    th.getMessage();
                }
            }
        }
    }

    public abstract String ed();

    public void pc(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), ed(), list);
    }

    public Context ys() {
        return this.ZAy;
    }

    private void ZAy() {
        if (!this.HFI) {
            com.bytedance.sdk.component.HFI.ZAy.qQ.ZAy.ZAy().postDelayed(this.JEb, this.ys ? HFI() : com.bytedance.sdk.component.HFI.ZAy.qQ.ZAy.ed());
            this.HFI = true;
        }
        if (this.CjQ && this.ed.size() >= JXf && !this.qQ) {
            com.bytedance.sdk.component.HFI.ZAy.qQ.ZAy.ZAy().removeCallbacks(this.JEb);
            com.bytedance.sdk.component.HFI.ZAy.qQ.ZAy.ZAy().post(this.JEb);
            this.HFI = true;
            this.qQ = true;
        }
    }

    public synchronized void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        if (zAy.qQ() != null && !TextUtils.isEmpty(zAy.JXf())) {
            this.ed.add(zAy);
            ZAy();
        }
    }
}
