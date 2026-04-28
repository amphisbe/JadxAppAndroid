package androidx.viewpager.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class j extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager f10340a;

    public j(ViewPager viewPager) {
        this.f10340a = viewPager;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.f10340a.dataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f10340a.dataSetChanged();
    }
}
