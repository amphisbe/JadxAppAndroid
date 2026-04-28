package com.bytedance.sdk.component.ys.pc.JXf.ZAy.ZAy;

import com.bytedance.sdk.component.utils.cMH;
import com.bytedance.sdk.component.ys.JXf;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JXf {
    private int ZAy;
    private ZAy ed;

    public ed(File file, long j) {
        int i7 = (int) j;
        this.ZAy = i7;
        this.ed = ZAy.ZAy(i7, file);
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public boolean ed(String str) {
        try {
            InputStream inputStreamZAy = this.ed.ZAy(str);
            boolean z3 = inputStreamZAy != null;
            cMH.ZAy(inputStreamZAy);
            return z3;
        } catch (Throwable th) {
            try {
                th.getMessage();
                return false;
            } finally {
                cMH.ZAy(null);
            }
        }
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    /* JADX INFO: renamed from: ed, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] ZAy(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStreamZAy;
        ZAy zAy = this.ed;
        if (zAy != null && str != null) {
            try {
                inputStreamZAy = zAy.ZAy(str);
                if (inputStreamZAy != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (IOException unused) {
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = null;
                        cMH.ZAy(inputStreamZAy);
                        cMH.ZAy(byteArrayOutputStream);
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i7 = inputStreamZAy.read(bArr);
                            if (i7 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i7);
                        }
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                        cMH.ZAy(inputStreamZAy);
                        cMH.ZAy(byteArrayOutputStream);
                        throw th;
                    }
                } else {
                    byteArrayOutputStream = null;
                }
                if (byteArrayOutputStream != null) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    cMH.ZAy(inputStreamZAy);
                    cMH.ZAy(byteArrayOutputStream);
                    return byteArray;
                }
            } catch (IOException unused3) {
                inputStreamZAy = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th = th4;
                inputStreamZAy = null;
            }
            cMH.ZAy(inputStreamZAy);
            cMH.ZAy(byteArrayOutputStream);
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.ys.JXf
    public InputStream ZAy(String str) {
        ZAy zAy = this.ed;
        if (zAy == null) {
            return null;
        }
        return zAy.ZAy(str);
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, byte[] bArr) {
        ZAy zAy = this.ed;
        if (zAy == null || bArr == null || str == null) {
            return false;
        }
        return zAy.ZAy(str, bArr);
    }
}
