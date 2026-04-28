package com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed;

import com.bytedance.sdk.component.ys.YF;

/* JADX INFO: loaded from: classes.dex */
public class ed implements YF {
    private int JXf;
    private long ZAy = 1048576;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.ys.pc.JXf.ZAy.JXf<String, byte[]> f18281pc;

    public ed(int i7, int i9) {
        this.JXf = i7;
        this.ed = i9;
        this.f18281pc = new com.bytedance.sdk.component.ys.pc.JXf.ZAy.JXf<>(i9);
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ed(String str) {
        return this.f18281pc.ZAy(str) != null;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, byte[] bArr) {
        if (str != null && bArr != null) {
            try {
                if (bArr.length > this.ZAy) {
                    return false;
                }
                this.f18281pc.ZAy(str, bArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public byte[] ZAy(String str) {
        try {
            return this.f18281pc.ZAy(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
