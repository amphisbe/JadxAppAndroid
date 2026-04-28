package com.bytedance.sdk.component.ys.pc.JXf;

import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.blP;
import com.bytedance.sdk.component.ys.par;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy<T> {
    private JXf ZAy;
    private blP ed;

    public ZAy(JXf jXf, blP blp) {
        this.ZAy = jXf;
        this.ed = blp;
    }

    public void ZAy(par<T> parVar) {
        try {
            blP blp = this.ed;
            if (blp != null) {
                blp.ZAy("success", this.ZAy);
            }
            String strVN = this.ZAy.VN();
            Map<String, List<JXf>> mapJEb = this.ZAy.uLe().JEb();
            List<JXf> list = mapJEb.get(strVN);
            if (list == null) {
                NJ njCjQ = this.ZAy.CjQ();
                if (njCjQ != null) {
                    njCjQ.toString();
                    this.ZAy.cMH();
                    njCjQ.ZAy(parVar);
                }
            } else {
                synchronized (list) {
                    try {
                        list.size();
                        for (JXf jXf : list) {
                            NJ njCjQ2 = jXf.CjQ();
                            if (njCjQ2 != null) {
                                njCjQ2.toString();
                                jXf.cMH();
                                njCjQ2.ZAy(parVar);
                            }
                        }
                        list.clear();
                        mapJEb.remove(strVN);
                    } finally {
                    }
                }
            }
            blP blp2 = this.ed;
            if (blp2 != null) {
                blp2.ed("success", this.ZAy);
            }
        } catch (Throwable unused) {
        }
    }

    public void ZAy(int i7, String str, Throwable th) {
        try {
            blP blp = this.ed;
            if (blp != null) {
                blp.ZAy("failed", this.ZAy);
            }
            String strVN = this.ZAy.VN();
            Map<String, List<JXf>> mapJEb = this.ZAy.uLe().JEb();
            List<JXf> list = mapJEb.get(strVN);
            if (list == null) {
                NJ njCjQ = this.ZAy.CjQ();
                if (njCjQ != null) {
                    njCjQ.ZAy(i7, str, th);
                }
            } else {
                synchronized (list) {
                    try {
                        Iterator<JXf> it = list.iterator();
                        while (it.hasNext()) {
                            NJ njCjQ2 = it.next().CjQ();
                            if (njCjQ2 != null) {
                                njCjQ2.toString();
                                njCjQ2.ZAy(i7, str, th);
                            }
                        }
                        list.clear();
                        mapJEb.remove(strVN);
                    } finally {
                    }
                }
            }
            blP blp2 = this.ed;
            if (blp2 != null) {
                blp2.ed("failed", this.ZAy);
            }
        } catch (Throwable unused) {
        }
    }
}
