package com.bytedance.sdk.component.ys.JXf.ZAy.ZAy;

import android.util.Log;
import com.bytedance.sdk.component.utils.cMH;
import com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ed implements com.bytedance.sdk.component.ys.JXf {
    private long ZAy;
    private ZAy ed;

    public ed(File file, long j, ExecutorService executorService) {
        this.ZAy = j;
        try {
            this.ed = ZAy.ZAy(file, 20210302, 1, j, executorService);
        } catch (IOException e2) {
            Log.w("LruCountDiskCache", e2.toString());
        }
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public boolean ed(String str) {
        try {
            try {
                ZAy.JXf jXfZAy = this.ed.ZAy(str);
                boolean z3 = jXfZAy != null;
                cMH.ZAy(jXfZAy);
                return z3;
            } catch (IOException e2) {
                Log.w("LruCountDiskCache", e2.getMessage());
                cMH.ZAy(null);
                return false;
            }
        } catch (Throwable th) {
            cMH.ZAy(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.bytedance.sdk.component.ys.ZAy
    /* JADX INFO: renamed from: ed, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] ZAy(String str) throws Throwable {
        Closeable closeable;
        ?? r7;
        ByteArrayOutputStream byteArrayOutputStream;
        ZAy zAy = this.ed;
        ?? r12 = 0;
        if (zAy != null) {
            try {
                if (str != 0) {
                    try {
                        ZAy.JXf jXfZAy = zAy.ZAy((String) str);
                        if (jXfZAy == null) {
                            cMH.ZAy(null);
                            cMH.ZAy(null);
                            return null;
                        }
                        str = jXfZAy.ZAy(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i7 = str.read(bArr);
                                        if (i7 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i7);
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    r7 = str;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                byteArrayOutputStream = null;
                                r7 = str;
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                r12 = str;
                                cMH.ZAy(r12);
                                cMH.ZAy(closeable);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        cMH.ZAy(str);
                        cMH.ZAy(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e11) {
                        e = e11;
                        r7 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        cMH.ZAy(r12);
                        cMH.ZAy(closeable);
                        throw th;
                    }
                    Log.w("LruCountDiskCache", e.toString());
                    cMH.ZAy(r7);
                    cMH.ZAy(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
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
        try {
            ZAy.JXf jXfZAy = zAy.ZAy(str);
            if (jXfZAy != null) {
                return jXfZAy.ZAy(0);
            }
        } catch (IOException e2) {
            Log.w("LruCountDiskCache", e2.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, byte[] bArr) throws Throwable {
        Closeable closeable;
        ZAy zAy = this.ed;
        if (zAy == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable2 = null;
        ZAy.C0091ZAy c0091ZAy = null;
        try {
            try {
                ZAy.C0091ZAy c0091ZAyEd = zAy.ed(str);
                try {
                    if (c0091ZAyEd == null) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                        cMH.ZAy(null);
                        return false;
                    }
                    OutputStream outputStreamZAy = c0091ZAyEd.ZAy(0);
                    if (outputStreamZAy == ZAy.JXf) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                        cMH.ZAy(outputStreamZAy);
                        return false;
                    }
                    outputStreamZAy.write(bArr);
                    c0091ZAyEd.ZAy();
                    this.ed.ZAy();
                    cMH.ZAy(outputStreamZAy);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    closeable = null;
                    c0091ZAy = c0091ZAyEd;
                    try {
                        Log.w("LruCountDiskCache", e.toString());
                        if (c0091ZAy != null) {
                            try {
                                c0091ZAy.ed();
                            } catch (IOException unused) {
                            }
                        }
                        cMH.ZAy(closeable);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = closeable;
                        cMH.ZAy(closeable2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cMH.ZAy(closeable2);
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            closeable = null;
        }
    }
}
