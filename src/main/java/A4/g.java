package A4;

import J9.A;
import K9.t;
import com.example.shortsky.model.ClassifyTabModel;
import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.SectionModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.model.VipItemModel;
import com.example.shortsky.model.WithdrawItemModel;
import com.example.shortsky.modules.classify.ClassifyActivity;
import com.example.shortsky.modules.settings.LanguageActivity;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r3.d f148b;

    public /* synthetic */ g(r3.d dVar, int i7) {
        this.f147a = i7;
        this.f148b = dVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VideoModel videoModel = null;
        VideoModel videoModel2 = null;
        A a3 = A.f4453a;
        r3.d this_setup = this.f148b;
        int i7 = this.f147a;
        int iIntValue = ((Integer) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Boolean bool = (Boolean) obj3;
        switch (i7) {
            case 0:
                bool.booleanValue();
                int i9 = LanguageActivity.f19374d;
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                LanguageModel languageModel = (LanguageModel) this_setup.g(iIntValue);
                languageModel.setChecked(zBooleanValue);
                languageModel.notifyChange();
                break;
            case 1:
                bool.booleanValue();
                int i10 = BuyVipActivity.f19378d;
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                VipItemModel vipItemModel = (VipItemModel) this_setup.g(iIntValue);
                vipItemModel.setSelected(zBooleanValue);
                vipItemModel.notifyChange();
                break;
            case 2:
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                VipItemModel vipItemModel2 = (VipItemModel) this_setup.g(iIntValue);
                vipItemModel2.setSelected(zBooleanValue);
                vipItemModel2.notifyChange();
                break;
            case 3:
                bool.booleanValue();
                int i11 = WithdrawActivity.f19380f;
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                ((WithdrawItemModel) this_setup.g(iIntValue)).setSelected(zBooleanValue);
                break;
            case 4:
                bool.booleanValue();
                int i12 = ClassifyActivity.f19256f;
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                ClassifyTabModel classifyTabModel = (ClassifyTabModel) this_setup.g(iIntValue);
                classifyTabModel.setChecked(zBooleanValue);
                classifyTabModel.notifyChange();
                break;
            case 5:
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                ClassifyTabModel classifyTabModel2 = (ClassifyTabModel) this_setup.g(iIntValue);
                classifyTabModel2.setChecked(zBooleanValue);
                classifyTabModel2.notifyChange();
                break;
            case 6:
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                ((SectionModel) this_setup.g(iIntValue)).setChecked(zBooleanValue);
                break;
            case 7:
                bool.getClass();
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                if (this_setup.l(iIntValue)) {
                    Object obj4 = this_setup.f36904y.get(iIntValue);
                    videoModel = (VideoModel) (obj4 instanceof VideoModel ? obj4 : null);
                } else if (this_setup.k(iIntValue)) {
                    Object obj5 = this_setup.f36905z.get((iIntValue - this_setup.f36904y.size()) - this_setup.h());
                    videoModel = (VideoModel) (obj5 instanceof VideoModel ? obj5 : null);
                } else {
                    ArrayList arrayList = this_setup.f36885A;
                    if (arrayList != null) {
                        Object objF0 = t.F0(iIntValue - this_setup.f36904y.size(), arrayList);
                        videoModel = (VideoModel) (objF0 instanceof VideoModel ? objF0 : null);
                    }
                }
                if (videoModel != null) {
                    videoModel.setEditState(zBooleanValue);
                    videoModel.notifyChange();
                }
                break;
            default:
                bool.getClass();
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                if (this_setup.l(iIntValue)) {
                    Object obj6 = this_setup.f36904y.get(iIntValue);
                    videoModel2 = (VideoModel) (obj6 instanceof VideoModel ? obj6 : null);
                } else if (this_setup.k(iIntValue)) {
                    Object obj7 = this_setup.f36905z.get((iIntValue - this_setup.f36904y.size()) - this_setup.h());
                    videoModel2 = (VideoModel) (obj7 instanceof VideoModel ? obj7 : null);
                } else {
                    ArrayList arrayList2 = this_setup.f36885A;
                    if (arrayList2 != null) {
                        Object objF02 = t.F0(iIntValue - this_setup.f36904y.size(), arrayList2);
                        videoModel2 = (VideoModel) (objF02 instanceof VideoModel ? objF02 : null);
                    }
                }
                if (videoModel2 != null) {
                    videoModel2.setEditState(zBooleanValue);
                    videoModel2.notifyChange();
                }
                break;
        }
        return a3;
    }
}
