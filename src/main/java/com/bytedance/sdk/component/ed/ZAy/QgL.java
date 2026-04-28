package com.bytedance.sdk.component.ed.ZAy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class QgL {
    public par ZAy;
    public com.bytedance.sdk.component.JXf.ZAy.ZAy ed = new com.bytedance.sdk.component.JXf.ZAy.ZAy();

    public static class ZAy {
        String CjQ;
        TH HFI;
        qQ JXf;
        com.bytedance.sdk.component.ed.ZAy.ZAy ZAy;
        Map<String, List<String>> ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        String f18235pc;
        int qQ;
        Object ys;

        public ZAy() {
            this.ed = new HashMap();
        }

        public ZAy ZAy(com.bytedance.sdk.component.ed.ZAy.ZAy zAy) {
            this.ZAy = zAy;
            return this;
        }

        public ZAy ed(String str) {
            return ZAy(qQ.JXf(str));
        }

        public ZAy ZAy(String str) {
            this.CjQ = str;
            return this;
        }

        public ZAy ed(String str, String str2) {
            if (!this.ed.containsKey(str)) {
                this.ed.put(str, new ArrayList());
            }
            this.ed.get(str).add(str2);
            return this;
        }

        public ZAy(QgL qgL) {
            this.JXf = qgL.ed();
            this.f18235pc = qgL.JXf();
            this.ed = qgL.pc();
            this.ys = qgL.ZAy();
            this.HFI = qgL.CjQ();
            this.ZAy = qgL.ys();
            this.qQ = qgL.qQ();
            this.CjQ = qgL.HFI();
        }

        public ZAy ZAy(int i7) {
            this.qQ = i7;
            return this;
        }

        public ZAy ZAy(Object obj) {
            this.ys = obj;
            return this;
        }

        public ZAy ZAy(qQ qQVar) {
            this.JXf = qQVar;
            return this;
        }

        public QgL ed() {
            return new QgL() { // from class: com.bytedance.sdk.component.ed.ZAy.QgL.ZAy.1
                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public TH CjQ() {
                    return ZAy.this.HFI;
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public String HFI() {
                    return ZAy.this.CjQ;
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public String JXf() {
                    return ZAy.this.f18235pc;
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public Object ZAy() {
                    return ZAy.this.ys;
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public qQ ed() {
                    return ZAy.this.JXf;
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public Map pc() {
                    return ZAy.this.ed;
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public int qQ() {
                    return ZAy.this.qQ;
                }

                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.QgL
                public com.bytedance.sdk.component.ed.ZAy.ZAy ys() {
                    return ZAy.this.ZAy;
                }
            };
        }

        public ZAy ZAy(String str, String str2) {
            return ed(str, str2);
        }

        public ZAy ZAy() {
            return ZAy("GET", (TH) null);
        }

        private ZAy ZAy(String str, TH th) {
            this.f18235pc = str;
            this.HFI = th;
            return this;
        }

        public ZAy ZAy(TH th) {
            return ZAy("POST", th);
        }
    }

    public TH CjQ() {
        return null;
    }

    public abstract String HFI();

    public ZAy JEb() {
        return new ZAy(this);
    }

    public abstract String JXf();

    public abstract Object ZAy();

    public void ZAy(par parVar) {
        this.ZAy = parVar;
    }

    public abstract qQ ed();

    public abstract Map<String, List<String>> pc();

    public abstract int qQ();

    public abstract com.bytedance.sdk.component.ed.ZAy.ZAy ys();
}
