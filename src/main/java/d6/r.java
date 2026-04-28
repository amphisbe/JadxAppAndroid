package d6;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import n.C3948P;
import n.C3951T;
import n.H0;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31135b;

    public /* synthetic */ r(Object obj, int i7) {
        this.f31134a = i7;
        this.f31135b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        Object item;
        switch (this.f31134a) {
            case 0:
                t tVar = (t) this.f31135b;
                if (i7 < 0) {
                    H0 h02 = tVar.f31139e;
                    item = !h02.f34606z.isShowing() ? null : h02.f34585c.getSelectedItem();
                } else {
                    item = tVar.getAdapter().getItem(i7);
                }
                t.a(tVar, item);
                AdapterView.OnItemClickListener onItemClickListener = tVar.getOnItemClickListener();
                H0 h03 = tVar.f31139e;
                if (onItemClickListener != null) {
                    if (view == null || i7 < 0) {
                        view = h03.f34606z.isShowing() ? h03.f34585c.getSelectedView() : null;
                        i7 = !h03.f34606z.isShowing() ? -1 : h03.f34585c.getSelectedItemPosition();
                        j = !h03.f34606z.isShowing() ? Long.MIN_VALUE : h03.f34585c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(h03.f34585c, view, i7, j);
                }
                h03.dismiss();
                break;
            case 1:
                C3948P c3948p = (C3948P) this.f31135b;
                c3948p.f34625G.setSelection(i7);
                C3951T c3951t = c3948p.f34625G;
                if (c3951t.getOnItemClickListener() != null) {
                    c3951t.performItemClick(view, i7, c3948p.f34622D.getItemId(i7));
                }
                c3948p.dismiss();
                break;
            default:
                ((SearchView) this.f31135b).p(i7);
                break;
        }
    }
}
