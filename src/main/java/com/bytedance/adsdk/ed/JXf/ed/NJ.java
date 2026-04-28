package com.bytedance.adsdk.ed.JXf.ed;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NJ implements JXf {
    private final boolean JXf;
    private final String ZAy;
    private final List<JXf> ed;

    public NJ(String str, List<JXf> list, boolean z3) {
        this.ZAy = str;
        this.ed = list;
        this.JXf = z3;
    }

    public boolean JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public List<JXf> ed() {
        return this.ed;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.ZAy + "' Shapes: " + Arrays.toString(this.ed.toArray()) + '}';
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new com.bytedance.adsdk.ed.ZAy.ZAy.pc(jEb, zAy, this, qQVar);
    }
}
