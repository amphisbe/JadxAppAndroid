package Ib;

import Lb.b;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseBooleanArray f4151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray f4152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f4159i;

    public final void a(int i7) {
        b bVar = this.f4159i;
        if (bVar != null) {
            int i9 = this.f4153c;
            LinearLayout linearLayout = bVar.f5439b;
            if (linearLayout != null) {
                KeyEvent.Callback childAt = linearLayout.getChildAt(i7);
                if (childAt instanceof Mb.b) {
                    ((Mb.b) childAt).a(i7, i9);
                }
            }
        }
        this.f4151a.put(i7, true);
    }

    public final void b(int i7, float f5, boolean z3, boolean z7) {
        if (this.f4158h || i7 == this.f4154d || this.f4157g == 1 || z7) {
            b bVar = this.f4159i;
            if (bVar != null) {
                int i9 = this.f4153c;
                LinearLayout linearLayout = bVar.f5439b;
                if (linearLayout != null) {
                    KeyEvent.Callback childAt = linearLayout.getChildAt(i7);
                    if (childAt instanceof Mb.b) {
                        ((Mb.b) childAt).c(z3, i7, f5, i9);
                    }
                }
            }
            this.f4152b.put(i7, Float.valueOf(1.0f - f5));
        }
    }

    public final void c(int i7, float f5, boolean z3, boolean z7) {
        boolean z10 = this.f4158h;
        SparseArray sparseArray = this.f4152b;
        if (!z10 && i7 != this.f4155e && this.f4157g != 1) {
            int i9 = this.f4154d;
            if (((i7 != i9 - 1 && i7 != i9 + 1) || ((Float) sparseArray.get(i7, Float.valueOf(0.0f))).floatValue() == 1.0f) && !z7) {
                return;
            }
        }
        b bVar = this.f4159i;
        if (bVar != null) {
            int i10 = this.f4153c;
            LinearLayout linearLayout = bVar.f5439b;
            if (linearLayout != null) {
                KeyEvent.Callback childAt = linearLayout.getChildAt(i7);
                if (childAt instanceof Mb.b) {
                    ((Mb.b) childAt).b(z3, i7, f5, i10);
                }
            }
        }
        sparseArray.put(i7, Float.valueOf(f5));
    }

    public final void d(int i7) {
        b bVar = this.f4159i;
        if (bVar != null) {
            int i9 = this.f4153c;
            LinearLayout linearLayout = bVar.f5439b;
            if (linearLayout != null) {
                KeyEvent.Callback childAt = linearLayout.getChildAt(i7);
                if (childAt instanceof Mb.b) {
                    ((Mb.b) childAt).d(i7, i9);
                }
                if (!bVar.f5444g && !bVar.k && bVar.f5438a != null) {
                    ArrayList arrayList = bVar.f5451p;
                    if (arrayList.size() > 0) {
                        Nb.a aVar = (Nb.a) arrayList.get(Math.min(arrayList.size() - 1, i7));
                        if (bVar.f5445h) {
                            float fA = ((aVar.a() / 2) + aVar.f5991a) - (bVar.f5438a.getWidth() * bVar.f5446i);
                            if (bVar.j) {
                                bVar.f5438a.smoothScrollTo((int) fA, 0);
                            } else {
                                bVar.f5438a.scrollTo((int) fA, 0);
                            }
                        } else {
                            int scrollX = bVar.f5438a.getScrollX();
                            int i10 = aVar.f5991a;
                            if (scrollX <= i10) {
                                int width = bVar.getWidth() + bVar.f5438a.getScrollX();
                                int i11 = aVar.f5993c;
                                if (width < i11) {
                                    if (bVar.j) {
                                        bVar.f5438a.smoothScrollTo(i11 - bVar.getWidth(), 0);
                                    } else {
                                        bVar.f5438a.scrollTo(i11 - bVar.getWidth(), 0);
                                    }
                                }
                            } else if (bVar.j) {
                                bVar.f5438a.smoothScrollTo(i10, 0);
                            } else {
                                bVar.f5438a.scrollTo(i10, 0);
                            }
                        }
                    }
                }
            }
        }
        this.f4151a.put(i7, false);
    }
}
