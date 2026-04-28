package v3;

import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.layoutmanager.HoverStaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends RecyclerView.AdapterDataObserver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoverStaggeredGridLayoutManager f38117b;

    public h(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager) {
        this.f38117b = hoverStaggeredGridLayoutManager;
    }

    public final void a(int i7) {
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.f38117b;
        Integer num = (Integer) hoverStaggeredGridLayoutManager.f19184b.remove(i7);
        int iK = HoverStaggeredGridLayoutManager.k(hoverStaggeredGridLayoutManager, num.intValue());
        if (iK != -1) {
            hoverStaggeredGridLayoutManager.f19184b.add(iK, num);
        } else {
            hoverStaggeredGridLayoutManager.f19184b.add(num);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.f38117b;
        hoverStaggeredGridLayoutManager.f19184b.clear();
        int itemCount = hoverStaggeredGridLayoutManager.f19183a.getItemCount();
        for (int i7 = 0; i7 < itemCount; i7++) {
            hoverStaggeredGridLayoutManager.f19183a.m(i7);
        }
        if (hoverStaggeredGridLayoutManager.f19186d == null || hoverStaggeredGridLayoutManager.f19184b.contains(Integer.valueOf(hoverStaggeredGridLayoutManager.f19187e))) {
            return;
        }
        hoverStaggeredGridLayoutManager.q(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i7, int i9) {
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.f38117b;
        int size = hoverStaggeredGridLayoutManager.f19184b.size();
        if (size > 0) {
            for (int iK = HoverStaggeredGridLayoutManager.k(hoverStaggeredGridLayoutManager, i7); iK != -1 && iK < size; iK++) {
                ArrayList arrayList = hoverStaggeredGridLayoutManager.f19184b;
                arrayList.set(iK, Integer.valueOf(((Integer) arrayList.get(iK)).intValue() + i9));
            }
        }
        for (int i10 = i7; i10 < i7 + i9; i10++) {
            hoverStaggeredGridLayoutManager.f19183a.m(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeMoved(int i7, int i9, int i10) {
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.f38117b;
        int size = hoverStaggeredGridLayoutManager.f19184b.size();
        if (size > 0) {
            if (i7 < i9) {
                for (int iK = HoverStaggeredGridLayoutManager.k(hoverStaggeredGridLayoutManager, i7); iK != -1 && iK < size; iK++) {
                    int iIntValue = ((Integer) hoverStaggeredGridLayoutManager.f19184b.get(iK)).intValue();
                    if (iIntValue >= i7 && iIntValue < i7 + i10) {
                        hoverStaggeredGridLayoutManager.f19184b.set(iK, Integer.valueOf(iIntValue - (i9 - i7)));
                        a(iK);
                    } else {
                        if (iIntValue < i7 + i10 || iIntValue > i9) {
                            return;
                        }
                        hoverStaggeredGridLayoutManager.f19184b.set(iK, Integer.valueOf(iIntValue - i10));
                        a(iK);
                    }
                }
                return;
            }
            for (int iK2 = HoverStaggeredGridLayoutManager.k(hoverStaggeredGridLayoutManager, i9); iK2 != -1 && iK2 < size; iK2++) {
                int iIntValue2 = ((Integer) hoverStaggeredGridLayoutManager.f19184b.get(iK2)).intValue();
                if (iIntValue2 >= i7 && iIntValue2 < i7 + i10) {
                    hoverStaggeredGridLayoutManager.f19184b.set(iK2, Integer.valueOf((i9 - i7) + iIntValue2));
                    a(iK2);
                } else {
                    if (iIntValue2 < i9 || iIntValue2 > i7) {
                        return;
                    }
                    hoverStaggeredGridLayoutManager.f19184b.set(iK2, Integer.valueOf(iIntValue2 + i10));
                    a(iK2);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeRemoved(int i7, int i9) {
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.f38117b;
        int size = hoverStaggeredGridLayoutManager.f19184b.size();
        if (size > 0) {
            int i10 = i7 + i9;
            for (int i11 = i10 - 1; i11 >= i7; i11--) {
                int iN = hoverStaggeredGridLayoutManager.n(i11);
                if (iN != -1) {
                    hoverStaggeredGridLayoutManager.f19184b.remove(iN);
                    size--;
                }
            }
            if (hoverStaggeredGridLayoutManager.f19186d != null && !hoverStaggeredGridLayoutManager.f19184b.contains(Integer.valueOf(hoverStaggeredGridLayoutManager.f19187e))) {
                hoverStaggeredGridLayoutManager.q(null);
            }
            for (int iK = HoverStaggeredGridLayoutManager.k(hoverStaggeredGridLayoutManager, i10); iK != -1 && iK < size; iK++) {
                ArrayList arrayList = hoverStaggeredGridLayoutManager.f19184b;
                arrayList.set(iK, Integer.valueOf(((Integer) arrayList.get(iK)).intValue() - i9));
            }
        }
    }
}
