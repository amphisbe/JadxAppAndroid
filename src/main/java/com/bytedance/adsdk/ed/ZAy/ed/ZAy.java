package com.bytedance.adsdk.ed.ZAy.ed;

import Z1.a;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy<K, A> {
    protected com.bytedance.adsdk.ed.qQ.ed<A> JXf;
    private final JXf<K> ys;
    final List<InterfaceC0052ZAy> ZAy = new ArrayList(1);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f17180pc = false;
    protected float ed = 0.0f;
    private A HFI = null;
    private float qQ = -1.0f;
    private float CjQ = -1.0f;

    public interface JXf<T> {
        float JXf();

        boolean ZAy();

        boolean ZAy(float f5);

        com.bytedance.adsdk.ed.qQ.ZAy<T> ed();

        boolean ed(float f5);

        float pc();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.ZAy.ed.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0052ZAy {
        void ZAy();
    }

    public static final class ed<T> implements JXf<T> {
        private ed() {
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public float JXf() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ZAy() {
            return true;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public com.bytedance.adsdk.ed.qQ.ZAy<T> ed() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public float pc() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ZAy(float f5) {
            return false;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ed(float f5) {
            throw new IllegalStateException("not implemented");
        }
    }

    public static final class pc<T> implements JXf<T> {
        private final List<? extends com.bytedance.adsdk.ed.qQ.ZAy<T>> ZAy;
        private com.bytedance.adsdk.ed.qQ.ZAy<T> JXf = null;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private float f17181pc = -1.0f;
        private com.bytedance.adsdk.ed.qQ.ZAy<T> ed = JXf(0.0f);

        public pc(List<? extends com.bytedance.adsdk.ed.qQ.ZAy<T>> list) {
            this.ZAy = list;
        }

        private com.bytedance.adsdk.ed.qQ.ZAy<T> JXf(float f5) {
            com.bytedance.adsdk.ed.qQ.ZAy<T> zAy = (com.bytedance.adsdk.ed.qQ.ZAy) a.d(1, this.ZAy);
            if (f5 >= zAy.JXf()) {
                return zAy;
            }
            for (int size = this.ZAy.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.ed.qQ.ZAy<T> zAy2 = this.ZAy.get(size);
                if (this.ed != zAy2 && zAy2.ZAy(f5)) {
                    return zAy2;
                }
            }
            return this.ZAy.get(0);
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ZAy() {
            return false;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public com.bytedance.adsdk.ed.qQ.ZAy<T> ed() {
            return this.ed;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public float pc() {
            return ((com.bytedance.adsdk.ed.qQ.ZAy) a.d(1, this.ZAy)).pc();
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ZAy(float f5) {
            if (this.ed.ZAy(f5)) {
                return !this.ed.ys();
            }
            this.ed = JXf(f5);
            return true;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ed(float f5) {
            com.bytedance.adsdk.ed.qQ.ZAy<T> zAy = this.JXf;
            com.bytedance.adsdk.ed.qQ.ZAy<T> zAy2 = this.ed;
            if (zAy == zAy2 && this.f17181pc == f5) {
                return true;
            }
            this.JXf = zAy2;
            this.f17181pc = f5;
            return false;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public float JXf() {
            return this.ZAy.get(0).JXf();
        }
    }

    public static final class ys<T> implements JXf<T> {
        private final com.bytedance.adsdk.ed.qQ.ZAy<T> ZAy;
        private float ed = -1.0f;

        public ys(List<? extends com.bytedance.adsdk.ed.qQ.ZAy<T>> list) {
            this.ZAy = list.get(0);
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public float JXf() {
            return this.ZAy.JXf();
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ZAy() {
            return false;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public com.bytedance.adsdk.ed.qQ.ZAy<T> ed() {
            return this.ZAy;
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public float pc() {
            return this.ZAy.pc();
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ZAy(float f5) {
            return !this.ZAy.ys();
        }

        @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.JXf
        public boolean ed(float f5) {
            if (this.ed == f5) {
                return true;
            }
            this.ed = f5;
            return false;
        }
    }

    public ZAy(List<? extends com.bytedance.adsdk.ed.qQ.ZAy<K>> list) {
        this.ys = ZAy(list);
    }

    private float JEb() {
        if (this.qQ == -1.0f) {
            this.qQ = this.ys.JXf();
        }
        return this.qQ;
    }

    public float CjQ() {
        return this.ed;
    }

    public float HFI() {
        if (this.CjQ == -1.0f) {
            this.CjQ = this.ys.pc();
        }
        return this.CjQ;
    }

    public com.bytedance.adsdk.ed.qQ.ZAy<K> JXf() {
        com.bytedance.adsdk.ed.ys.ZAy("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.ed.qQ.ZAy<K> zAyEd = this.ys.ed();
        com.bytedance.adsdk.ed.ys.ed("BaseKeyframeAnimation#getCurrentKeyframe");
        return zAyEd;
    }

    public abstract A ZAy(com.bytedance.adsdk.ed.qQ.ZAy<K> zAy, float f5);

    public void ZAy() {
        this.f17180pc = true;
    }

    public void ed() {
        for (int i7 = 0; i7 < this.ZAy.size(); i7++) {
            this.ZAy.get(i7).ZAy();
        }
    }

    public float pc() {
        if (this.f17180pc) {
            return 0.0f;
        }
        com.bytedance.adsdk.ed.qQ.ZAy<K> zAyJXf = JXf();
        if (zAyJXf.ys()) {
            return 0.0f;
        }
        return (this.ed - zAyJXf.JXf()) / (zAyJXf.pc() - zAyJXf.JXf());
    }

    public A qQ() {
        float fPc = pc();
        if (this.JXf == null && this.ys.ed(fPc)) {
            return this.HFI;
        }
        com.bytedance.adsdk.ed.qQ.ZAy<K> zAyJXf = JXf();
        Interpolator interpolator = zAyJXf.f17196pc;
        A aZAy = (interpolator == null || zAyJXf.ys == null) ? ZAy(zAyJXf, ys()) : ZAy(zAyJXf, fPc, interpolator.getInterpolation(fPc), zAyJXf.ys.getInterpolation(fPc));
        this.HFI = aZAy;
        return aZAy;
    }

    public float ys() {
        com.bytedance.adsdk.ed.qQ.ZAy<K> zAyJXf = JXf();
        if (zAyJXf == null || zAyJXf.ys()) {
            return 0.0f;
        }
        return zAyJXf.JXf.getInterpolation(pc());
    }

    public void ZAy(InterfaceC0052ZAy interfaceC0052ZAy) {
        this.ZAy.add(interfaceC0052ZAy);
    }

    public void ZAy(float f5) {
        if (this.ys.ZAy()) {
            return;
        }
        if (f5 < JEb()) {
            f5 = JEb();
        } else if (f5 > HFI()) {
            f5 = HFI();
        }
        if (f5 == this.ed) {
            return;
        }
        this.ed = f5;
        if (this.ys.ZAy(f5)) {
            ed();
        }
    }

    public A ZAy(com.bytedance.adsdk.ed.qQ.ZAy<K> zAy, float f5, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> JXf<T> ZAy(List<? extends com.bytedance.adsdk.ed.qQ.ZAy<T>> list) {
        if (list.isEmpty()) {
            return new ed();
        }
        if (list.size() == 1) {
            return new ys(list);
        }
        return new pc(list);
    }
}
