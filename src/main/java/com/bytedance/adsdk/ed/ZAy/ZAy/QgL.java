package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Path;
import com.bytedance.adsdk.ed.JXf.ed.JEb;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class QgL implements TH, cMH {
    private final com.bytedance.adsdk.ed.JXf.ed.JEb HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f17167pc;
    private final Path ZAy = new Path();
    private final Path ed = new Path();
    private final Path JXf = new Path();
    private final List<TH> ys = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.ZAy.ZAy.QgL$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[JEb.ZAy.values().length];
            ZAy = iArr;
            try {
                iArr[JEb.ZAy.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[JEb.ZAy.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[JEb.ZAy.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ZAy[JEb.ZAy.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ZAy[JEb.ZAy.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public QgL(com.bytedance.adsdk.ed.JXf.ed.JEb jEb) {
        this.f17167pc = jEb.ZAy();
        this.HFI = jEb;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.cMH
    public void ZAy(ListIterator<JXf> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            JXf jXfPrevious = listIterator.previous();
            if (jXfPrevious instanceof TH) {
                this.ys.add((TH) jXfPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        this.JXf.reset();
        if (this.HFI.JXf()) {
            return this.JXf;
        }
        int i7 = AnonymousClass1.ZAy[this.HFI.ed().ordinal()];
        if (i7 == 1) {
            ZAy();
        } else if (i7 == 2) {
            ZAy(Path.Op.UNION);
        } else if (i7 == 3) {
            ZAy(Path.Op.REVERSE_DIFFERENCE);
        } else if (i7 == 4) {
            ZAy(Path.Op.INTERSECT);
        } else if (i7 == 5) {
            ZAy(Path.Op.XOR);
        }
        return this.JXf;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
        for (int i7 = 0; i7 < this.ys.size(); i7++) {
            this.ys.get(i7).ZAy(list, list2);
        }
    }

    private void ZAy() {
        for (int i7 = 0; i7 < this.ys.size(); i7++) {
            this.JXf.addPath(this.ys.get(i7).pc());
        }
    }

    private void ZAy(Path.Op op) {
        this.ed.reset();
        this.ZAy.reset();
        for (int size = this.ys.size() - 1; size > 0; size--) {
            TH th = this.ys.get(size);
            if (th instanceof pc) {
                pc pcVar = (pc) th;
                List<TH> listEd = pcVar.ed();
                for (int size2 = listEd.size() - 1; size2 >= 0; size2--) {
                    Path pathPc = listEd.get(size2).pc();
                    pathPc.transform(pcVar.JXf());
                    this.ed.addPath(pathPc);
                }
            } else {
                this.ed.addPath(th.pc());
            }
        }
        TH th2 = this.ys.get(0);
        if (th2 instanceof pc) {
            pc pcVar2 = (pc) th2;
            List<TH> listEd2 = pcVar2.ed();
            for (int i7 = 0; i7 < listEd2.size(); i7++) {
                Path pathPc2 = listEd2.get(i7).pc();
                pathPc2.transform(pcVar2.JXf());
                this.ZAy.addPath(pathPc2);
            }
        } else {
            this.ZAy.set(th2.pc());
        }
        this.JXf.op(this.ZAy, this.ed, op);
    }
}
