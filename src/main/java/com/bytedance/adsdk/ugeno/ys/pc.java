package com.bytedance.adsdk.ugeno.ys;

import Z1.a;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class pc {
    static final /* synthetic */ boolean JXf = true;
    private long[] HFI;
    int[] ZAy;
    long[] ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ugeno.ys.ZAy f17255pc;
    private boolean[] ys;

    public static class ZAy {
        List<JXf> ZAy;
        int ed;

        public void ZAy() {
            this.ZAy = null;
            this.ed = 0;
        }
    }

    public static class ed implements Comparable<ed> {
        int ZAy;
        int ed;

        private ed() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public int compareTo(ed edVar) {
            int i7 = this.ed;
            int i9 = edVar.ed;
            return i7 != i9 ? i7 - i9 : this.ZAy - edVar.ZAy;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Order{order=");
            sb2.append(this.ed);
            sb2.append(", index=");
            return e.h(sb2, this.ZAy, '}');
        }
    }

    public pc(com.bytedance.adsdk.ugeno.ys.ZAy zAy) {
        this.f17255pc = zAy;
    }

    private int HFI(com.bytedance.adsdk.ugeno.ys.ed edVar, boolean z3) {
        return z3 ? edVar.NJ() : edVar.GEA();
    }

    private int JXf(boolean z3) {
        return z3 ? this.f17255pc.getPaddingTop() : this.f17255pc.getPaddingStart();
    }

    private int pc(boolean z3) {
        return z3 ? this.f17255pc.getPaddingBottom() : this.f17255pc.getPaddingEnd();
    }

    private int ys(com.bytedance.adsdk.ugeno.ys.ed edVar, boolean z3) {
        return z3 ? edVar.bzE() : edVar.TH();
    }

    public int ZAy(long j) {
        return (int) j;
    }

    public int ed(long j) {
        return (int) (j >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] ZAy(View view, int i7, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17255pc.getFlexItemCount();
        List<ed> listEd = ed(flexItemCount);
        ed edVar = new ed();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.ys.ed)) {
            edVar.ed = 1;
        } else {
            edVar.ed = ((com.bytedance.adsdk.ugeno.ys.ed) layoutParams).JXf();
        }
        if (i7 == -1 || i7 == flexItemCount || i7 >= this.f17255pc.getFlexItemCount()) {
            edVar.ZAy = flexItemCount;
        } else {
            edVar.ZAy = i7;
            while (i7 < flexItemCount) {
                listEd.get(i7).ZAy++;
                i7++;
            }
        }
        listEd.add(edVar);
        return ZAy(flexItemCount + 1, listEd, sparseIntArray);
    }

    public long ed(int i7, int i9) {
        return (((long) i7) & 4294967295L) | (((long) i9) << 32);
    }

    private int JXf(com.bytedance.adsdk.ugeno.ys.ed edVar, boolean z3) {
        if (z3) {
            return edVar.TH();
        }
        return edVar.bzE();
    }

    private List<ed> ed(int i7) {
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) this.f17255pc.ZAy(i9).getLayoutParams();
            ed edVar2 = new ed();
            edVar2.ed = edVar.JXf();
            edVar2.ZAy = i9;
            arrayList.add(edVar2);
        }
        return arrayList;
    }

    private int pc(com.bytedance.adsdk.ugeno.ys.ed edVar, boolean z3) {
        if (z3) {
            return edVar.GEA();
        }
        return edVar.NJ();
    }

    private void JXf(int i7) {
        boolean[] zArr = this.ys;
        if (zArr == null) {
            this.ys = new boolean[Math.max(i7, 10)];
        } else if (zArr.length < i7) {
            this.ys = new boolean[Math.max(zArr.length * 2, i7)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean ed(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17255pc.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i7 = 0; i7 < flexItemCount; i7++) {
            View viewZAy = this.f17255pc.ZAy(i7);
            if (viewZAy != null && ((com.bytedance.adsdk.ugeno.ys.ed) viewZAy.getLayoutParams()).JXf() != sparseIntArray.get(i7)) {
                return true;
            }
        }
        return false;
    }

    public void ed(ZAy zAy, int i7, int i9) {
        ZAy(zAy, i9, i7, Integer.MAX_VALUE, 0, -1, (List<JXf>) null);
    }

    private int ed(boolean z3) {
        if (z3) {
            return this.f17255pc.getPaddingEnd();
        }
        return this.f17255pc.getPaddingBottom();
    }

    public int[] ZAy(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17255pc.getFlexItemCount();
        return ZAy(flexItemCount, ed(flexItemCount), sparseIntArray);
    }

    private int ed(View view, boolean z3) {
        if (z3) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] ZAy(int i7, List<ed> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i7];
        int i9 = 0;
        for (ed edVar : list) {
            int i10 = edVar.ZAy;
            iArr[i9] = i10;
            sparseIntArray.append(i10, edVar.ed);
            i9++;
        }
        return iArr;
    }

    private int ed(com.bytedance.adsdk.ugeno.ys.ed edVar, boolean z3) {
        if (z3) {
            return edVar.ed();
        }
        return edVar.ZAy();
    }

    private void ed(int i7, int i9, JXf jXf, int i10, int i11, boolean z3) {
        int i12;
        int i13;
        int iMax;
        int i14 = jXf.ys;
        float f5 = jXf.par;
        float f10 = 0.0f;
        if (f5 <= 0.0f || i10 > i14) {
            return;
        }
        float f11 = (i14 - i10) / f5;
        jXf.ys = i11 + jXf.HFI;
        if (!z3) {
            jXf.qQ = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z7 = false;
        int i16 = 0;
        float f12 = 0.0f;
        while (i15 < jXf.CjQ) {
            int i17 = jXf.GEA + i15;
            View viewEd = this.f17255pc.ed(i17);
            if (viewEd == null || viewEd.getVisibility() == 8) {
                i12 = i14;
                i13 = i15;
            } else {
                com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) viewEd.getLayoutParams();
                int flexDirection = this.f17255pc.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewEd.getMeasuredHeight();
                    long[] jArr = this.HFI;
                    if (jArr != null) {
                        measuredHeight = ed(jArr[i17]);
                    }
                    int measuredWidth = viewEd.getMeasuredWidth();
                    long[] jArr2 = this.HFI;
                    if (jArr2 != null) {
                        measuredWidth = ZAy(jArr2[i17]);
                    }
                    if (this.ys[i17] || edVar.ys() <= f10) {
                        i12 = i14;
                        i13 = i15;
                    } else {
                        float fYs = measuredHeight - (edVar.ys() * f11);
                        if (i15 == jXf.CjQ - 1) {
                            fYs += f12;
                            f12 = f10;
                        }
                        int iRound = Math.round(fYs);
                        if (iRound < edVar.CjQ()) {
                            iRound = edVar.CjQ();
                            this.ys[i17] = true;
                            jXf.par -= edVar.ys();
                            i12 = i14;
                            i13 = i15;
                            z7 = true;
                        } else {
                            float f13 = (fYs - iRound) + f12;
                            i12 = i14;
                            i13 = i15;
                            double d9 = f13;
                            if (d9 > 1.0d) {
                                iRound++;
                                f13 -= 1.0f;
                            } else if (d9 < -1.0d) {
                                iRound--;
                                f13 += 1.0f;
                            }
                            f12 = f13;
                        }
                        int iZAy = ZAy(i7, edVar, jXf.TH);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewEd.measure(iZAy, iMakeMeasureSpec);
                        measuredWidth = viewEd.getMeasuredWidth();
                        int measuredHeight2 = viewEd.getMeasuredHeight();
                        ZAy(i17, iZAy, iMakeMeasureSpec, viewEd);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i16, edVar.GEA() + edVar.TH() + measuredWidth + this.f17255pc.ZAy(viewEd));
                    jXf.ys = edVar.NJ() + edVar.bzE() + measuredHeight + jXf.ys;
                } else {
                    i12 = i14;
                    int i18 = i15;
                    int measuredWidth2 = viewEd.getMeasuredWidth();
                    long[] jArr3 = this.HFI;
                    if (jArr3 != null) {
                        measuredWidth2 = ZAy(jArr3[i17]);
                    }
                    int measuredHeight3 = viewEd.getMeasuredHeight();
                    long[] jArr4 = this.HFI;
                    if (jArr4 != null) {
                        measuredHeight3 = ed(jArr4[i17]);
                    }
                    if (this.ys[i17] || edVar.ys() <= 0.0f) {
                        i13 = i18;
                    } else {
                        float fYs2 = measuredWidth2 - (edVar.ys() * f11);
                        i13 = i18;
                        if (i13 == jXf.CjQ - 1) {
                            fYs2 += f12;
                            f12 = 0.0f;
                        }
                        int iRound2 = Math.round(fYs2);
                        if (iRound2 < edVar.qQ()) {
                            iRound2 = edVar.qQ();
                            this.ys[i17] = true;
                            jXf.par -= edVar.ys();
                            z7 = true;
                        } else {
                            float f14 = (fYs2 - iRound2) + f12;
                            double d10 = f14;
                            if (d10 > 1.0d) {
                                iRound2++;
                                f14 -= 1.0f;
                            } else if (d10 < -1.0d) {
                                iRound2--;
                                f14 += 1.0f;
                            }
                            f12 = f14;
                        }
                        int iEd = ed(i9, edVar, jXf.TH);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewEd.measure(iMakeMeasureSpec2, iEd);
                        int measuredWidth3 = viewEd.getMeasuredWidth();
                        int measuredHeight4 = viewEd.getMeasuredHeight();
                        ZAy(i17, iMakeMeasureSpec2, iEd, viewEd);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i16, edVar.NJ() + edVar.bzE() + measuredHeight3 + this.f17255pc.ZAy(viewEd));
                    jXf.ys = edVar.GEA() + edVar.TH() + measuredWidth2 + jXf.ys;
                    iMax = iMax2;
                }
                jXf.qQ = Math.max(jXf.qQ, iMax);
                i16 = iMax;
            }
            i15 = i13 + 1;
            i14 = i12;
            f10 = 0.0f;
        }
        int i19 = i14;
        if (!z7 || i19 == jXf.ys) {
            return;
        }
        ed(i7, i9, jXf, i10, i11, true);
    }

    public void ZAy(ZAy zAy, int i7, int i9) {
        ZAy(zAy, i7, i9, Integer.MAX_VALUE, 0, -1, (List<JXf>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ZAy(ZAy zAy, int i7, int i9, int i10, int i11, int i12, List<JXf> list) {
        int i13;
        ZAy zAy2;
        int i14;
        int i15;
        int i16;
        List<JXf> list2;
        int i17;
        View view;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = i7;
        int i27 = i9;
        int i28 = i12;
        boolean zZAy = this.f17255pc.ZAy();
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        List<JXf> arrayList = list == null ? new ArrayList() : list;
        zAy.ZAy = arrayList;
        int i29 = i28 == -1 ? 1 : 0;
        int iZAy = ZAy(zZAy);
        int iEd = ed(zZAy);
        int iJXf = JXf(zZAy);
        int iPc = pc(zZAy);
        JXf jXf = new JXf();
        int i30 = i11;
        jXf.GEA = i30;
        int i31 = iEd + iZAy;
        jXf.ys = i31;
        int flexItemCount = this.f17255pc.getFlexItemCount();
        int i32 = i29;
        int i33 = Integer.MIN_VALUE;
        int i34 = 0;
        int iCombineMeasuredStates = 0;
        int i35 = 0;
        while (true) {
            if (i30 >= flexItemCount) {
                i13 = iCombineMeasuredStates;
                zAy2 = zAy;
                break;
            }
            View viewEd = this.f17255pc.ed(i30);
            if (viewEd == null) {
                if (ZAy(i30, flexItemCount, jXf)) {
                    ZAy(arrayList, jXf, i30, i34);
                }
            } else if (viewEd.getVisibility() == 8) {
                jXf.JEb++;
                jXf.CjQ++;
                if (ZAy(i30, flexItemCount, jXf)) {
                    ZAy(arrayList, jXf, i30, i34);
                }
            } else {
                if (viewEd instanceof CompoundButton) {
                    ZAy((CompoundButton) viewEd);
                }
                com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) viewEd.getLayoutParams();
                int i36 = flexItemCount;
                if (edVar.HFI() == 4) {
                    jXf.bzE.add(Integer.valueOf(i30));
                }
                int iZAy2 = ZAy(edVar, zZAy);
                if (edVar.QgL() != -1.0f && mode == 1073741824) {
                    iZAy2 = Math.round(edVar.QgL() * size);
                }
                if (zZAy) {
                    int iZAy3 = this.f17255pc.ZAy(i26, i31 + JXf(edVar, true) + pc(edVar, true), iZAy2);
                    i14 = size;
                    i15 = mode;
                    int iEd2 = this.f17255pc.ed(i27, iJXf + iPc + ys(edVar, true) + HFI(edVar, true) + i34, ed(edVar, true));
                    viewEd.measure(iZAy3, iEd2);
                    ZAy(i30, iZAy3, iEd2, viewEd);
                    i16 = iZAy3;
                } else {
                    i14 = size;
                    i15 = mode;
                    int iZAy4 = this.f17255pc.ZAy(i27, iJXf + iPc + ys(edVar, false) + HFI(edVar, false) + i34, ed(edVar, false));
                    int iEd3 = this.f17255pc.ed(i26, JXf(edVar, false) + i31 + pc(edVar, false), iZAy2);
                    viewEd.measure(iZAy4, iEd3);
                    ZAy(i30, iZAy4, iEd3, viewEd);
                    i16 = iEd3;
                }
                ZAy(viewEd, i30);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewEd.getMeasuredState());
                int i37 = i34;
                int i38 = i31;
                JXf jXf2 = jXf;
                int i39 = i30;
                list2 = arrayList;
                int i40 = i16;
                if (ZAy(viewEd, i15, i14, jXf.ys, pc(edVar, zZAy) + ZAy(viewEd, zZAy) + JXf(edVar, zZAy), edVar, i39, i35, arrayList.size())) {
                    i30 = i39;
                    if (jXf2.ed() > 0) {
                        ZAy(list2, jXf2, i30 > 0 ? i30 - 1 : 0, i37);
                        i34 = jXf2.qQ + i37;
                    } else {
                        i34 = i37;
                    }
                    if (zZAy) {
                        if (edVar.ed() == -1) {
                            com.bytedance.adsdk.ugeno.ys.ZAy zAy3 = this.f17255pc;
                            i17 = i9;
                            i18 = -1;
                            view = viewEd;
                            view.measure(i40, zAy3.ed(i17, edVar.NJ() + edVar.bzE() + zAy3.getPaddingTop() + this.f17255pc.getPaddingBottom() + i34, edVar.ed()));
                            ZAy(view, i30);
                        } else {
                            i17 = i9;
                            view = viewEd;
                            i18 = -1;
                        }
                    } else {
                        i17 = i9;
                        view = viewEd;
                        i18 = -1;
                        if (edVar.ZAy() == -1) {
                            com.bytedance.adsdk.ugeno.ys.ZAy zAy4 = this.f17255pc;
                            view.measure(zAy4.ZAy(i17, edVar.GEA() + edVar.TH() + zAy4.getPaddingLeft() + this.f17255pc.getPaddingRight() + i34, edVar.ZAy()), i40);
                            ZAy(view, i30);
                        }
                    }
                    jXf = new JXf();
                    i20 = 1;
                    jXf.CjQ = 1;
                    i19 = i38;
                    jXf.ys = i19;
                    jXf.GEA = i30;
                    i22 = Integer.MIN_VALUE;
                    i21 = 0;
                } else {
                    i17 = i9;
                    i30 = i39;
                    view = viewEd;
                    i18 = -1;
                    jXf = jXf2;
                    i19 = i38;
                    i20 = 1;
                    jXf.CjQ++;
                    i21 = i35 + 1;
                    i34 = i37;
                    i22 = i33;
                }
                jXf.uLe = (jXf.uLe ? 1 : 0) | (edVar.pc() != 0.0f ? i20 : 0);
                jXf.YF = (jXf.YF ? 1 : 0) | (edVar.ys() != 0.0f ? i20 : 0);
                int[] iArr = this.ZAy;
                if (iArr != null) {
                    iArr[i30] = list2.size();
                }
                jXf.ys = ZAy(view, zZAy) + JXf(edVar, zZAy) + pc(edVar, zZAy) + jXf.ys;
                jXf.cMH = edVar.pc() + jXf.cMH;
                jXf.par = edVar.ys() + jXf.par;
                this.f17255pc.ZAy(view, i30, i21, jXf);
                int iMax = Math.max(i22, ed(view, zZAy) + ys(edVar, zZAy) + HFI(edVar, zZAy) + this.f17255pc.ZAy(view));
                jXf.qQ = Math.max(jXf.qQ, iMax);
                if (zZAy) {
                    if (this.f17255pc.getFlexWrap() != 2) {
                        jXf.QgL = Math.max(jXf.QgL, edVar.bzE() + view.getBaseline());
                    } else {
                        jXf.QgL = Math.max(jXf.QgL, edVar.NJ() + (view.getMeasuredHeight() - view.getBaseline()));
                    }
                }
                i23 = i36;
                if (ZAy(i30, i23, jXf)) {
                    ZAy(list2, jXf, i30, i34);
                    i34 += jXf.qQ;
                }
                i24 = i12;
                if (i24 == i18 || list2.size() <= 0 || ((JXf) a.d(i20, list2)).NJ < i24 || i30 < i24 || i32 != 0) {
                    i25 = i10;
                } else {
                    i34 = -jXf.ZAy();
                    i25 = i10;
                    i32 = i20;
                }
                if (i34 > i25 && i32 != 0) {
                    zAy2 = zAy;
                    i13 = iCombineMeasuredStates;
                    break;
                }
                i35 = i21;
                i33 = iMax;
                i30++;
                i26 = i7;
                flexItemCount = i23;
                i27 = i17;
                i31 = i19;
                arrayList = list2;
                size = i14;
                mode = i15;
                i28 = i24;
            }
            i14 = size;
            i15 = mode;
            i17 = i27;
            i24 = i28;
            i19 = i31;
            list2 = arrayList;
            i23 = flexItemCount;
            i30++;
            i26 = i7;
            flexItemCount = i23;
            i27 = i17;
            i31 = i19;
            arrayList = list2;
            size = i14;
            mode = i15;
            i28 = i24;
        }
        zAy2.ed = i13;
    }

    private int ed(int i7, com.bytedance.adsdk.ugeno.ys.ed edVar, int i9) {
        com.bytedance.adsdk.ugeno.ys.ZAy zAy = this.f17255pc;
        int iEd = zAy.ed(i7, edVar.NJ() + edVar.bzE() + zAy.getPaddingTop() + this.f17255pc.getPaddingBottom() + i9, edVar.ed());
        int size = View.MeasureSpec.getSize(iEd);
        if (size > edVar.cMH()) {
            return View.MeasureSpec.makeMeasureSpec(edVar.cMH(), View.MeasureSpec.getMode(iEd));
        }
        return size < edVar.CjQ() ? View.MeasureSpec.makeMeasureSpec(edVar.CjQ(), View.MeasureSpec.getMode(iEd)) : iEd;
    }

    public void ed(int i7, int i9, int i10) {
        int mode;
        int size;
        int flexDirection = this.f17255pc.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i7);
            size = View.MeasureSpec.getSize(i7);
        } else {
            int mode2 = View.MeasureSpec.getMode(i9);
            int size2 = View.MeasureSpec.getSize(i9);
            mode = mode2;
            size = size2;
        }
        List<JXf> flexLinesInternal = this.f17255pc.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f17255pc.getSumOfCrossSize() + i10;
            int i11 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).qQ = size - i10;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f17255pc.getAlignContent();
                if (alignContent == 1) {
                    int i12 = size - sumOfCrossSize;
                    JXf jXf = new JXf();
                    jXf.qQ = i12;
                    flexLinesInternal.add(0, jXf);
                    return;
                }
                if (alignContent == 2) {
                    this.f17255pc.setFlexLines(ZAy(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f5 = 0.0f;
                        while (i11 < size4) {
                            arrayList.add(flexLinesInternal.get(i11));
                            if (i11 != flexLinesInternal.size() - 1) {
                                JXf jXf2 = new JXf();
                                if (i11 == flexLinesInternal.size() - 2) {
                                    jXf2.qQ = Math.round(f5 + size3);
                                    f5 = 0.0f;
                                } else {
                                    jXf2.qQ = Math.round(size3);
                                }
                                int i13 = jXf2.qQ;
                                float f10 = (size3 - i13) + f5;
                                if (f10 > 1.0f) {
                                    jXf2.qQ = i13 + 1;
                                    f10 -= 1.0f;
                                } else if (f10 < -1.0f) {
                                    jXf2.qQ = i13 - 1;
                                    f10 += 1.0f;
                                }
                                f5 = f10;
                                arrayList.add(jXf2);
                            }
                            i11++;
                        }
                        this.f17255pc.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f17255pc.setFlexLines(ZAy(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    JXf jXf3 = new JXf();
                    jXf3.qQ = size5;
                    for (JXf jXf4 : flexLinesInternal) {
                        arrayList2.add(jXf3);
                        arrayList2.add(jXf4);
                        arrayList2.add(jXf3);
                    }
                    this.f17255pc.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i11 < size7) {
                        JXf jXf5 = flexLinesInternal.get(i11);
                        float f12 = jXf5.qQ + size6;
                        if (i11 == flexLinesInternal.size() - 1) {
                            f12 += f11;
                            f11 = 0.0f;
                        }
                        int iRound = Math.round(f12);
                        float f13 = (f12 - iRound) + f11;
                        if (f13 > 1.0f) {
                            iRound++;
                            f13 -= 1.0f;
                        } else if (f13 < -1.0f) {
                            iRound--;
                            f13 += 1.0f;
                        }
                        f11 = f13;
                        jXf5.qQ = iRound;
                        i11++;
                    }
                }
            }
        }
    }

    private void ZAy(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) compoundButton.getLayoutParams();
        int iQQ = edVar.qQ();
        int iCjQ = edVar.CjQ();
        Drawable drawableZAy = com.bytedance.adsdk.ugeno.qQ.ys.ZAy(compoundButton);
        int minimumWidth = drawableZAy == null ? 0 : drawableZAy.getMinimumWidth();
        int minimumHeight = drawableZAy != null ? drawableZAy.getMinimumHeight() : 0;
        if (iQQ == -1) {
            iQQ = minimumWidth;
        }
        edVar.ZAy(iQQ);
        if (iCjQ == -1) {
            iCjQ = minimumHeight;
        }
        edVar.ed(iCjQ);
    }

    private int ZAy(boolean z3) {
        if (z3) {
            return this.f17255pc.getPaddingStart();
        }
        return this.f17255pc.getPaddingTop();
    }

    private void ed(View view, int i7, int i9) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i7 - edVar.TH()) - edVar.GEA()) - this.f17255pc.ZAy(view), edVar.qQ()), edVar.JEb());
        long[] jArr = this.HFI;
        if (jArr != null) {
            measuredHeight = ed(jArr[i9]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        ZAy(i9, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int ZAy(View view, boolean z3) {
        if (z3) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int ZAy(com.bytedance.adsdk.ugeno.ys.ed edVar, boolean z3) {
        if (z3) {
            return edVar.ZAy();
        }
        return edVar.ed();
    }

    private boolean ZAy(View view, int i7, int i9, int i10, int i11, com.bytedance.adsdk.ugeno.ys.ed edVar, int i12, int i13, int i14) {
        if (this.f17255pc.getFlexWrap() == 0) {
            return false;
        }
        if (edVar.par()) {
            return true;
        }
        if (i7 == 0) {
            return false;
        }
        int maxLine = this.f17255pc.getMaxLine();
        if (maxLine != -1 && maxLine <= i14 + 1) {
            return false;
        }
        int iZAy = this.f17255pc.ZAy(view, i12, i13);
        if (iZAy > 0) {
            i11 += iZAy;
        }
        return i9 < i10 + i11;
    }

    private boolean ZAy(int i7, int i9, JXf jXf) {
        return i7 == i9 - 1 && jXf.ed() != 0;
    }

    private void ZAy(List<JXf> list, JXf jXf, int i7, int i9) {
        jXf.TH = i9;
        this.f17255pc.ZAy(jXf);
        jXf.NJ = i7;
        list.add(jXf);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.ys.ed r0 = (com.bytedance.adsdk.ugeno.ys.ed) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.qQ()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.qQ()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.JEb()
            if (r1 <= r3) goto L26
            int r1 = r0.JEb()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.CjQ()
            if (r2 >= r5) goto L32
            int r2 = r0.CjQ()
            goto L3e
        L32:
            int r5 = r0.cMH()
            if (r2 <= r5) goto L3d
            int r2 = r0.cMH()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.ZAy(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ys.pc.ZAy(android.view.View, int):void");
    }

    public void ZAy(int i7, int i9) {
        ZAy(i7, i9, 0);
    }

    public void ZAy(int i7, int i9, int i10) {
        int size;
        int paddingLeft;
        int paddingRight;
        JXf(this.f17255pc.getFlexItemCount());
        if (i10 >= this.f17255pc.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f17255pc.getFlexDirection();
        int flexDirection2 = this.f17255pc.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode = View.MeasureSpec.getMode(i9);
            size = View.MeasureSpec.getSize(i9);
            if (mode != 1073741824) {
                size = this.f17255pc.getLargestMainSize();
            }
            paddingLeft = this.f17255pc.getPaddingTop();
            paddingRight = this.f17255pc.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i7);
            size = View.MeasureSpec.getSize(i7);
            int largestMainSize = this.f17255pc.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f17255pc.getPaddingLeft();
            paddingRight = this.f17255pc.getPaddingRight();
        }
        int i11 = paddingLeft + paddingRight;
        int[] iArr = this.ZAy;
        List<JXf> flexLinesInternal = this.f17255pc.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i12 = iArr != null ? iArr[i10] : 0; i12 < size2; i12++) {
            JXf jXf = flexLinesInternal.get(i12);
            int i13 = jXf.ys;
            if (i13 < size && jXf.uLe) {
                ZAy(i7, i9, jXf, size, i11, false);
            } else if (i13 > size && jXf.YF) {
                ed(i7, i9, jXf, size, i11, false);
            }
        }
    }

    private void ZAy(int i7, int i9, JXf jXf, int i10, int i11, boolean z3) {
        int i12;
        int i13;
        int iMax;
        double d9;
        int i14;
        double d10;
        float f5 = jXf.cMH;
        float f10 = 0.0f;
        if (f5 <= 0.0f || i10 < (i12 = jXf.ys)) {
            return;
        }
        float f11 = (i10 - i12) / f5;
        jXf.ys = i11 + jXf.HFI;
        if (!z3) {
            jXf.qQ = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z7 = false;
        int i16 = 0;
        float f12 = 0.0f;
        while (i15 < jXf.CjQ) {
            int i17 = jXf.GEA + i15;
            View viewEd = this.f17255pc.ed(i17);
            if (viewEd == null || viewEd.getVisibility() == 8) {
                i13 = i12;
            } else {
                com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) viewEd.getLayoutParams();
                int flexDirection = this.f17255pc.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewEd.getMeasuredHeight();
                    long[] jArr = this.HFI;
                    if (jArr != null) {
                        measuredHeight = ed(jArr[i17]);
                    }
                    int measuredWidth = viewEd.getMeasuredWidth();
                    long[] jArr2 = this.HFI;
                    if (jArr2 != null) {
                        measuredWidth = ZAy(jArr2[i17]);
                    }
                    if (this.ys[i17] || edVar.pc() <= f10) {
                        i14 = i12;
                    } else {
                        float fPc = (edVar.pc() * f11) + measuredHeight;
                        if (i15 == jXf.CjQ - 1) {
                            fPc += f12;
                            f12 = f10;
                        }
                        int iRound = Math.round(fPc);
                        if (iRound > edVar.cMH()) {
                            iRound = edVar.cMH();
                            this.ys[i17] = true;
                            jXf.cMH -= edVar.pc();
                            i14 = i12;
                            z7 = true;
                        } else {
                            float f13 = (fPc - iRound) + f12;
                            i14 = i12;
                            double d11 = f13;
                            if (d11 > 1.0d) {
                                iRound++;
                                d10 = d11 - 1.0d;
                            } else if (d11 < -1.0d) {
                                iRound--;
                                d10 = d11 + 1.0d;
                            } else {
                                f12 = f13;
                            }
                            f12 = (float) d10;
                        }
                        int iZAy = ZAy(i7, edVar, jXf.TH);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewEd.measure(iZAy, iMakeMeasureSpec);
                        measuredWidth = viewEd.getMeasuredWidth();
                        int measuredHeight2 = viewEd.getMeasuredHeight();
                        ZAy(i17, iZAy, iMakeMeasureSpec, viewEd);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i16, edVar.GEA() + edVar.TH() + measuredWidth + this.f17255pc.ZAy(viewEd));
                    jXf.ys = edVar.NJ() + edVar.bzE() + measuredHeight + jXf.ys;
                    i13 = i14;
                } else {
                    int i18 = i12;
                    int measuredWidth2 = viewEd.getMeasuredWidth();
                    long[] jArr3 = this.HFI;
                    if (jArr3 != null) {
                        measuredWidth2 = ZAy(jArr3[i17]);
                    }
                    int measuredHeight3 = viewEd.getMeasuredHeight();
                    long[] jArr4 = this.HFI;
                    i13 = i18;
                    if (jArr4 != null) {
                        measuredHeight3 = ed(jArr4[i17]);
                    }
                    if (!this.ys[i17] && edVar.pc() > 0.0f) {
                        float fPc2 = (edVar.pc() * f11) + measuredWidth2;
                        if (i15 == jXf.CjQ - 1) {
                            fPc2 += f12;
                            f12 = 0.0f;
                        }
                        int iRound2 = Math.round(fPc2);
                        if (iRound2 > edVar.JEb()) {
                            iRound2 = edVar.JEb();
                            this.ys[i17] = true;
                            jXf.cMH -= edVar.pc();
                            z7 = true;
                        } else {
                            float f14 = (fPc2 - iRound2) + f12;
                            double d12 = f14;
                            if (d12 > 1.0d) {
                                iRound2++;
                                d9 = d12 - 1.0d;
                            } else {
                                if (d12 < -1.0d) {
                                    iRound2--;
                                    d9 = d12 + 1.0d;
                                }
                                f12 = f14;
                            }
                            f14 = (float) d9;
                            f12 = f14;
                        }
                        int iEd = ed(i9, edVar, jXf.TH);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewEd.measure(iMakeMeasureSpec2, iEd);
                        int measuredWidth3 = viewEd.getMeasuredWidth();
                        int measuredHeight4 = viewEd.getMeasuredHeight();
                        ZAy(i17, iMakeMeasureSpec2, iEd, viewEd);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i16, edVar.NJ() + edVar.bzE() + measuredHeight3 + this.f17255pc.ZAy(viewEd));
                    jXf.ys = edVar.GEA() + edVar.TH() + measuredWidth2 + jXf.ys;
                    iMax = iMax2;
                }
                jXf.qQ = Math.max(jXf.qQ, iMax);
                i16 = iMax;
            }
            i15++;
            i12 = i13;
            f10 = 0.0f;
        }
        int i19 = i12;
        if (!z7 || i19 == jXf.ys) {
            return;
        }
        ZAy(i7, i9, jXf, i10, i11, true);
    }

    private int ZAy(int i7, com.bytedance.adsdk.ugeno.ys.ed edVar, int i9) {
        com.bytedance.adsdk.ugeno.ys.ZAy zAy = this.f17255pc;
        int iZAy = zAy.ZAy(i7, edVar.GEA() + edVar.TH() + zAy.getPaddingLeft() + this.f17255pc.getPaddingRight() + i9, edVar.ZAy());
        int size = View.MeasureSpec.getSize(iZAy);
        if (size > edVar.JEb()) {
            return View.MeasureSpec.makeMeasureSpec(edVar.JEb(), View.MeasureSpec.getMode(iZAy));
        }
        return size < edVar.qQ() ? View.MeasureSpec.makeMeasureSpec(edVar.qQ(), View.MeasureSpec.getMode(iZAy)) : iZAy;
    }

    private List<JXf> ZAy(List<JXf> list, int i7, int i9) {
        int i10 = (i7 - i9) / 2;
        ArrayList arrayList = new ArrayList();
        JXf jXf = new JXf();
        jXf.qQ = i10;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 == 0) {
                arrayList.add(jXf);
            }
            arrayList.add(list.get(i11));
            if (i11 == list.size() - 1) {
                arrayList.add(jXf);
            }
        }
        return arrayList;
    }

    public void ZAy() {
        ZAy(0);
    }

    public void ZAy(int i7) {
        View viewEd;
        if (i7 >= this.f17255pc.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f17255pc.getFlexDirection();
        if (this.f17255pc.getAlignItems() == 4) {
            int[] iArr = this.ZAy;
            List<JXf> flexLinesInternal = this.f17255pc.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i9 = iArr != null ? iArr[i7] : 0; i9 < size; i9++) {
                JXf jXf = flexLinesInternal.get(i9);
                int i10 = jXf.CjQ;
                for (int i11 = 0; i11 < i10; i11++) {
                    int i12 = jXf.GEA + i11;
                    if (i11 < this.f17255pc.getFlexItemCount() && (viewEd = this.f17255pc.ed(i12)) != null && viewEd.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) viewEd.getLayoutParams();
                        if (edVar.HFI() == -1 || edVar.HFI() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                ed(viewEd, jXf.qQ, i12);
                            } else {
                                ZAy(viewEd, jXf.qQ, i12);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (JXf jXf2 : this.f17255pc.getFlexLinesInternal()) {
            for (Integer num : jXf2.bzE) {
                View viewEd2 = this.f17255pc.ed(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    ed(viewEd2, jXf2.qQ, num.intValue());
                } else {
                    ZAy(viewEd2, jXf2.qQ, num.intValue());
                }
            }
        }
    }

    private void ZAy(View view, int i7, int i9) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i7 - edVar.bzE()) - edVar.NJ()) - this.f17255pc.ZAy(view), edVar.CjQ()), edVar.cMH());
        long[] jArr = this.HFI;
        if (jArr != null) {
            measuredWidth = ZAy(jArr[i9]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        ZAy(i9, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    public void ZAy(View view, JXf jXf, int i7, int i9, int i10, int i11) {
        com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) view.getLayoutParams();
        int alignItems = this.f17255pc.getAlignItems();
        if (edVar.HFI() != -1) {
            alignItems = edVar.HFI();
        }
        int i12 = jXf.qQ;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f17255pc.getFlexWrap() != 2) {
                    int i13 = i9 + i12;
                    view.layout(i7, (i13 - view.getMeasuredHeight()) - edVar.NJ(), i10, i13 - edVar.NJ());
                    return;
                }
                view.layout(i7, edVar.bzE() + view.getMeasuredHeight() + (i9 - i12), i10, edVar.bzE() + view.getMeasuredHeight() + (i11 - i12));
                return;
            }
            if (alignItems == 2) {
                int iBzE = ((edVar.bzE() + (i12 - view.getMeasuredHeight())) - edVar.NJ()) / 2;
                if (this.f17255pc.getFlexWrap() != 2) {
                    int i14 = i9 + iBzE;
                    view.layout(i7, i14, i10, view.getMeasuredHeight() + i14);
                    return;
                } else {
                    int i15 = i9 - iBzE;
                    view.layout(i7, i15, i10, view.getMeasuredHeight() + i15);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f17255pc.getFlexWrap() != 2) {
                    int iMax = Math.max(jXf.QgL - view.getBaseline(), edVar.bzE());
                    view.layout(i7, i9 + iMax, i10, i11 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (jXf.QgL - view.getMeasuredHeight()), edVar.NJ());
                    view.layout(i7, i9 - iMax2, i10, i11 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f17255pc.getFlexWrap() != 2) {
            view.layout(i7, edVar.bzE() + i9, i10, edVar.bzE() + i11);
        } else {
            view.layout(i7, i9 - edVar.NJ(), i10, i11 - edVar.NJ());
        }
    }

    public void ZAy(View view, JXf jXf, boolean z3, int i7, int i9, int i10, int i11) {
        com.bytedance.adsdk.ugeno.ys.ed edVar = (com.bytedance.adsdk.ugeno.ys.ed) view.getLayoutParams();
        int alignItems = this.f17255pc.getAlignItems();
        if (edVar.HFI() != -1) {
            alignItems = edVar.HFI();
        }
        int i12 = jXf.qQ;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z3) {
                    view.layout(((i7 + i12) - view.getMeasuredWidth()) - edVar.GEA(), i9, ((i10 + i12) - view.getMeasuredWidth()) - edVar.GEA(), i11);
                    return;
                }
                view.layout(edVar.TH() + view.getMeasuredWidth() + (i7 - i12), i9, edVar.TH() + view.getMeasuredWidth() + (i10 - i12), i11);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int iZAy = ((com.bytedance.adsdk.ugeno.qQ.HFI.ZAy(marginLayoutParams) + (i12 - view.getMeasuredWidth())) - com.bytedance.adsdk.ugeno.qQ.HFI.ed(marginLayoutParams)) / 2;
                if (!z3) {
                    view.layout(i7 + iZAy, i9, i10 + iZAy, i11);
                    return;
                } else {
                    view.layout(i7 - iZAy, i9, i10 - iZAy, i11);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z3) {
            view.layout(edVar.TH() + i7, i9, edVar.TH() + i10, i11);
        } else {
            view.layout(i7 - edVar.GEA(), i9, i10 - edVar.GEA(), i11);
        }
    }

    private void ZAy(int i7, int i9, int i10, View view) {
        long[] jArr = this.ed;
        if (jArr != null) {
            jArr[i7] = ed(i9, i10);
        }
        long[] jArr2 = this.HFI;
        if (jArr2 != null) {
            jArr2[i7] = ed(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
