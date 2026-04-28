package com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed;

import android.content.Context;
import com.applovin.impl.N;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.par;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private Context ZAy;
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private File f16648pc;
    private File ys;
    private volatile boolean JXf = false;
    private final List<ZAy.InterfaceC0046ZAy> HFI = new ArrayList();
    private volatile boolean qQ = false;

    public ed(Context context, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        this.f16648pc = null;
        this.ys = null;
        this.ZAy = context;
        this.ed = jXf;
        this.f16648pc = com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.ed(jXf.ys(), jXf.uLe());
        this.ys = com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ed.JXf(jXf.ys(), jXf.uLe());
    }

    private void JXf() {
        par.ZAy zAyEd = com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.pc() != null ? com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.pc().ed() : new par.ZAy("v_preload");
        long jBlP = this.ed.blP();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zAyEd.ZAy(jBlP, timeUnit).ed(this.ed.VN(), timeUnit).JXf(this.ed.nZD(), timeUnit);
        par parVarZAy = zAyEd.ZAy();
        QgL.ZAy zAy = new QgL.ZAy();
        final long length = this.f16648pc.length();
        int iHFI = this.ed.HFI();
        boolean zTH = this.ed.TH();
        int iPc = this.ed.pc();
        if (iPc > 0) {
            if (iPc >= this.ed.QgL()) {
                zTH = true;
            } else {
                iHFI = iPc;
            }
        }
        zAy.ZAy("videoPreload").ZAy(6);
        if (zTH) {
            zAy.ZAy("RANGE", N.k(length, "bytes=", "-")).ed(this.ed.NJ()).ZAy().ed();
        } else {
            zAy.ZAy("RANGE", "bytes=" + length + "-" + iHFI).ed(this.ed.NJ()).ZAy().ed();
        }
        parVarZAy.ZAy(zAy.ed()).ZAy(new com.bytedance.sdk.component.ed.ZAy.JXf() { // from class: com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed.ed.1
            @Override // com.bytedance.sdk.component.ed.ZAy.JXf
            public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, IOException iOException) {
                ed edVar2 = ed.this;
                edVar2.ZAy(edVar2.ed, 601, iOException.getMessage());
                JXf.ZAy(ed.this.ed);
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x0159 A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:63:0x014c, B:65:0x0159, B:68:0x0160), top: B:83:0x014c }] */
            @Override // com.bytedance.sdk.component.ed.ZAy.JXf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed r18, com.bytedance.sdk.component.ed.ZAy.bzE r19) throws java.io.IOException {
                /*
                    Method dump skipped, instruction units count: 419
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed.ed.AnonymousClass1.ZAy(com.bytedance.sdk.component.ed.ZAy.ed, com.bytedance.sdk.component.ed.ZAy.bzE):void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        try {
            this.ys.delete();
            this.f16648pc.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ys() {
        try {
            if (this.f16648pc.renameTo(this.ys)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f16648pc + " to " + this.ys + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean ed() {
        if (this.ys.exists()) {
            return true;
        }
        if (!this.ed.TH()) {
            if (this.f16648pc.length() >= this.ed.HFI()) {
                return true;
            }
            if (this.ed.pc() > 0 && this.f16648pc.length() >= this.ed.pc()) {
                return true;
            }
        }
        return false;
    }

    public void ZAy(ZAy.InterfaceC0046ZAy interfaceC0046ZAy) {
        if (this.qQ) {
            synchronized (ZAy.InterfaceC0046ZAy.class) {
                this.HFI.add(interfaceC0046ZAy);
            }
            return;
        }
        this.HFI.add(interfaceC0046ZAy);
        if (ed()) {
            this.ed.CjQ(1);
            ZAy(this.ed, 200);
            JXf.ZAy(this.ed);
        } else {
            this.qQ = true;
            this.ed.CjQ(0);
            JXf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
        synchronized (ZAy.InterfaceC0046ZAy.class) {
            try {
                for (ZAy.InterfaceC0046ZAy interfaceC0046ZAy : this.HFI) {
                    if (interfaceC0046ZAy != null) {
                        interfaceC0046ZAy.ed(jXf, i7);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf ZAy() {
        return this.ed;
    }

    public void ZAy(boolean z3) {
        this.JXf = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
        synchronized (ZAy.InterfaceC0046ZAy.class) {
            try {
                for (ZAy.InterfaceC0046ZAy interfaceC0046ZAy : this.HFI) {
                    if (interfaceC0046ZAy != null) {
                        interfaceC0046ZAy.ZAy(jXf, i7);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
        synchronized (ZAy.InterfaceC0046ZAy.class) {
            try {
                for (ZAy.InterfaceC0046ZAy interfaceC0046ZAy : this.HFI) {
                    if (interfaceC0046ZAy != null) {
                        interfaceC0046ZAy.ZAy(jXf, i7, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
