package com.bytedance.sdk.component.ZAy;

/* JADX INFO: loaded from: classes.dex */
public abstract class pc<P, R> extends com.bytedance.sdk.component.ZAy.ed<P, R> {
    private HFI JXf;
    private boolean ZAy = true;
    private ZAy ed;

    public interface ZAy {
        void ZAy(Object obj);

        void ZAy(Throwable th);
    }

    public interface ed {
        pc ZAy();
    }

    private boolean HFI() {
        if (this.ZAy) {
            return true;
        }
        JEb.ZAy(new IllegalStateException("Jsb async call already finished: " + ZAy() + ", hashcode: " + hashCode()));
        return false;
    }

    public final void JXf() {
        ZAy((Throwable) null);
    }

    @Override // com.bytedance.sdk.component.ZAy.ed
    public /* bridge */ /* synthetic */ String ZAy() {
        return super.ZAy();
    }

    public abstract void ZAy(P p7, HFI hfi) throws Exception;

    public void pc() {
        this.ZAy = false;
        this.JXf = null;
    }

    public void ys() {
        pc();
    }

    public final void ZAy(R r7) {
        if (HFI()) {
            this.ed.ZAy(r7);
            pc();
        }
    }

    public final void ZAy(Throwable th) {
        if (HFI()) {
            this.ed.ZAy(th);
            pc();
        }
    }

    public void ZAy(P p7, HFI hfi, ZAy zAy) throws Exception {
        this.JXf = hfi;
        this.ed = zAy;
        ZAy(p7, hfi);
    }
}
