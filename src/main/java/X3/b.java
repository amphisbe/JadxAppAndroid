package X3;

import androidx.recyclerview.widget.GridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends GridLayoutManager.SpanSizeLookup {
    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i7) {
        return i7 == 6 ? 2 : 1;
    }
}
