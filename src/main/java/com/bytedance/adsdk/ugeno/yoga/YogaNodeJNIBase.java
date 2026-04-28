package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class YogaNodeJNIBase extends cMH implements Cloneable {
    private Object HFI;
    private List<YogaNodeJNIBase> JXf;
    protected long ZAy;
    private float[] arr;
    private YogaNodeJNIBase ed;
    private int mLayoutDirection;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private qQ f17246pc;
    private boolean qQ;
    private ed ys;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.qQ = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.ZAy = j;
    }

    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i7) {
        List<YogaNodeJNIBase> list = this.JXf;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i7);
        this.JXf.add(i7, yogaNodeJNIBase);
        yogaNodeJNIBase.ed = this;
        return yogaNodeJNIBase.ZAy;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void CjQ(float f5) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void HFI(float f5) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void JEb(float f5) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase ZAy(int i7) {
        List<YogaNodeJNIBase> list = this.JXf;
        if (list != null) {
            return list.get(i7);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void QgL(float f5) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.ZAy, f5);
    }

    public final float baseline(float f5, float f10) {
        return this.ys.ZAy(this, f5, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void cMH(float f5) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.ZAy, f5);
    }

    public final long measure(float f5, int i7, float f10, int i9) {
        if (QgL()) {
            return this.f17246pc.ZAy(this, f5, CjQ.ZAy(i7), f10, CjQ.ZAy(i9));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    /* JADX INFO: renamed from: par, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase ed() {
        return this.ed;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase ed(int i7) {
        List<YogaNodeJNIBase> list = this.JXf;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i7);
        yogaNodeJNIBaseRemove.ed = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.ZAy, yogaNodeJNIBaseRemove.ZAy);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void qQ(float f5) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ys(float f5) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public float CjQ() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public float HFI() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public float JEb() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    public boolean QgL() {
        return this.f17246pc != null;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public int ZAy() {
        List<YogaNodeJNIBase> list = this.JXf;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public Object cMH() {
        return this.HFI;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void par(float f5) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public float qQ() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ys() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.ZAy);
    }

    private void ed(cMH cmh) {
        cMH();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(cMH cmh, int i7) {
        if (cmh instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) cmh;
            if (yogaNodeJNIBase.ed == null) {
                if (this.JXf == null) {
                    this.JXf = new ArrayList(4);
                }
                this.JXf.add(i7, yogaNodeJNIBase);
                yogaNodeJNIBase.ed = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.ZAy, yogaNodeJNIBase.ZAy, i7);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void JXf(ZAy zAy) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.ZAy, zAy.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ed(ZAy zAy) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.ZAy, zAy.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void JXf(float f5) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ed(float f5) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void JXf() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.ZAy);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ed(pc pcVar, float f5) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.ZAy, pcVar.ZAy(), f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void pc(float f5) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.ZAy, f5);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void JXf(pc pcVar, float f5) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.ZAy, pcVar.ZAy(), f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void pc() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.ZAy);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public int ZAy(cMH cmh) {
        List<YogaNodeJNIBase> list = this.JXf;
        if (list == null) {
            return -1;
        }
        return list.indexOf(cmh);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(float f5, float f10) {
        ed((cMH) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i7);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.JXf;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.ed(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i9 = 0; i9 < yogaNodeJNIBaseArr.length; i9++) {
            jArr[i9] = yogaNodeJNIBaseArr[i9].ZAy;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.ZAy, f5, f10, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(JXf jXf) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.ZAy, jXf.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(ys ysVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.ZAy, ysVar.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(HFI hfi) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.ZAy, hfi.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(ZAy zAy) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.ZAy, zAy.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(TH th) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.ZAy, th.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(bzE bze) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.ZAy, bze.ZAy());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(float f5) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.ZAy, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(pc pcVar, float f5) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.ZAy, pcVar.ZAy(), f5);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(qQ qQVar) {
        this.f17246pc = qQVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.ZAy, qQVar != null);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(boolean z3) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.ZAy, z3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.cMH
    public void ZAy(Object obj) {
        this.HFI = obj;
    }
}
