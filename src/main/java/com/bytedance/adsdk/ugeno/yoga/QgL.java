package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends YogaNodeJNIBase {
    public void TH() {
        long j = this.ZAy;
        if (j != 0) {
            this.ZAy = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }

    public void finalize() throws Throwable {
        try {
            TH();
        } finally {
            super.finalize();
        }
    }
}
