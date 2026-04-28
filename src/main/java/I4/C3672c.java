package i4;

import A4.k;
import J9.A;
import W9.p;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0909k;
import b4.AbstractC0921n;
import com.example.shortsky.model.SectionIndexModel;
import com.example.shortsky.model.SectionModel;
import com.example.shortsky.model.SectionPageModel;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3672c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3675f f33213b;

    public /* synthetic */ C3672c(C3675f c3675f, int i7) {
        this.f33212a = i7;
        this.f33213b = c3675f;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException {
        A a3 = A.f4453a;
        final int i7 = 0;
        final C3675f this$0 = this.f33213b;
        final int i9 = 1;
        switch (this.f33212a) {
            case 0:
                final r3.d setup = (r3.d) obj;
                RecyclerView it = (RecyclerView) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(setup, "$this$setup");
                Intrinsics.checkNotNullParameter(it, "it");
                setup.r(true);
                if (Modifier.isInterface(SectionIndexModel.class.getModifiers())) {
                    setup.f36898s.put(Reflection.typeOf(SectionIndexModel.class), new k(2, 28));
                } else {
                    setup.f36897r.put(Reflection.typeOf(SectionIndexModel.class), new k(2, 29));
                }
                setup.o(new int[]{R.id.indexFl}, new p() { // from class: i4.b
                    @Override // W9.p
                    public final Object invoke(Object obj3, Object obj4) {
                        r3.b onClick = (r3.b) obj3;
                        Integer num = (Integer) obj4;
                        switch (i9) {
                            case 0:
                                num.intValue();
                                r3.d this_setup = setup;
                                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                                C3675f this$02 = this$0;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                this_setup.p(onClick.q(), true);
                                ((AbstractC0909k) this$02.getBinding()).f11372s.smoothScrollToPosition(onClick.q());
                                break;
                            default:
                                num.getClass();
                                r3.d this_setup2 = setup;
                                Intrinsics.checkNotNullParameter(this_setup2, "$this_setup");
                                C3675f this$03 = this$0;
                                Intrinsics.checkNotNullParameter(this$03, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                SectionIndexModel sectionIndexModel = (SectionIndexModel) onClick.r();
                                this_setup2.p(onClick.getLayoutPosition(), true);
                                this$03.f33217A.invoke(Integer.valueOf(sectionIndexModel.getIndex()));
                                this$03.c();
                                break;
                        }
                        return A.f4453a;
                    }
                });
                break;
            case 1:
                final r3.d setup2 = (r3.d) obj;
                RecyclerView it2 = (RecyclerView) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(setup2, "$this$setup");
                Intrinsics.checkNotNullParameter(it2, "it");
                setup2.r(true);
                if (Modifier.isInterface(SectionModel.class.getModifiers())) {
                    setup2.f36898s.put(Reflection.typeOf(SectionModel.class), new C3674e(2, 0));
                } else {
                    setup2.f36897r.put(Reflection.typeOf(SectionModel.class), new C3674e(2, 1));
                }
                A4.g block = new A4.g(setup2, 6);
                Intrinsics.checkNotNullParameter(block, "block");
                setup2.f36894o = block;
                setup2.o(new int[]{R.id.sectionText}, new p() { // from class: i4.b
                    @Override // W9.p
                    public final Object invoke(Object obj3, Object obj4) {
                        r3.b onClick = (r3.b) obj3;
                        Integer num = (Integer) obj4;
                        switch (i7) {
                            case 0:
                                num.intValue();
                                r3.d this_setup = setup2;
                                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                                C3675f this$02 = this$0;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                this_setup.p(onClick.q(), true);
                                ((AbstractC0909k) this$02.getBinding()).f11372s.smoothScrollToPosition(onClick.q());
                                break;
                            default:
                                num.getClass();
                                r3.d this_setup2 = setup2;
                                Intrinsics.checkNotNullParameter(this_setup2, "$this_setup");
                                C3675f this$03 = this$0;
                                Intrinsics.checkNotNullParameter(this$03, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                SectionIndexModel sectionIndexModel = (SectionIndexModel) onClick.r();
                                this_setup2.p(onClick.getLayoutPosition(), true);
                                this$03.f33217A.invoke(Integer.valueOf(sectionIndexModel.getIndex()));
                                this$03.c();
                                break;
                        }
                        return A.f4453a;
                    }
                });
                break;
            case 2:
                r3.d dVar = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", SectionPageModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(SectionPageModel.class), new k(2, 26));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(SectionPageModel.class), new k(2, 27));
                }
                C3672c block2 = new C3672c(this$0, 3);
                dVar.getClass();
                Intrinsics.checkNotNullParameter(block2, "block");
                dVar.f36891l = block2;
                C3670a block3 = new C3670a(i7);
                Intrinsics.checkNotNullParameter(block3, "block");
                dVar.f36892m = block3;
                break;
            default:
                r3.b onCreate = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
                AbstractC3574m abstractC3574m = onCreate.f36881w;
                AbstractC0921n abstractC0921n = null;
                if (abstractC3574m == null) {
                    try {
                        Object objInvoke = AbstractC0921n.class.getMethod("B", View.class).invoke(null, onCreate.itemView);
                        if (!(objInvoke instanceof AbstractC0921n)) {
                            objInvoke = null;
                        }
                        AbstractC0921n abstractC0921n2 = (AbstractC0921n) objInvoke;
                        onCreate.f36881w = abstractC0921n2;
                        abstractC0921n = abstractC0921n2;
                    } catch (InvocationTargetException unused) {
                    }
                } else {
                    if (!(abstractC3574m instanceof AbstractC0921n)) {
                        abstractC3574m = null;
                    }
                    abstractC0921n = (AbstractC0921n) abstractC3574m;
                }
                if (abstractC0921n != null) {
                    RecyclerView pageRv = abstractC0921n.f11423r;
                    Intrinsics.checkNotNullExpressionValue(pageRv, "pageRv");
                    fc.a.s(pageRv, 6, 6);
                    fc.a.m(pageRv, new C3670a(i9));
                    fc.a.C(pageRv, new C3672c(this$0, i7));
                }
                break;
        }
        return a3;
    }
}
