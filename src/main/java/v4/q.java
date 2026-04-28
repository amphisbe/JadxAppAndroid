package v4;

import K9.AbstractC0528l;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.r3;
import com.example.shortsky.model.AdItemModel;
import com.example.shortsky.model.CollectAddModel;
import com.example.shortsky.model.CollectRecommendModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import o4.C4113f;
import q4.C4268e;
import qb.C4292b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f38165b;

    public /* synthetic */ q(x xVar, int i7) {
        this.f38164a = i7;
        this.f38165b = xVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException {
        int i7 = 1;
        int i9 = 0;
        J9.A a3 = J9.A.f4453a;
        int i10 = 2;
        x this$0 = this.f38165b;
        switch (this.f38164a) {
            case 0:
                r3.b onCreate = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
                AbstractC3574m abstractC3574m = onCreate.f36881w;
                r3 r3Var = null;
                if (abstractC3574m == null) {
                    try {
                        Object objInvoke = r3.class.getMethod("B", View.class).invoke(null, onCreate.itemView);
                        if (!(objInvoke instanceof r3)) {
                            objInvoke = null;
                        }
                        r3 r3Var2 = (r3) objInvoke;
                        onCreate.f36881w = r3Var2;
                        r3Var = r3Var2;
                    } catch (InvocationTargetException unused) {
                    }
                } else {
                    if (!(abstractC3574m instanceof r3)) {
                        abstractC3574m = null;
                    }
                    r3Var = (r3) abstractC3574m;
                }
                if (r3Var != null) {
                    RecyclerView recommendRv = r3Var.f11532r;
                    Intrinsics.checkNotNullExpressionValue(recommendRv, "recommendRv");
                    fc.a.s(recommendRv, 3, 14);
                    fc.a.m(recommendRv, new C4524d(i10));
                    fc.a.C(recommendRv, new q(this$0, i7));
                }
                break;
            case 1:
                r3.d dVar = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", VideoModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(VideoModel.class), new C4268e(2, 20));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(VideoModel.class), new C4268e(2, 21));
                }
                dVar.o(new int[]{R.id.item}, new q(this$0, i10));
                break;
            case 2:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                Z5.e eVar = DramaPlayActivity.f19263w;
                Context contextRequireContext = this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Z5.e.z(eVar, contextRequireContext, ((VideoModel) onClick.r()).getId(), 0, false, 0, 28);
                break;
            default:
                r3.d dVar2 = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar2, "$this$setup", (RecyclerView) obj2, "it", VideoModel.class)) {
                    dVar2.f36898s.put(Reflection.typeOf(VideoModel.class), new C4268e(2, 12));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(VideoModel.class), new C4268e(2, 13));
                }
                if (Modifier.isInterface(CollectAddModel.class.getModifiers())) {
                    dVar2.f36898s.put(Reflection.typeOf(CollectAddModel.class), new C4268e(2, 14));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(CollectAddModel.class), new C4268e(2, 15));
                }
                if (Modifier.isInterface(AdItemModel.class.getModifiers())) {
                    dVar2.f36898s.put(Reflection.typeOf(AdItemModel.class), new C4268e(2, 16));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(AdItemModel.class), new C4268e(2, 17));
                }
                if (Modifier.isInterface(CollectRecommendModel.class.getModifiers())) {
                    dVar2.f36898s.put(Reflection.typeOf(CollectRecommendModel.class), new C4268e(2, 18));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(CollectRecommendModel.class), new C4268e(2, 19));
                }
                int[] checkableItemType = {R.layout.video_collect_item};
                dVar2.getClass();
                Intrinsics.checkNotNullParameter(checkableItemType, "checkableItemType");
                dVar2.f36887C = AbstractC0528l.G0(checkableItemType);
                q block = new q(this$0, i9);
                Intrinsics.checkNotNullParameter(block, "block");
                dVar2.f36891l = block;
                r block2 = new r(this$0, i9);
                Intrinsics.checkNotNullParameter(block2, "block");
                dVar2.f36892m = block2;
                dVar2.o(new int[]{R.id.add}, new C4113f(17));
                dVar2.n(R.id.videoItem, new A4.h(dVar2, this$0, 9));
                C4292b block3 = new C4292b(1, dVar2, this$0);
                Intrinsics.checkNotNullParameter(block3, "block");
                dVar2.f36894o = block3;
                A4.g block4 = new A4.g(dVar2, 7);
                Intrinsics.checkNotNullParameter(block4, "block");
                dVar2.f36895p = block4;
                break;
        }
        return a3;
    }
}
