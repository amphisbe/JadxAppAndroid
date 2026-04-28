package com.bytedance.sdk.openadsdk.core.model;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private com.bytedance.sdk.openadsdk.core.par.pc ZAy = new com.bytedance.sdk.openadsdk.core.par.pc();
    private Set<com.bytedance.sdk.openadsdk.core.par.cMH> ed = new HashSet();

    public com.bytedance.sdk.openadsdk.core.par.pc ZAy() {
        return this.ZAy;
    }

    public Set<com.bytedance.sdk.openadsdk.core.par.cMH> ed() {
        return this.ed;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.par.pc pcVar) {
        if (pcVar == null) {
            pcVar = new com.bytedance.sdk.openadsdk.core.par.pc();
        }
        this.ZAy = pcVar;
    }

    public void ed(Set<com.bytedance.sdk.openadsdk.core.par.cMH> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        this.ed.addAll(set);
    }

    public void ZAy(Set<com.bytedance.sdk.openadsdk.core.par.cMH> set) {
        this.ed = set;
    }

    public void ZAy(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.par.pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.ZAy(hjq);
        }
    }
}
