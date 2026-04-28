package e4;

import androidx.fragment.app.Fragment;
import com.example.shortsky.model.BottomTabModel;
import com.example.shortsky.model.TopTabModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.example.shortsky.modules.main.MainActivity;
import f4.C3440F;
import java.util.List;
import p4.v;
import r6.C4350b;
import y4.u;

/* JADX INFO: renamed from: e4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3353a extends P1.j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f31412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f31413s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3353a(P3.d dVar, int i7) {
        super(dVar);
        this.f31412r = i7;
        this.f31413s = dVar;
    }

    @Override // P1.j
    public final Fragment c(int i7) {
        switch (this.f31412r) {
            case 0:
                return (Fragment) ((TopTabModel) ((CoinDetailActivity) this.f31413s).f19262e.get(i7)).getCreateFragment().invoke();
            case 1:
                return (Fragment) ((TopTabModel) ((v) this.f31413s).H.get(i7)).getCreateFragment().invoke();
            case 2:
                int size = i7 % ((List) this.f31413s).size();
                C4350b c4350b = C3440F.f31802S;
                long id = ((VideoModel) ((List) this.f31413s).get(size)).getId();
                c4350b.getClass();
                C3440F c3440f = new C3440F();
                com.bumptech.glide.d.B0(c3440f, new J9.j("shortPlayId", Long.valueOf(id)));
                return c3440f;
            case 3:
                return (Fragment) ((BottomTabModel) ((MainActivity) this.f31413s).f19348e.get(i7)).getCreateFragment().invoke();
            default:
                return (Fragment) ((TopTabModel) ((u) this.f31413s).f39390G.get(i7)).getCreateFragment().invoke();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        switch (this.f31412r) {
            case 0:
                return ((CoinDetailActivity) this.f31413s).f19262e.size();
            case 1:
                return ((v) this.f31413s).H.size();
            case 2:
                return ((List) this.f31413s).isEmpty() ? 0 : Integer.MAX_VALUE;
            case 3:
                return ((MainActivity) this.f31413s).f19348e.size();
            default:
                return ((u) this.f31413s).f39390G.size();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3353a(Fragment fragment) {
        super(fragment);
        this.f31412r = 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3353a(P3.c cVar, int i7) {
        super(cVar.getSupportFragmentManager(), cVar.getLifecycle());
        this.f31412r = i7;
        this.f31413s = cVar;
    }
}
