package J4;

import android.view.View;
import android.widget.AdapterView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K4.c f4349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f4350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f4351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AdapterView.OnItemClickListener f4352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4353e;

    public b(K4.c mapping, View rootView, AdapterView hostView) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.f4349a = mapping;
        this.f4350b = new WeakReference(hostView);
        this.f4351c = new WeakReference(rootView);
        this.f4352d = hostView.getOnItemClickListener();
        this.f4353e = true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        AdapterView.OnItemClickListener onItemClickListener = this.f4352d;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i7, j);
        }
        View view2 = (View) this.f4351c.get();
        AdapterView adapterView2 = (AdapterView) this.f4350b.get();
        if (view2 == null || adapterView2 == null) {
            return;
        }
        c.c(this.f4349a, view2, adapterView2);
    }
}
