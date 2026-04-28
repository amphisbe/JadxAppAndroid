package androidx.transition;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class F extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10242c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f10240a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10241b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10243d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10244e = 0;

    @Override // androidx.transition.x
    public final x addListener(InterfaceC0817v interfaceC0817v) {
        return (F) super.addListener(interfaceC0817v);
    }

    @Override // androidx.transition.x
    public final x addTarget(View view) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).addTarget(view);
        }
        return (F) super.addTarget(view);
    }

    @Override // androidx.transition.x
    public final void cancel() {
        super.cancel();
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).cancel();
        }
    }

    @Override // androidx.transition.x
    public final void captureEndValues(I i7) {
        if (isValidTarget(i7.f10247b)) {
            for (x xVar : this.f10240a) {
                if (xVar.isValidTarget(i7.f10247b)) {
                    xVar.captureEndValues(i7);
                    i7.f10248c.add(xVar);
                }
            }
        }
    }

    @Override // androidx.transition.x
    public final void capturePropagationValues(I i7) {
        super.capturePropagationValues(i7);
        int size = this.f10240a.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((x) this.f10240a.get(i9)).capturePropagationValues(i7);
        }
    }

    @Override // androidx.transition.x
    public final void captureStartValues(I i7) {
        if (isValidTarget(i7.f10247b)) {
            for (x xVar : this.f10240a) {
                if (xVar.isValidTarget(i7.f10247b)) {
                    xVar.captureStartValues(i7);
                    i7.f10248c.add(xVar);
                }
            }
        }
    }

    @Override // androidx.transition.x
    public final void createAnimators(ViewGroup viewGroup, J j, J j9, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            x xVar = (x) this.f10240a.get(i7);
            if (startDelay > 0 && (this.f10241b || i7 == 0)) {
                long startDelay2 = xVar.getStartDelay();
                if (startDelay2 > 0) {
                    xVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    xVar.setStartDelay(startDelay);
                }
            }
            xVar.createAnimators(viewGroup, j, j9, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.x
    public final x excludeTarget(View view, boolean z3) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).excludeTarget(view, z3);
        }
        return super.excludeTarget(view, z3);
    }

    public final void f(x xVar) {
        this.f10240a.add(xVar);
        xVar.mParent = this;
        long j = this.mDuration;
        if (j >= 0) {
            xVar.setDuration(j);
        }
        if ((this.f10244e & 1) != 0) {
            xVar.setInterpolator(getInterpolator());
        }
        if ((this.f10244e & 2) != 0) {
            getPropagation();
            xVar.setPropagation(null);
        }
        if ((this.f10244e & 4) != 0) {
            xVar.setPathMotion(getPathMotion());
        }
        if ((this.f10244e & 8) != 0) {
            xVar.setEpicenterCallback(getEpicenterCallback());
        }
    }

    @Override // androidx.transition.x
    public final void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).forceToEnd(viewGroup);
        }
    }

    public final x g(int i7) {
        if (i7 < 0 || i7 >= this.f10240a.size()) {
            return null;
        }
        return (x) this.f10240a.get(i7);
    }

    @Override // androidx.transition.x
    public final boolean hasAnimators() {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            if (((x) this.f10240a.get(i7)).hasAnimators()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.x
    public final boolean isSeekingSupported() {
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!((x) this.f10240a.get(i7)).isSeekingSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.x
    public final void pause(View view) {
        super.pause(view);
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).pause(view);
        }
    }

    @Override // androidx.transition.x
    public final void prepareAnimatorsForSeeking() {
        this.mTotalDuration = 0L;
        int i7 = 0;
        E e2 = new E(this, i7);
        while (i7 < this.f10240a.size()) {
            x xVar = (x) this.f10240a.get(i7);
            xVar.addListener(e2);
            xVar.prepareAnimatorsForSeeking();
            long totalDurationMillis = xVar.getTotalDurationMillis();
            if (this.f10241b) {
                this.mTotalDuration = Math.max(this.mTotalDuration, totalDurationMillis);
            } else {
                long j = this.mTotalDuration;
                xVar.mSeekOffsetInParent = j;
                this.mTotalDuration = j + totalDurationMillis;
            }
            i7++;
        }
    }

    @Override // androidx.transition.x
    public final x removeListener(InterfaceC0817v interfaceC0817v) {
        return (F) super.removeListener(interfaceC0817v);
    }

    @Override // androidx.transition.x
    public final x removeTarget(int i7) {
        for (int i9 = 0; i9 < this.f10240a.size(); i9++) {
            ((x) this.f10240a.get(i9)).removeTarget(i7);
        }
        return (F) super.removeTarget(i7);
    }

    @Override // androidx.transition.x
    public final void resume(View view) {
        super.resume(view);
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).resume(view);
        }
    }

    @Override // androidx.transition.x
    public final void runAnimators() {
        if (this.f10240a.isEmpty()) {
            start();
            end();
            return;
        }
        E e2 = new E();
        e2.f10239b = this;
        Iterator it = this.f10240a.iterator();
        while (it.hasNext()) {
            ((x) it.next()).addListener(e2);
        }
        this.f10242c = this.f10240a.size();
        if (this.f10241b) {
            Iterator it2 = this.f10240a.iterator();
            while (it2.hasNext()) {
                ((x) it2.next()).runAnimators();
            }
            return;
        }
        for (int i7 = 1; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7 - 1)).addListener(new E((x) this.f10240a.get(i7), 2));
        }
        x xVar = (x) this.f10240a.get(0);
        if (xVar != null) {
            xVar.runAnimators();
        }
    }

    @Override // androidx.transition.x
    public final void setCanRemoveViews(boolean z3) {
        super.setCanRemoveViews(z3);
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).setCanRemoveViews(z3);
        }
    }

    @Override // androidx.transition.x
    public final void setCurrentPlayTimeMillis(long j, long j9) {
        long totalDurationMillis = getTotalDurationMillis();
        if (this.mParent != null) {
            if (j < 0 && j9 < 0) {
                return;
            }
            if (j > totalDurationMillis && j9 > totalDurationMillis) {
                return;
            }
        }
        boolean z3 = j < j9;
        if ((j >= 0 && j9 < 0) || (j <= totalDurationMillis && j9 > totalDurationMillis)) {
            this.mEnded = false;
            notifyListeners(InterfaceC0818w.a8, z3);
        }
        if (this.f10241b) {
            for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
                ((x) this.f10240a.get(i7)).setCurrentPlayTimeMillis(j, j9);
            }
        } else {
            int size = 1;
            while (true) {
                if (size >= this.f10240a.size()) {
                    size = this.f10240a.size();
                    break;
                } else if (((x) this.f10240a.get(size)).mSeekOffsetInParent > j9) {
                    break;
                } else {
                    size++;
                }
            }
            int i9 = size - 1;
            if (j >= j9) {
                while (i9 < this.f10240a.size()) {
                    x xVar = (x) this.f10240a.get(i9);
                    long j10 = xVar.mSeekOffsetInParent;
                    int i10 = i9;
                    long j11 = j - j10;
                    if (j11 < 0) {
                        break;
                    }
                    xVar.setCurrentPlayTimeMillis(j11, j9 - j10);
                    i9 = i10 + 1;
                }
            } else {
                while (i9 >= 0) {
                    x xVar2 = (x) this.f10240a.get(i9);
                    long j12 = xVar2.mSeekOffsetInParent;
                    long j13 = j - j12;
                    xVar2.setCurrentPlayTimeMillis(j13, j9 - j12);
                    if (j13 >= 0) {
                        break;
                    } else {
                        i9--;
                    }
                }
            }
        }
        if (this.mParent != null) {
            if ((j <= totalDurationMillis || j9 > totalDurationMillis) && (j >= 0 || j9 < 0)) {
                return;
            }
            if (j > totalDurationMillis) {
                this.mEnded = true;
            }
            notifyListeners(InterfaceC0818w.b8, z3);
        }
    }

    @Override // androidx.transition.x
    public final x setDuration(long j) {
        ArrayList arrayList;
        super.setDuration(j);
        if (this.mDuration >= 0 && (arrayList = this.f10240a) != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((x) this.f10240a.get(i7)).setDuration(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.x
    public final void setEpicenterCallback(r rVar) {
        super.setEpicenterCallback(rVar);
        this.f10244e |= 8;
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).setEpicenterCallback(rVar);
        }
    }

    @Override // androidx.transition.x
    public final x setInterpolator(TimeInterpolator timeInterpolator) {
        this.f10244e |= 1;
        ArrayList arrayList = this.f10240a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((x) this.f10240a.get(i7)).setInterpolator(timeInterpolator);
            }
        }
        return (F) super.setInterpolator(timeInterpolator);
    }

    @Override // androidx.transition.x
    public final void setPathMotion(AbstractC0810n abstractC0810n) {
        super.setPathMotion(abstractC0810n);
        this.f10244e |= 4;
        if (this.f10240a != null) {
            for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
                ((x) this.f10240a.get(i7)).setPathMotion(abstractC0810n);
            }
        }
    }

    @Override // androidx.transition.x
    public final void setPropagation(C c5) {
        super.setPropagation(null);
        this.f10244e |= 2;
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((x) this.f10240a.get(i7)).setPropagation(null);
        }
    }

    @Override // androidx.transition.x
    public final x setStartDelay(long j) {
        return (F) super.setStartDelay(j);
    }

    @Override // androidx.transition.x
    public final String toString(String str) {
        String string = super.toString(str);
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            StringBuilder sbC = AbstractC4428f.c(string, "\n");
            sbC.append(((x) this.f10240a.get(i7)).toString(str + "  "));
            string = sbC.toString();
        }
        return string;
    }

    @Override // androidx.transition.x
    /* JADX INFO: renamed from: clone */
    public final x mo12clone() {
        F f5 = (F) super.mo12clone();
        f5.f10240a = new ArrayList();
        int size = this.f10240a.size();
        for (int i7 = 0; i7 < size; i7++) {
            x xVarMo12clone = ((x) this.f10240a.get(i7)).mo12clone();
            f5.f10240a.add(xVarMo12clone);
            xVarMo12clone.mParent = f5;
        }
        return f5;
    }

    @Override // androidx.transition.x
    public final x addTarget(int i7) {
        for (int i9 = 0; i9 < this.f10240a.size(); i9++) {
            ((x) this.f10240a.get(i9)).addTarget(i7);
        }
        return (F) super.addTarget(i7);
    }

    @Override // androidx.transition.x
    public final x excludeTarget(String str, boolean z3) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).excludeTarget(str, z3);
        }
        return super.excludeTarget(str, z3);
    }

    @Override // androidx.transition.x
    public final x removeTarget(View view) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).removeTarget(view);
        }
        return (F) super.removeTarget(view);
    }

    @Override // androidx.transition.x
    public final x addTarget(String str) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).addTarget(str);
        }
        return (F) super.addTarget(str);
    }

    @Override // androidx.transition.x
    public final x excludeTarget(int i7, boolean z3) {
        for (int i9 = 0; i9 < this.f10240a.size(); i9++) {
            ((x) this.f10240a.get(i9)).excludeTarget(i7, z3);
        }
        return super.excludeTarget(i7, z3);
    }

    @Override // androidx.transition.x
    public final x removeTarget(Class cls) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).removeTarget((Class<?>) cls);
        }
        return (F) super.removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.x
    public final x addTarget(Class cls) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).addTarget((Class<?>) cls);
        }
        return (F) super.addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.x
    public final x excludeTarget(Class cls, boolean z3) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).excludeTarget((Class<?>) cls, z3);
        }
        return super.excludeTarget((Class<?>) cls, z3);
    }

    @Override // androidx.transition.x
    public final x removeTarget(String str) {
        for (int i7 = 0; i7 < this.f10240a.size(); i7++) {
            ((x) this.f10240a.get(i7)).removeTarget(str);
        }
        return (F) super.removeTarget(str);
    }
}
