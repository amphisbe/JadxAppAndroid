package B4;

import E4.C0420s;
import E4.C0421t;
import E4.J;
import E4.b0;
import J9.A;
import K9.p;
import K9.q;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0851C;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.model.ClassifyTabModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RightFloatItemModel;
import com.example.shortsky.modules.classify.ClassifyActivity;
import com.example.shortsky.modules.test.TestActivity;
import d.AbstractActivityC3295p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import y4.B;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f489d;

    public /* synthetic */ c(int i7, Object obj, Object obj2, Object obj3) {
        this.f486a = i7;
        this.f487b = obj;
        this.f488c = obj2;
        this.f489d = obj3;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        boolean z3 = false;
        byte b8 = 0;
        int i7 = 1;
        A a3 = A.f4453a;
        Object obj2 = this.f489d;
        Object obj3 = this.f488c;
        Object obj4 = this.f487b;
        switch (this.f486a) {
            case 0:
                int i9 = TestActivity.f19376e;
                TestActivity this$0 = (TestActivity) obj4;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String name = (String) obj3;
                Intrinsics.checkNotNullParameter(name, "$name");
                String module = (String) obj2;
                Intrinsics.checkNotNullParameter(module, "$module");
                Intrinsics.checkNotNullParameter((Throwable) obj, "it");
                this$0.u(name + "-" + module + "列表上报失败");
                return a3;
            case 1:
                x4.m dialog = (x4.m) obj;
                AbstractActivityC3295p activity = (AbstractActivityC3295p) obj4;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                JinbiInfoData jinbiInfo = (JinbiInfoData) obj3;
                Intrinsics.checkNotNullParameter(jinbiInfo, "$jinbiInfo");
                W9.a onDone = (W9.a) obj2;
                Intrinsics.checkNotNullParameter(onDone, "$onDone");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                D4.d onAdCloseAndDone = new D4.d(1, dialog, activity, jinbiInfo, onDone);
                J onInfoDone = new J(activity, jinbiInfo, dialog, onDone, null);
                C0420s onDefault = new C0420s(i7, onDone, dialog);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(jinbiInfo, "jinbiInfo");
                Intrinsics.checkNotNullParameter(onAdCloseAndDone, "onAdCloseAndDone");
                Intrinsics.checkNotNullParameter(onInfoDone, "onInfoDone");
                Intrinsics.checkNotNullParameter(onDefault, "onDefault");
                jinbiInfo.callback(new C0420s(b8 == true ? 1 : 0, onAdCloseAndDone, activity), new C0421t(jinbiInfo, activity, onInfoDone), new C4.i(onDefault, i7));
                return a3;
            case 2:
                List it = (List) obj;
                int i10 = ClassifyActivity.f19256f;
                ClassifyActivity this$02 = (ClassifyActivity) obj4;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                ClassifyTabModel moreModel = (ClassifyTabModel) obj3;
                Intrinsics.checkNotNullParameter(moreModel, "$moreModel");
                ArrayList ids = (ArrayList) obj2;
                Intrinsics.checkNotNullParameter(ids, "$ids");
                Intrinsics.checkNotNullParameter(it, "it");
                this$02.f19258e = it;
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : it) {
                    if (((ClassifyTabModel) obj5).getChecked()) {
                        arrayList.add(obj5);
                    }
                }
                ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Long.valueOf(((ClassifyTabModel) it2.next()).getId()));
                }
                RecyclerView tabRv = ((AbstractC0851C) this$02.j()).f10613t;
                Intrinsics.checkNotNullExpressionValue(tabRv, "tabRv");
                r3.d dVarN = fc.a.n(tabRv);
                ArrayList arrayList3 = dVarN.f36885A;
                if (arrayList3 != null) {
                    ArrayList arrayList4 = new ArrayList(q.k0(arrayList3, 10));
                    for (Object obj6 : arrayList3) {
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.example.shortsky.model.ClassifyTabModel");
                        arrayList4.add((ClassifyTabModel) obj6);
                    }
                    int i11 = 0;
                    for (Object obj7 : arrayList4) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            p.j0();
                            throw null;
                        }
                        dVarN.p(i11, arrayList2.contains(Long.valueOf(((ClassifyTabModel) obj7).getId())));
                        i11 = i12;
                    }
                }
                Iterator it3 = this$02.f19258e.iterator();
                while (it3.hasNext()) {
                    if (!ids.contains(Long.valueOf(((ClassifyTabModel) it3.next()).getId()))) {
                        z3 = true;
                    }
                }
                moreModel.setChecked(z3);
                moreModel.notifyChange();
                ((AbstractC0851C) this$02.j()).f10611r.n();
                return a3;
            case 3:
                RightFloatItemModel model = (RightFloatItemModel) obj4;
                Intrinsics.checkNotNullParameter(model, "$model");
                Context context = (Context) obj2;
                Intrinsics.checkNotNullParameter(context, "$context");
                String position = (String) obj3;
                Intrinsics.checkNotNullParameter(position, "$position");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                if (model.getNeedLogin()) {
                    b0.p(new C0421t(i7, context, model, position));
                } else {
                    t4.h hVar = t4.h.f37449a;
                    t4.h.c(context, model, position);
                }
                return a3;
            default:
                t8.f it4 = (t8.f) obj;
                B this$03 = (B) obj4;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                N activity2 = (N) obj3;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                RewardTaskModel model2 = (RewardTaskModel) obj2;
                Intrinsics.checkNotNullParameter(model2, "$model");
                Intrinsics.checkNotNullParameter(it4, "it");
                it4.c();
                this$03.d(activity2, model2);
                return a3;
        }
    }

    public /* synthetic */ c(Context context, RightFloatItemModel rightFloatItemModel, String str) {
        this.f486a = 3;
        this.f487b = rightFloatItemModel;
        this.f489d = context;
        this.f488c = str;
    }
}
