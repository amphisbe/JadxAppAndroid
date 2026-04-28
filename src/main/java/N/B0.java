package n;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class B0 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34565b;

    public /* synthetic */ B0(Object obj, int i7) {
        this.f34564a = i7;
        this.f34565b = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i7, long j) {
        C3997w0 c3997w0;
        switch (this.f34564a) {
            case 0:
                if (i7 != -1 && (c3997w0 = ((H0) this.f34565b).f34585c) != null) {
                    c3997w0.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f34565b).q(i7);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i7 = this.f34564a;
    }
}
