package com.facebook.ads.redexgen.core;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C12996j extends AbstractC2412g0 {
    public static TimeInterpolator A0B;
    public static String[] A0C = {"5", "w4FteHoxEZNBcBknXysU1QdwgOlgu", "XTfmSewcFvVIPqcU8HiF2JwhBroc2", "gTOT0dcLAsFp3JXaujmr6eSvv", "MioH3rC6822UBFONR3LUPujrkCbYq", "9Rk7JcSITmrZ17kamSQ7i6v9RKdnt", "plmSW6Ql", "PR6dCqey"};
    public ArrayList<AbstractC1796Qg> A0A = new ArrayList<>();
    public ArrayList<AbstractC1796Qg> A07 = new ArrayList<>();
    public ArrayList<C1786Pw> A09 = new ArrayList<>();
    public ArrayList<C1785Pv> A08 = new ArrayList<>();
    public ArrayList<ArrayList<AbstractC1796Qg>> A01 = new ArrayList<>();
    public ArrayList<ArrayList<C1786Pw>> A05 = new ArrayList<>();
    public ArrayList<ArrayList<C1785Pv>> A03 = new ArrayList<>();
    public ArrayList<AbstractC1796Qg> A00 = new ArrayList<>();
    public ArrayList<AbstractC1796Qg> A04 = new ArrayList<>();
    public ArrayList<AbstractC1796Qg> A06 = new ArrayList<>();
    public ArrayList<AbstractC1796Qg> A02 = new ArrayList<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.QK
    public final void A0H() {
        int size;
        for (int size2 = this.A09.size() - 1; size2 >= 0; size2--) {
            C1786Pw c1786Pw = this.A09.get(size2);
            View view = c1786Pw.A04.A0H;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0U(c1786Pw.A04);
            this.A09.remove(size2);
        }
        for (int size3 = this.A0A.size() - 1; size3 >= 0; size3--) {
            A0V(this.A0A.get(size3));
            this.A0A.remove(size3);
        }
        for (int size4 = this.A07.size() - 1; size4 >= 0; size4--) {
            AbstractC1796Qg abstractC1796Qg = this.A07.get(size4);
            abstractC1796Qg.A0H.setAlpha(1.0f);
            A0T(abstractC1796Qg);
            this.A07.remove(size4);
        }
        for (int size5 = this.A08.size() - 1; size5 >= 0; size5--) {
            ArrayList<C1785Pv> arrayList = this.A08;
            String[] strArr = A0C;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "IUveBZzBDFrSzC13ImzzVKkvQDdr2";
            strArr2[5] = "sCoWws78k8eiD0jPt8s7ggXNZv987";
            A00(arrayList.get(size5));
        }
        this.A08.clear();
        if (A0M()) {
            for (int size6 = this.A05.size() - 1; size6 >= 0; size6--) {
                ArrayList<C1786Pw> arrayList2 = this.A05.get(size6);
                for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                    C1786Pw c1786Pw2 = arrayList2.get(size7);
                    View view2 = c1786Pw2.A04.A0H;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0U(c1786Pw2.A04);
                    arrayList2.remove(size7);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(arrayList2);
                    }
                }
            }
            for (int size8 = this.A01.size() - 1; size8 >= 0; size8--) {
                ArrayList<AbstractC1796Qg> arrayList3 = this.A01.get(size8);
                for (int size9 = arrayList3.size() - 1; size9 >= 0; size9--) {
                    AbstractC1796Qg abstractC1796Qg2 = arrayList3.get(size9);
                    abstractC1796Qg2.A0H.setAlpha(1.0f);
                    A0T(abstractC1796Qg2);
                    arrayList3.remove(size9);
                    if (arrayList3.isEmpty()) {
                        ArrayList<ArrayList<AbstractC1796Qg>> arrayList4 = this.A01;
                        String[] strArr3 = A0C;
                        if (strArr3[0].length() != strArr3[3].length()) {
                            String[] strArr4 = A0C;
                            strArr4[7] = "VBPMrKBD";
                            strArr4[6] = "WZFlfD4M";
                            arrayList4.remove(arrayList3);
                        } else {
                            arrayList4.remove(arrayList3);
                        }
                    }
                }
            }
            ArrayList<ArrayList<C1785Pv>> arrayList5 = this.A03;
            String[] strArr5 = A0C;
            if (strArr5[7].length() != strArr5[6].length()) {
                size = arrayList5.size() - 1;
            } else {
                String[] strArr6 = A0C;
                strArr6[2] = "1rfkrkAxI3SWkdgenr27gUX73o6p1";
                strArr6[1] = "SSeA7srmTqf1oxxrlzMYS1BTDHSjo";
                size = arrayList5.size() - 1;
            }
            while (size >= 0) {
                ArrayList<C1785Pv> arrayList6 = this.A03.get(size);
                for (int size10 = arrayList6.size() - 1; size10 >= 0; size10--) {
                    A00(arrayList6.get(size10));
                    if (arrayList6.isEmpty()) {
                        this.A03.remove(arrayList6);
                    }
                }
                size--;
            }
            A03(this.A06);
            A03(this.A04);
            A03(this.A00);
            A03(this.A02);
            A0G();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.AbstractC2412g0
    public final boolean A0Z(AbstractC1796Qg abstractC1796Qg, int i7, int i9, int i10, int i11) {
        View view = abstractC1796Qg.A0H;
        int translationX = i7 + ((int) abstractC1796Qg.A0H.getTranslationX());
        int translationY = i9 + ((int) abstractC1796Qg.A0H.getTranslationY());
        A02(abstractC1796Qg);
        int i12 = i10 - translationX;
        int i13 = i11 - translationY;
        if (i12 == 0 && i13 == 0) {
            A0U(abstractC1796Qg);
            return false;
        }
        if (i12 != 0) {
            view.setTranslationX(-i12);
        }
        if (i13 != 0) {
            view.setTranslationY(-i13);
        }
        this.A09.add(new C1786Pw(abstractC1796Qg, translationX, translationY, i10, i11));
        return true;
    }

    private void A00(C1785Pv c1785Pv) {
        if (c1785Pv.A05 != null) {
            A05(c1785Pv, c1785Pv.A05);
        }
        if (c1785Pv.A04 != null) {
            A05(c1785Pv, c1785Pv.A04);
        }
    }

    private void A01(AbstractC1796Qg abstractC1796Qg) {
        View view = abstractC1796Qg.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A06.add(abstractC1796Qg);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.setDuration(A0D());
        animation.alpha(0.0f).setListener(new C1780Pq(this, abstractC1796Qg, viewPropertyAnimatorAnimate, view)).start();
    }

    private void A02(AbstractC1796Qg abstractC1796Qg) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        abstractC1796Qg.A0H.animate().setInterpolator(A0B);
        A0L(abstractC1796Qg);
    }

    private final void A03(List<AbstractC1796Qg> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).A0H.animate().cancel();
        }
    }

    private void A04(List<C1785Pv> list, AbstractC1796Qg abstractC1796Qg) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C1785Pv changeInfo = list.get(size);
            if (A05(changeInfo, abstractC1796Qg) && changeInfo.A05 == null && changeInfo.A04 == null) {
                list.remove(changeInfo);
            }
        }
    }

    private boolean A05(C1785Pv c1785Pv, AbstractC1796Qg abstractC1796Qg) {
        boolean z3 = false;
        if (c1785Pv.A04 == abstractC1796Qg) {
            c1785Pv.A04 = null;
        } else {
            AbstractC1796Qg abstractC1796Qg2 = c1785Pv.A05;
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "F";
            strArr2[3] = "q2hYYatvKRTsdUwOPBYP5pb4s";
            if (abstractC1796Qg2 == abstractC1796Qg) {
                c1785Pv.A05 = null;
                z3 = true;
            } else {
                return false;
            }
        }
        abstractC1796Qg.A0H.setAlpha(1.0f);
        abstractC1796Qg.A0H.setTranslationX(0.0f);
        abstractC1796Qg.A0H.setTranslationY(0.0f);
        A0W(abstractC1796Qg, z3);
        return true;
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    @Override // com.facebook.ads.redexgen.core.QK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A0I() {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C12996j.A0I():void");
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final void A0L(AbstractC1796Qg abstractC1796Qg) {
        View view = abstractC1796Qg.A0H;
        view.animate().cancel();
        for (int i7 = this.A09.size() - 1; i7 >= 0; i7--) {
            if (this.A09.get(i7).A04 == abstractC1796Qg) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0U(abstractC1796Qg);
                this.A09.remove(i7);
            }
        }
        A04(this.A08, abstractC1796Qg);
        if (this.A0A.remove(abstractC1796Qg)) {
            view.setAlpha(1.0f);
            A0V(abstractC1796Qg);
        }
        if (this.A07.remove(abstractC1796Qg)) {
            view.setAlpha(1.0f);
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "yxRUaByjpu2evyevZXzo5CX3I8dRP";
            strArr2[5] = "IuT2zeZcrCaCkdpAEhiSgQgKuQzMH";
            A0T(abstractC1796Qg);
        }
        for (int i9 = this.A03.size() - 1; i9 >= 0; i9--) {
            ArrayList<C1785Pv> arrayList = this.A03.get(i9);
            A04(arrayList, abstractC1796Qg);
            if (arrayList.isEmpty()) {
                this.A03.remove(i9);
            }
        }
        for (int size = this.A05.size() - 1; size >= 0; size--) {
            ArrayList<C1786Pw> arrayList2 = this.A05.get(size);
            int i10 = arrayList2.size() - 1;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                if (arrayList2.get(i10).A04 == abstractC1796Qg) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    A0U(abstractC1796Qg);
                    arrayList2.remove(i10);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(size);
                    }
                } else {
                    i10--;
                }
            }
        }
        for (int size2 = this.A01.size() - 1; size2 >= 0; size2--) {
            ArrayList<AbstractC1796Qg> arrayList3 = this.A01.get(size2);
            if (arrayList3.remove(abstractC1796Qg)) {
                view.setAlpha(1.0f);
                A0T(abstractC1796Qg);
                if (arrayList3.isEmpty()) {
                    this.A01.remove(size2);
                }
            }
        }
        this.A06.remove(abstractC1796Qg);
        this.A00.remove(abstractC1796Qg);
        this.A02.remove(abstractC1796Qg);
        this.A04.remove(abstractC1796Qg);
        A0b();
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0M() {
        return (this.A07.isEmpty() && this.A08.isEmpty() && this.A09.isEmpty() && this.A0A.isEmpty() && this.A04.isEmpty() && this.A06.isEmpty() && this.A00.isEmpty() && this.A02.isEmpty() && this.A05.isEmpty() && this.A01.isEmpty() && this.A03.isEmpty()) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0S(AbstractC1796Qg abstractC1796Qg, List<Object> payloads) {
        return !payloads.isEmpty() || super.A0S(abstractC1796Qg, payloads);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2412g0
    public final boolean A0X(AbstractC1796Qg abstractC1796Qg) {
        A02(abstractC1796Qg);
        abstractC1796Qg.A0H.setAlpha(0.0f);
        this.A07.add(abstractC1796Qg);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2412g0
    public final boolean A0Y(AbstractC1796Qg abstractC1796Qg) {
        A02(abstractC1796Qg);
        this.A0A.add(abstractC1796Qg);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2412g0
    public final boolean A0a(AbstractC1796Qg abstractC1796Qg, AbstractC1796Qg abstractC1796Qg2, int i7, int i9, int i10, int i11) {
        if (abstractC1796Qg == abstractC1796Qg2) {
            return A0Z(abstractC1796Qg, i7, i9, i10, i11);
        }
        float translationX = abstractC1796Qg.A0H.getTranslationX();
        float translationY = abstractC1796Qg.A0H.getTranslationY();
        float prevTranslationY = abstractC1796Qg.A0H.getAlpha();
        A02(abstractC1796Qg);
        float prevTranslationX = i10 - i7;
        int deltaY = (int) (prevTranslationX - translationX);
        float prevTranslationX2 = i11 - i9;
        int deltaX = (int) (prevTranslationX2 - translationY);
        abstractC1796Qg.A0H.setTranslationX(translationX);
        abstractC1796Qg.A0H.setTranslationY(translationY);
        abstractC1796Qg.A0H.setAlpha(prevTranslationY);
        if (abstractC1796Qg2 != null) {
            A02(abstractC1796Qg2);
            float prevTranslationX3 = -deltaY;
            abstractC1796Qg2.A0H.setTranslationX(prevTranslationX3);
            float prevTranslationX4 = -deltaX;
            abstractC1796Qg2.A0H.setTranslationY(prevTranslationX4);
            abstractC1796Qg2.A0H.setAlpha(0.0f);
        }
        this.A08.add(new C1785Pv(abstractC1796Qg, abstractC1796Qg2, i7, i9, i10, i11));
        return true;
    }

    public final void A0b() {
        if (!A0M()) {
            A0G();
        }
    }

    public final void A0c(C1785Pv c1785Pv) {
        View view;
        AbstractC1796Qg holder = c1785Pv.A05;
        if (holder == null) {
            view = null;
        } else {
            view = holder.A0H;
        }
        AbstractC1796Qg holder2 = c1785Pv.A04;
        View view2 = holder2 != null ? holder2.A0H : null;
        if (view != null) {
            ViewPropertyAnimator oldViewAnim = view.animate().setDuration(A0B());
            this.A02.add(c1785Pv.A05);
            oldViewAnim.translationX(c1785Pv.A02 - c1785Pv.A00);
            oldViewAnim.translationY(c1785Pv.A03 - c1785Pv.A01);
            oldViewAnim.alpha(0.0f).setListener(new C1783Pt(this, c1785Pv, oldViewAnim, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.A02.add(c1785Pv.A04);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(A0B()).alpha(1.0f).setListener(new C1784Pu(this, c1785Pv, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public final void A0d(AbstractC1796Qg abstractC1796Qg) {
        View view = abstractC1796Qg.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A00.add(abstractC1796Qg);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(A0A());
        animation.setListener(new C1781Pr(this, abstractC1796Qg, view, viewPropertyAnimatorAnimate)).start();
    }

    public final void A0e(AbstractC1796Qg abstractC1796Qg, int i7, int i9, int i10, int i11) {
        View view = abstractC1796Qg.A0H;
        int i12 = i10 - i7;
        int i13 = i11 - i9;
        if (i12 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i13 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A04.add(abstractC1796Qg);
        viewPropertyAnimatorAnimate.setDuration(A0C()).setListener(new C1782Ps(this, abstractC1796Qg, i12, view, i13, viewPropertyAnimatorAnimate)).start();
    }
}
