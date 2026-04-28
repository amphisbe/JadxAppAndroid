package com.bytedance.sdk.component.ys.JXf.ZAy.ed;

import com.bytedance.sdk.component.ys.YF;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements YF {
    private com.bytedance.sdk.component.ys.JXf.ZAy.JXf<String, byte[]> JXf;
    private int ZAy;
    private int ed;

    public JXf(int i7, int i9) {
        this.ed = i7;
        this.ZAy = i9;
        this.JXf = new com.bytedance.sdk.component.ys.JXf.ZAy.JXf<String, byte[]>(i7) { // from class: com.bytedance.sdk.component.ys.JXf.ZAy.ed.JXf.1
            @Override // com.bytedance.sdk.component.ys.JXf.ZAy.JXf
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public int ed(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ed(String str) {
        return this.JXf.ZAy(str) != null;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.JXf.ZAy(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public byte[] ZAy(String str) {
        return this.JXf.ZAy(str);
    }
}
