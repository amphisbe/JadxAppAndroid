package v3;

import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.layoutmanager.HoverGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: v3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4516b extends RecyclerView.AdapterDataObserver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoverGridLayoutManager f38105b;

    public C4516b(HoverGridLayoutManager hoverGridLayoutManager) {
        this.f38105b = hoverGridLayoutManager;
    }

    public final void a(int i7) {
        HoverGridLayoutManager hoverGridLayoutManager = this.f38105b;
        Integer num = (Integer) hoverGridLayoutManager.f19167b.remove(i7);
        int iK = HoverGridLayoutManager.k(hoverGridLayoutManager, num.intValue());
        if (iK != -1) {
            hoverGridLayoutManager.f19167b.add(iK, num);
        } else {
            hoverGridLayoutManager.f19167b.add(num);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        HoverGridLayoutManager hoverGridLayoutManager = this.f38105b;
        hoverGridLayoutManager.f19167b.clear();
        int itemCount = hoverGridLayoutManager.f19166a.getItemCount();
        for (int i7 = 0; i7 < itemCount; i7++) {
            hoverGridLayoutManager.f19166a.m(i7);
        }
        if (hoverGridLayoutManager.f19169d == null || hoverGridLayoutManager.f19167b.contains(Integer.valueOf(hoverGridLayoutManager.f19170e))) {
            return;
        }
        hoverGridLayoutManager.q(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i7, int i9) {
        HoverGridLayoutManager hoverGridLayoutManager = this.f38105b;
        int size = hoverGridLayoutManager.f19167b.size();
        if (size > 0) {
            for (int iK = HoverGridLayoutManager.k(hoverGridLayoutManager, i7); iK != -1 && iK < size; iK++) {
                ArrayList arrayList = hoverGridLayoutManager.f19167b;
                arrayList.set(iK, Integer.valueOf(((Integer) arrayList.get(iK)).intValue() + i9));
            }
        }
        for (int i10 = i7; i10 < i7 + i9; i10++) {
            hoverGridLayoutManager.f19166a.m(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeMoved(int i7, int i9, int i10) {
        HoverGridLayoutManager hoverGridLayoutManager = this.f38105b;
        int size = hoverGridLayoutManager.f19167b.size();
        if (size > 0) {
            if (i7 < i9) {
                for (int iK = HoverGridLayoutManager.k(hoverGridLayoutManager, i7); iK != -1 && iK < size; iK++) {
                    int iIntValue = ((Integer) hoverGridLayoutManager.f19167b.get(iK)).intValue();
                    if (iIntValue >= i7 && iIntValue < i7 + i10) {
                        hoverGridLayoutManager.f19167b.set(iK, Integer.valueOf(iIntValue - (i9 - i7)));
                        a(iK);
                    } else {
                        if (iIntValue < i7 + i10 || iIntValue > i9) {
                            return;
                        }
                        hoverGridLayoutManager.f19167b.set(iK, Integer.valueOf(iIntValue - i10));
                        a(iK);
                    }
                }
                return;
            }
            for (int iK2 = HoverGridLayoutManager.k(hoverGridLayoutManager, i9); iK2 != -1 && iK2 < size; iK2++) {
                int iIntValue2 = ((Integer) hoverGridLayoutManager.f19167b.get(iK2)).intValue();
                if (iIntValue2 >= i7 && iIntValue2 < i7 + i10) {
                    hoverGridLayoutManager.f19167b.set(iK2, Integer.valueOf((i9 - i7) + iIntValue2));
                    a(iK2);
                } else {
                    if (iIntValue2 < i9 || iIntValue2 > i7) {
                        return;
                    }
                    hoverGridLayoutManager.f19167b.set(iK2, Integer.valueOf(iIntValue2 + i10));
                    a(iK2);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeRemoved(int i7, int i9) {
        HoverGridLayoutManager hoverGridLayoutManager = this.f38105b;
        int size = hoverGridLayoutManager.f19167b.size();
        if (size > 0) {
            int i10 = i7 + i9;
            for (int i11 = i10 - 1; i11 >= i7; i11--) {
                int iN = hoverGridLayoutManager.n(i11);
                if (iN != -1) {
                    hoverGridLayoutManager.f19167b.remove(iN);
                    size--;
                }
            }
            if (hoverGridLayoutManager.f19169d != null && !hoverGridLayoutManager.f19167b.contains(Integer.valueOf(hoverGridLayoutManager.f19170e))) {
                hoverGridLayoutManager.q(null);
            }
            for (int iK = HoverGridLayoutManager.k(hoverGridLayoutManager, i10); iK != -1 && iK < size; iK++) {
                ArrayList arrayList = hoverGridLayoutManager.f19167b;
                arrayList.set(iK, Integer.valueOf(((Integer) arrayList.get(iK)).intValue() - i9));
            }
        }
    }
}
