package com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy;

import Z1.a;
import android.content.Context;
import com.bytedance.sdk.component.ed.ZAy.GEA;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.bytedance.sdk.component.utils.VN;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JXf {
    private File JXf;
    private RandomAccessFile cMH;
    private final com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private File f16647pc;
    private long ys;
    private volatile long ZAy = -2147483648L;
    private final Object ed = new Object();
    private volatile long HFI = -1;
    private volatile int qQ = -100;
    private volatile boolean CjQ = false;
    private volatile boolean JEb = false;

    public ed(Context context, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        this.ys = 0L;
        this.cMH = null;
        this.par = jXf;
        try {
            this.JXf = com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.ed(jXf.ys(), jXf.uLe());
            this.f16647pc = com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.JXf(jXf.ys(), jXf.uLe());
            if (pc()) {
                this.cMH = new RandomAccessFile(this.f16647pc, "r");
            } else {
                this.cMH = new RandomAccessFile(this.JXf, "rw");
            }
            if (pc()) {
                return;
            }
            this.ys = this.JXf.length();
            ZAy();
        } catch (Throwable unused) {
            jXf.NJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HFI() throws IOException {
        synchronized (this.ed) {
            if (pc()) {
                this.par.NJ();
                this.par.uLe();
                return;
            }
            try {
            } finally {
            }
            if (!this.JXf.renameTo(this.f16647pc)) {
                throw new IOException("Error renaming file " + this.JXf + " to " + this.f16647pc + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.cMH;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.cMH = new RandomAccessFile(this.f16647pc, "rw");
            this.par.uLe();
            this.par.NJ();
        }
    }

    private boolean pc() {
        return this.f16647pc.exists();
    }

    private long ys() {
        return pc() ? this.f16647pc.length() : this.JXf.length();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.JXf
    public long JXf() throws IOException {
        if (pc()) {
            this.ZAy = this.f16647pc.length();
        } else {
            synchronized (this.ed) {
                int i7 = 0;
                while (this.ZAy == -2147483648L) {
                    try {
                        i7 += 15;
                        try {
                            this.ed.wait(5L);
                            if (i7 > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.ZAy;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.JXf
    public void ed() {
        try {
            if (!this.CjQ) {
                this.cMH.close();
            }
            File file = this.JXf;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f16647pc;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.CjQ = true;
    }

    public void ZAy() {
        par.ZAy zAy;
        if (com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.pc() != null) {
            zAy = com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.pc().ed();
        } else {
            zAy = new par.ZAy("v_cache");
        }
        long jBlP = this.par.blP();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zAy.ZAy(jBlP, timeUnit).ed(this.par.VN(), timeUnit).JXf(this.par.nZD(), timeUnit);
        par parVarZAy = zAy.ZAy();
        this.par.uLe();
        parVarZAy.ZAy(new QgL.ZAy().ZAy("RANGE", a.g(this.ys, "-", new StringBuilder("bytes="))).ed(this.par.NJ()).ZAy().ZAy("videoLoadWhenPlaying").ZAy(9).ed()).ZAy(new com.bytedance.sdk.component.ed.ZAy.JXf() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.ed.1
            @Override // com.bytedance.sdk.component.ed.ZAy.JXf
            public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, IOException iOException) {
                ed.this.ZAy(30000, iOException.getMessage());
            }

            @Override // com.bytedance.sdk.component.ed.ZAy.JXf
            public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, bzE bze) throws IOException {
                GEA geaHFI;
                boolean z3;
                boolean z7;
                long length;
                long j;
                if (bze == null) {
                    ed.this.ZAy(Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE, "response is empty");
                    return;
                }
                InputStream inputStreamJXf = null;
                try {
                    ed.this.JEb = bze.pc();
                    if (ed.this.JEb) {
                        geaHFI = bze.HFI();
                        try {
                            if (ed.this.JEb && geaHFI != null) {
                                ed.this.ZAy = geaHFI.ZAy() + ed.this.ys;
                                inputStreamJXf = geaHFI.JXf();
                            }
                            if (inputStreamJXf == null) {
                                ed.this.ZAy(Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, "input_stream is empty");
                                if (inputStreamJXf != null) {
                                    try {
                                        inputStreamJXf.close();
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                if (z7) {
                                    if (length == j) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            }
                            byte[] bArr = new byte[8192];
                            long j9 = ed.this.ys;
                            long j10 = 0;
                            loop0: while (true) {
                                int i7 = 0;
                                do {
                                    int i9 = inputStreamJXf.read(bArr, i7, 8192 - i7);
                                    if (i9 == -1) {
                                        break loop0;
                                    }
                                    i7 += i9;
                                    j10 += (long) i9;
                                    z3 = j10 % 8192 == 0 || j10 == ed.this.ZAy - ed.this.ys;
                                    long unused2 = ed.this.ZAy;
                                    long unused3 = ed.this.ys;
                                    ed.this.par.uLe();
                                    ed.this.par.NJ();
                                } while (!z3);
                                synchronized (ed.this.ed) {
                                    com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.ZAy(ed.this.cMH, bArr, Long.valueOf(j9).intValue(), i7, ed.this.par.uLe());
                                }
                                j9 += (long) i7;
                            }
                            long unused4 = ed.this.ys;
                            long unused5 = ed.this.ZAy;
                            long unused6 = ed.this.ZAy;
                            long unused7 = ed.this.ys;
                            ed.this.par.NJ();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                ed.this.ZAy(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, th.getMessage());
                                if (inputStreamJXf != null) {
                                    try {
                                        inputStreamJXf.close();
                                    } catch (Throwable unused8) {
                                        return;
                                    }
                                }
                                if (geaHFI != null) {
                                    geaHFI.close();
                                }
                                bze.close();
                                if (ed.this.JEb && ed.this.JXf.length() == ed.this.ZAy) {
                                    ed.this.HFI();
                                    return;
                                }
                                return;
                            } finally {
                                if (inputStreamJXf != null) {
                                    try {
                                        inputStreamJXf.close();
                                    } catch (Throwable unused9) {
                                    }
                                }
                                if (geaHFI != null) {
                                    geaHFI.close();
                                }
                                bze.close();
                                if (ed.this.JEb && ed.this.JXf.length() == ed.this.ZAy) {
                                    ed.this.HFI();
                                }
                            }
                        }
                    } else {
                        ed.this.ZAy(bze.JXf(), bze.ys());
                        geaHFI = null;
                    }
                    if (inputStreamJXf != null) {
                        try {
                            inputStreamJXf.close();
                        } catch (Throwable unused10) {
                            return;
                        }
                    }
                    if (geaHFI != null) {
                        geaHFI.close();
                    }
                    bze.close();
                    if (ed.this.JEb && ed.this.JXf.length() == ed.this.ZAy) {
                        ed.this.HFI();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    geaHFI = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, String str) {
        JSONObject jSONObjectJXf;
        this.JEb = false;
        this.qQ = i7;
        this.ZAy = this.HFI;
        VN.ed("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i7), " ", str);
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf = this.par;
        if (jXf == null || !jXf.ZAy() || (jSONObjectJXf = this.par.JXf()) == null) {
            return;
        }
        try {
            jSONObjectJXf.put("error_real_code", i7);
            jSONObjectJXf.put("error_real_msg", str);
        } catch (Throwable th) {
            VN.ZAy("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.JXf
    public int ZAy(long j, byte[] bArr, int i7, int i9) throws IOException {
        try {
            if (j == this.ZAy) {
                return -1;
            }
            int i10 = 0;
            int i11 = 0;
            while (!this.CjQ) {
                synchronized (this.ed) {
                    try {
                        if (j < ys()) {
                            this.cMH.seek(j);
                            i11 = this.cMH.read(bArr, i7, i9);
                        } else {
                            i10 += 33;
                            this.ed.wait(33L);
                        }
                    } finally {
                    }
                }
                if (i11 > 0) {
                    return i11;
                }
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf = this.par;
                if (jXf != null && jXf.ZAy() && this.qQ != -100 && (!this.JEb || this.ZAy == this.HFI)) {
                    throw new IOException();
                }
                if (i10 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }
}
