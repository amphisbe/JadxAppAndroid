package com.bytedance.adsdk.ed.JXf.ed;

/* JADX INFO: loaded from: classes.dex */
public class JEb implements JXf {
    private final boolean JXf;
    private final String ZAy;
    private final ZAy ed;

    public enum ZAy {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static ZAy ZAy(int i7) {
            return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public JEb(String str, ZAy zAy, boolean z3) {
        this.ZAy = str;
        this.ed = zAy;
        this.JXf = z3;
    }

    public boolean JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public ZAy ed() {
        return this.ed;
    }

    public String toString() {
        return "MergePaths{mode=" + this.ed + '}';
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.QgL(this);
    }
}
