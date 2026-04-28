package Lb;

import Mb.c;
import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends FrameLayout implements Jb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HorizontalScrollView f5438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f5439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f5440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f5441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Mb.a f5442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ib.a f5443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5446i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5450o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f5451p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f5452q;

    public b(Context context) {
        super(context);
        this.f5446i = 0.5f;
        this.j = true;
        this.k = true;
        this.f5450o = true;
        this.f5451p = new ArrayList();
        this.f5452q = new a(this, 0);
        Ib.a aVar = new Ib.a();
        aVar.f4151a = new SparseBooleanArray();
        aVar.f4152b = new SparseArray();
        this.f5443f = aVar;
        aVar.f4159i = this;
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams;
        removeAllViews();
        View viewInflate = this.f5444g ? LayoutInflater.from(getContext()).inflate(R.layout.pager_navigator_layout_no_scroll, this) : LayoutInflater.from(getContext()).inflate(R.layout.pager_navigator_layout, this);
        this.f5438a = (HorizontalScrollView) viewInflate.findViewById(R.id.scroll_view);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.title_container);
        this.f5439b = linearLayout;
        linearLayout.setPadding(this.f5448m, 0, this.f5447l, 0);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.indicator_container);
        this.f5440c = linearLayout2;
        if (this.f5449n) {
            linearLayout2.getParent().bringChildToFront(this.f5440c);
        }
        int i7 = this.f5443f.f4153c;
        for (int i9 = 0; i9 < i7; i9++) {
            View view = (View) this.f5442e.c(getContext(), i9);
            if (this.f5444g) {
                layoutParams = new LinearLayout.LayoutParams(0, -1);
                Mb.a aVar = this.f5442e;
                getContext();
                aVar.getClass();
                layoutParams.weight = 1.0f;
            } else {
                layoutParams = new LinearLayout.LayoutParams(-2, -1);
            }
            this.f5439b.addView(view, layoutParams);
        }
        Mb.a aVar2 = this.f5442e;
        if (aVar2 != null) {
            c cVarB = aVar2.b(getContext());
            this.f5441d = cVarB;
            if (cVarB instanceof View) {
                this.f5440c.addView((View) this.f5441d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(float r21, int r22) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Lb.b.b(float, int):void");
    }

    public final void c(int i7) {
        if (this.f5442e != null) {
            Ib.a aVar = this.f5443f;
            aVar.f4155e = aVar.f4154d;
            aVar.f4154d = i7;
            aVar.d(i7);
            for (int i9 = 0; i9 < aVar.f4153c; i9++) {
                if (i9 != aVar.f4154d && !aVar.f4151a.get(i9)) {
                    aVar.a(i9);
                }
            }
            c cVar = this.f5441d;
            if (cVar != null) {
                cVar.getClass();
            }
        }
    }

    public Mb.a getAdapter() {
        return this.f5442e;
    }

    public int getLeftPadding() {
        return this.f5448m;
    }

    public c getPagerIndicator() {
        return this.f5441d;
    }

    public int getRightPadding() {
        return this.f5447l;
    }

    public float getScrollPivotX() {
        return this.f5446i;
    }

    public LinearLayout getTitleContainer() {
        return this.f5439b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        if (this.f5442e != null) {
            ArrayList arrayList = this.f5451p;
            arrayList.clear();
            Ib.a aVar = this.f5443f;
            int i12 = aVar.f4153c;
            for (int i13 = 0; i13 < i12; i13++) {
                Nb.a aVar2 = new Nb.a();
                View childAt = this.f5439b.getChildAt(i13);
                if (childAt != 0) {
                    aVar2.f5991a = childAt.getLeft();
                    aVar2.f5992b = childAt.getTop();
                    aVar2.f5993c = childAt.getRight();
                    childAt.getBottom();
                    if (childAt instanceof Mb.b) {
                        Mb.b bVar = (Mb.b) childAt;
                        aVar2.f5994d = bVar.getContentLeft();
                        bVar.getContentTop();
                        aVar2.f5995e = bVar.getContentRight();
                        bVar.getContentBottom();
                    } else {
                        aVar2.f5994d = aVar2.f5991a;
                        aVar2.f5995e = aVar2.f5993c;
                    }
                }
                arrayList.add(aVar2);
            }
            c cVar = this.f5441d;
            if (cVar != null) {
                ((Z3.a) cVar).j = arrayList;
            }
            if (this.f5450o && aVar.f4157g == 0) {
                c(aVar.f4154d);
                b(0.0f, aVar.f4154d);
            }
        }
    }

    public void setAdapter(Mb.a aVar) {
        Mb.a aVar2 = this.f5442e;
        if (aVar2 == aVar) {
            return;
        }
        a aVar3 = this.f5452q;
        if (aVar2 != null) {
            aVar2.f5827a.unregisterObserver(aVar3);
        }
        this.f5442e = aVar;
        Ib.a aVar4 = this.f5443f;
        if (aVar == null) {
            aVar4.f4153c = 0;
            aVar4.f4151a.clear();
            aVar4.f4152b.clear();
            a();
            return;
        }
        aVar.f5827a.registerObserver(aVar3);
        aVar4.f4153c = this.f5442e.a();
        aVar4.f4151a.clear();
        aVar4.f4152b.clear();
        if (this.f5439b != null) {
            this.f5442e.f5827a.notifyChanged();
        }
    }

    public void setAdjustMode(boolean z3) {
        this.f5444g = z3;
    }

    public void setEnablePivotScroll(boolean z3) {
        this.f5445h = z3;
    }

    public void setFollowTouch(boolean z3) {
        this.k = z3;
    }

    public void setIndicatorOnTop(boolean z3) {
        this.f5449n = z3;
    }

    public void setLeftPadding(int i7) {
        this.f5448m = i7;
    }

    public void setReselectWhenLayout(boolean z3) {
        this.f5450o = z3;
    }

    public void setRightPadding(int i7) {
        this.f5447l = i7;
    }

    public void setScrollPivotX(float f5) {
        this.f5446i = f5;
    }

    public void setSkimOver(boolean z3) {
        this.f5443f.f4158h = z3;
    }

    public void setSmoothScroll(boolean z3) {
        this.j = z3;
    }
}
