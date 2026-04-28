package com.bytedance.sdk.openadsdk.GEA.ed;

import com.bytedance.sdk.component.CjQ.JXf;
import com.bytedance.sdk.openadsdk.GEA.ZAy.pc;
import com.bytedance.sdk.openadsdk.GEA.ed;
import com.bytedance.sdk.openadsdk.core.uLe;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements JXf {
    @Override // com.bytedance.sdk.component.CjQ.JXf
    public void ZAy(final com.bytedance.sdk.component.CjQ.ed.ZAy zAy) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy();
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("stats_sdk_thread_num", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.ed.ZAy.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                com.bytedance.sdk.component.CjQ.ed.ZAy zAy2;
                if (!uLe.pc().yZ() || (zAy2 = zAy) == null || zAy2.ZAy() == null) {
                    return null;
                }
                return pc.ed().ZAy("stats_sdk_thread_num").ed(zAy.ZAy().toString());
            }
        });
    }
}
