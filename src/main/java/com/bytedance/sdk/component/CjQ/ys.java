package com.bytedance.sdk.component.CjQ;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static cMH ZAy = new cMH() { // from class: com.bytedance.sdk.component.CjQ.ys.1
        @Override // com.bytedance.sdk.component.CjQ.cMH
        public JEb createThreadFactory(int i7, String str) {
            return new JEb(i7, str);
        }
    };

    public static void ZAy(cMH cmh) {
        ZAy = cmh;
    }

    public static cMH ZAy() {
        return ZAy;
    }
}
