package z4;

import J9.A;
import W9.p;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import b4.F2;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.SearchHistoryModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.search.SearchActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;
import w4.m;

/* JADX INFO: renamed from: z4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4741a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f39906b;

    public /* synthetic */ C4741a(SearchActivity searchActivity, int i7) {
        this.f39905a = i7;
        this.f39906b = searchActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        int i7 = 3;
        SearchActivity this$0 = this.f39906b;
        A a3 = A.f4453a;
        switch (this.f39905a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                int i9 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new e(this$0, onRefresh, null), 3);
                break;
            case 1:
                r3.d dVar = (r3.d) obj;
                int i10 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", VideoModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(VideoModel.class), new m(2, 8));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(VideoModel.class), new m(2, 9));
                }
                dVar.o(new int[]{R.id.item}, new C4741a(this$0, 5));
                break;
            case 2:
                r3.d dVar2 = (r3.d) obj;
                int i11 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar2, "$this$setup", (RecyclerView) obj2, "it", VideoModel.class)) {
                    dVar2.f36898s.put(Reflection.typeOf(VideoModel.class), new m(2, 10));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(VideoModel.class), new m(2, 11));
                }
                dVar2.o(new int[]{R.id.item}, new C4741a(this$0, i7));
                break;
            case 3:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i12 = SearchActivity.f19370e;
                SearchActivity this$02 = this.f39906b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                Z5.e.z(DramaPlayActivity.f19263w, this$02, ((VideoModel) onClick.r()).getId(), 0, false, 0, 28);
                break;
            case 4:
                r3.b onClick2 = (r3.b) obj;
                ((Integer) obj2).intValue();
                int i13 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick2, "$this$onClick");
                String name = ((SearchHistoryModel) onClick2.r()).getName();
                ((F2) this$0.j()).f10706u.setText(name);
                ((F2) this$0.j()).f10706u.setSelection(name.length());
                this$0.t();
                break;
            case 5:
                r3.b onClick3 = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i14 = SearchActivity.f19370e;
                SearchActivity this$03 = this.f39906b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(onClick3, "$this$onClick");
                Z5.e.z(DramaPlayActivity.f19263w, this$03, ((VideoModel) onClick3.r()).getId(), 0, false, 0, 28);
                break;
            case 6:
                View onEmpty = (View) obj;
                int i15 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
                this$0.u(true);
                break;
            default:
                r3.d dVar3 = (r3.d) obj;
                int i16 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar3, "$this$setup", (RecyclerView) obj2, "it", SearchHistoryModel.class)) {
                    dVar3.f36898s.put(Reflection.typeOf(SearchHistoryModel.class), new m(2, 12));
                } else {
                    dVar3.f36897r.put(Reflection.typeOf(SearchHistoryModel.class), new m(2, 13));
                }
                dVar3.n(R.id.item, new C4741a(this$0, 4));
                break;
        }
        return a3;
    }
}
