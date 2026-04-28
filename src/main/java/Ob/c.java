package Ob;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends FrameLayout implements Mb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f6174a;

    @Override // Mb.b
    public final void a(int i7, int i9) {
        b bVar = this.f6174a;
        if (bVar != null) {
            bVar.C0();
        }
    }

    @Override // Mb.b
    public final void b(boolean z3, int i7, float f5, int i9) {
        b bVar = this.f6174a;
        if (bVar != null) {
            bVar.p(f5);
        }
    }

    @Override // Mb.b
    public final void c(boolean z3, int i7, float f5, int i9) {
        b bVar = this.f6174a;
        if (bVar != null) {
            bVar.w(f5);
        }
    }

    @Override // Mb.b
    public final void d(int i7, int i9) {
        b bVar = this.f6174a;
        if (bVar != null) {
            bVar.q0();
        }
    }

    @Override // Mb.b
    public int getContentBottom() {
        return getBottom();
    }

    @Override // Mb.b
    public int getContentLeft() {
        return getLeft();
    }

    public a getContentPositionDataProvider() {
        return null;
    }

    @Override // Mb.b
    public int getContentRight() {
        return getRight();
    }

    @Override // Mb.b
    public int getContentTop() {
        return getTop();
    }

    public b getOnPagerTitleChangeListener() {
        return this.f6174a;
    }

    public void setContentPositionDataProvider(a aVar) {
    }

    public void setContentView(View view) {
        removeAllViews();
        if (view != null) {
            addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void setOnPagerTitleChangeListener(b bVar) {
        this.f6174a = bVar;
    }

    public void setContentView(int i7) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(i7, (ViewGroup) null);
        removeAllViews();
        if (viewInflate != null) {
            addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
