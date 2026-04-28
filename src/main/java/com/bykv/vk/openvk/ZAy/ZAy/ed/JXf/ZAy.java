package com.bykv.vk.openvk.ZAy.ZAy.ed.JXf;

import com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy implements JXf {
    private JXf.pc CjQ;
    private JXf.qQ HFI;
    private JXf.ed JXf;
    protected boolean ZAy = false;
    private JXf.ys ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private JXf.ZAy f16641pc;
    private JXf.InterfaceC0047JXf qQ;
    private JXf.HFI ys;

    public final void JXf() {
        try {
            JXf.ed edVar = this.JXf;
            if (edVar != null) {
                edVar.ZAy(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.ys ysVar) {
        this.ed = ysVar;
    }

    public final void ed() {
        try {
            JXf.ys ysVar = this.ed;
            if (ysVar != null) {
                ysVar.ed(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void pc() {
        try {
            JXf.HFI hfi = this.ys;
            if (hfi != null) {
                hfi.JXf(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.ed edVar) {
        this.JXf = edVar;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.ZAy zAy) {
        this.f16641pc = zAy;
    }

    public final boolean ed(int i7, int i9) {
        try {
            JXf.pc pcVar = this.CjQ;
            if (pcVar != null) {
                if (pcVar.ed(this, i7, i9)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.HFI hfi) {
        this.ys = hfi;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.InterfaceC0047JXf interfaceC0047JXf) {
        this.qQ = interfaceC0047JXf;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.pc pcVar) {
        this.CjQ = pcVar;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public final void ZAy(JXf.qQ qQVar) {
        this.HFI = qQVar;
    }

    public void ZAy() {
        this.ed = null;
        this.f16641pc = null;
        this.JXf = null;
        this.ys = null;
        this.HFI = null;
        this.qQ = null;
        this.CjQ = null;
    }

    public final void ZAy(int i7) {
        try {
            JXf.ZAy zAy = this.f16641pc;
            if (zAy != null) {
                zAy.ZAy(this, i7);
            }
        } catch (Throwable unused) {
        }
    }

    public final void ZAy(int i7, int i9, int i10, int i11) {
        try {
            JXf.qQ qQVar = this.HFI;
            if (qQVar != null) {
                qQVar.ZAy(this, i7, i9, i10, i11);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean ZAy(int i7, int i9) {
        try {
            JXf.InterfaceC0047JXf interfaceC0047JXf = this.qQ;
            if (interfaceC0047JXf != null) {
                if (interfaceC0047JXf.ZAy(this, i7, i9)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(boolean z3) {
        this.ZAy = z3;
    }
}
