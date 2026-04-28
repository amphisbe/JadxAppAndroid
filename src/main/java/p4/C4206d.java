package p4;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.X0;
import com.example.shortsky.model.HomeListTitleModel;
import com.example.shortsky.model.HomeStyle1Model;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import i4.C3674e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.X;

/* JADX INFO: renamed from: p4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4206d implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f35981b;

    public /* synthetic */ C4206d(m mVar, int i7) {
        this.f35980a = i7;
        this.f35981b = mVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException {
        int i7 = 3;
        int i9 = 0;
        int i10 = 2;
        J9.A a3 = J9.A.f4453a;
        m this$0 = this.f35981b;
        switch (this.f35980a) {
            case 0:
                r3.b onCreate = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
                AbstractC3574m abstractC3574m = onCreate.f36881w;
                X0 x02 = null;
                if (abstractC3574m == null) {
                    try {
                        Object objInvoke = X0.class.getMethod("B", View.class).invoke(null, onCreate.itemView);
                        if (!(objInvoke instanceof X0)) {
                            objInvoke = null;
                        }
                        X0 x03 = (X0) objInvoke;
                        onCreate.f36881w = x03;
                        x02 = x03;
                    } catch (InvocationTargetException unused) {
                    }
                } else {
                    if (!(abstractC3574m instanceof X0)) {
                        abstractC3574m = null;
                    }
                    x02 = (X0) abstractC3574m;
                }
                if (x02 != null) {
                    RecyclerView rv1 = x02.f11051r;
                    rv1.setNestedScrollingEnabled(false);
                    Intrinsics.checkNotNullExpressionValue(rv1, "rv1");
                    fc.a.v(rv1, 14);
                    fc.a.C(rv1, new C4206d(this$0, i10));
                }
                break;
            case 1:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                Z5.e eVar = DramaPlayActivity.f19263w;
                Context contextRequireContext = this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Z5.e.z(eVar, contextRequireContext, ((VideoModel) onClick.r()).getId(), 0, false, 0, 28);
                break;
            case 2:
                r3.d dVar = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", VideoModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(VideoModel.class), new C3674e(2, 26));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(VideoModel.class), new C3674e(2, 27));
                }
                dVar.o(new int[]{R.id.item}, new C4206d(this$0, i7));
                break;
            case 3:
                r3.b onClick2 = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick2, "$this$onClick");
                Z5.e eVar2 = DramaPlayActivity.f19263w;
                Context contextRequireContext2 = this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                Z5.e.z(eVar2, contextRequireContext2, ((VideoModel) onClick2.r()).getId(), 0, false, 0, 28);
                break;
            default:
                r3.d dVar2 = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar2, "$this$setup", (RecyclerView) obj2, "it", HomeStyle1Model.class)) {
                    dVar2.f36898s.put(Reflection.typeOf(HomeStyle1Model.class), new C3674e(2, 20));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(HomeStyle1Model.class), new C3674e(2, 21));
                }
                if (Modifier.isInterface(HomeListTitleModel.class.getModifiers())) {
                    dVar2.f36898s.put(Reflection.typeOf(HomeListTitleModel.class), new C3674e(2, 22));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(HomeListTitleModel.class), new C3674e(2, 23));
                }
                if (Modifier.isInterface(VideoModel.class.getModifiers())) {
                    dVar2.f36898s.put(Reflection.typeOf(VideoModel.class), new C3674e(2, 24));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(VideoModel.class), new C3674e(2, 25));
                }
                C4206d block = new C4206d(this$0, i9);
                dVar2.getClass();
                Intrinsics.checkNotNullParameter(block, "block");
                dVar2.f36891l = block;
                X block2 = new X(i7);
                Intrinsics.checkNotNullParameter(block2, "block");
                dVar2.f36892m = block2;
                dVar2.o(new int[]{R.id.item}, new C4206d(this$0, 1));
                break;
        }
        return a3;
    }
}
