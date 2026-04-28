package com.bytedance.adsdk.ed.JXf.ed;

import android.graphics.Paint;
import com.bytedance.adsdk.ed.ZAy.ZAy.VN;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class YF implements JXf {
    private final ed CjQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed HFI;
    private final float JEb;
    private final List<com.bytedance.adsdk.ed.JXf.ZAy.ed> JXf;
    private final String ZAy;
    private final boolean cMH;
    private final com.bytedance.adsdk.ed.JXf.ZAy.ed ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ZAy.ZAy f17148pc;
    private final ZAy qQ;
    private final com.bytedance.adsdk.ed.JXf.ZAy.pc ys;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.JXf.ed.YF$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;
        static final /* synthetic */ int[] ed;

        static {
            int[] iArr = new int[ed.values().length];
            ed = iArr;
            try {
                iArr[ed.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ed[ed.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ed[ed.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ZAy.values().length];
            ZAy = iArr2;
            try {
                iArr2[ZAy.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ZAy[ZAy.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ZAy[ZAy.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum ZAy {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap ZAy() {
            int i7 = AnonymousClass1.ZAy[ordinal()];
            return i7 != 1 ? i7 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum ed {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join ZAy() {
            int i7 = AnonymousClass1.ed[ordinal()];
            if (i7 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i7 == 2) {
                return Paint.Join.MITER;
            }
            if (i7 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public YF(String str, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, List<com.bytedance.adsdk.ed.JXf.ZAy.ed> list, com.bytedance.adsdk.ed.JXf.ZAy.ZAy zAy, com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2, ZAy zAy2, ed edVar3, float f5, boolean z3) {
        this.ZAy = str;
        this.ed = edVar;
        this.JXf = list;
        this.f17148pc = zAy;
        this.ys = pcVar;
        this.HFI = edVar2;
        this.qQ = zAy2;
        this.CjQ = edVar3;
        this.JEb = f5;
        this.cMH = z3;
    }

    public ed CjQ() {
        return this.CjQ;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed HFI() {
        return this.ed;
    }

    public float JEb() {
        return this.JEb;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.pc JXf() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ed.JXf
    public com.bytedance.adsdk.ed.ZAy.ZAy.JXf ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.qQ qQVar, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy) {
        return new VN(jEb, zAy, this);
    }

    public boolean cMH() {
        return this.cMH;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ZAy ed() {
        return this.f17148pc;
    }

    public com.bytedance.adsdk.ed.JXf.ZAy.ed pc() {
        return this.HFI;
    }

    public ZAy qQ() {
        return this.qQ;
    }

    public List<com.bytedance.adsdk.ed.JXf.ZAy.ed> ys() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }
}
