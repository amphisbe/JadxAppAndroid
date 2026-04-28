package D4;

import J9.A;
import W9.p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import androidx.view.MutableLiveData;
import b4.z3;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.WithdrawItemModel;
import com.example.shortsky.model.WithdrawTypeModel;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import com.formal.shortsky.R;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1426b;

    public /* synthetic */ a(WithdrawActivity withdrawActivity, int i7) {
        this.f1425a = i7;
        this.f1426b = withdrawActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        int i7 = 3;
        final int i9 = 1;
        A a3 = A.f4453a;
        final WithdrawActivity this$0 = this.f1426b;
        switch (this.f1425a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                int i10 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new e(this$0, null), 3);
                break;
            case 1:
                final r3.d setup = (r3.d) obj;
                RecyclerView it = (RecyclerView) obj2;
                int i11 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(setup, "$this$setup");
                Intrinsics.checkNotNullParameter(it, "it");
                setup.r(true);
                if (Modifier.isInterface(WithdrawItemModel.class.getModifiers())) {
                    setup.f36898s.put(Reflection.typeOf(WithdrawItemModel.class), new A4.k(2, 10));
                } else {
                    setup.f36897r.put(Reflection.typeOf(WithdrawItemModel.class), new A4.k(2, 11));
                }
                A4.g block = new A4.g(setup, i7);
                Intrinsics.checkNotNullParameter(block, "block");
                setup.f36894o = block;
                final int i12 = 0;
                setup.o(new int[]{R.id.item}, new p() { // from class: D4.b
                    @Override // W9.p
                    public final Object invoke(Object obj3, Object obj4) {
                        A a7 = A.f4453a;
                        WithdrawActivity this$02 = this$0;
                        r3.d this_setup = setup;
                        int i13 = i12;
                        r3.b onClick = (r3.b) obj3;
                        ((Integer) obj4).getClass();
                        int i14 = WithdrawActivity.f19380f;
                        switch (i13) {
                            case 0:
                                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                this_setup.p(onClick.q(), true);
                                List<WithdrawTypeModel> typeList = ((WithdrawItemModel) onClick.r()).getTypeList();
                                this$02.l().f1459d.setValue(typeList);
                                MutableLiveData mutableLiveData = this$02.l().f1460e;
                                for (Object obj5 : typeList) {
                                    if (((WithdrawTypeModel) obj5).getIsSelected()) {
                                        mutableLiveData.setValue(obj5);
                                        ((z3) this$02.j()).f11740x.setSelected(true);
                                        return a7;
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            default:
                                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                ArrayList arrayList = this_setup.f36885A;
                                if (arrayList != null) {
                                    for (Object obj6 : arrayList) {
                                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.example.shortsky.model.WithdrawTypeModel");
                                        ((WithdrawTypeModel) obj6).setSelected(false);
                                    }
                                }
                                WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) onClick.r();
                                withdrawTypeModel.setSelected(true);
                                this$02.l().f1460e.setValue(withdrawTypeModel);
                                this$02.l().f1461f.setValue(Boolean.FALSE);
                                return a7;
                        }
                    }
                });
                break;
            default:
                final r3.d dVar = (r3.d) obj;
                int i13 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", WithdrawTypeModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(WithdrawTypeModel.class), new A4.k(2, 8));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(WithdrawTypeModel.class), new A4.k(2, 9));
                }
                dVar.o(new int[]{R.id.item}, new p() { // from class: D4.b
                    @Override // W9.p
                    public final Object invoke(Object obj3, Object obj4) {
                        A a7 = A.f4453a;
                        WithdrawActivity this$02 = this$0;
                        r3.d this_setup = dVar;
                        int i132 = i9;
                        r3.b onClick = (r3.b) obj3;
                        ((Integer) obj4).getClass();
                        int i14 = WithdrawActivity.f19380f;
                        switch (i132) {
                            case 0:
                                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                this_setup.p(onClick.q(), true);
                                List<WithdrawTypeModel> typeList = ((WithdrawItemModel) onClick.r()).getTypeList();
                                this$02.l().f1459d.setValue(typeList);
                                MutableLiveData mutableLiveData = this$02.l().f1460e;
                                for (Object obj5 : typeList) {
                                    if (((WithdrawTypeModel) obj5).getIsSelected()) {
                                        mutableLiveData.setValue(obj5);
                                        ((z3) this$02.j()).f11740x.setSelected(true);
                                        return a7;
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            default:
                                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                                ArrayList arrayList = this_setup.f36885A;
                                if (arrayList != null) {
                                    for (Object obj6 : arrayList) {
                                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.example.shortsky.model.WithdrawTypeModel");
                                        ((WithdrawTypeModel) obj6).setSelected(false);
                                    }
                                }
                                WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) onClick.r();
                                withdrawTypeModel.setSelected(true);
                                this$02.l().f1460e.setValue(withdrawTypeModel);
                                this$02.l().f1461f.setValue(Boolean.FALSE);
                                return a7;
                        }
                    }
                });
                break;
        }
        return a3;
    }
}
