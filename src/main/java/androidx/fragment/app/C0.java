package androidx.fragment.app;

import M.AbstractC0561e0;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class C0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9886e;

    public C0(int i7, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f9882a = i7;
        this.f9883b = arrayList;
        this.f9884c = arrayList2;
        this.f9885d = arrayList3;
        this.f9886e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i7 = 0; i7 < this.f9882a; i7++) {
            View view = (View) this.f9883b.get(i7);
            String str = (String) this.f9884c.get(i7);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            M.S.v(view, str);
            M.S.v((View) this.f9885d.get(i7), (String) this.f9886e.get(i7));
        }
    }
}
