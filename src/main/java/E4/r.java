package E4;

import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.PromoBoxData;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import d.AbstractActivityC3295p;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import pb.C4231b;
import v4.C4520D;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2312c;

    public /* synthetic */ r(int i7, Object obj, Object obj2) {
        this.f2310a = i7;
        this.f2312c = obj;
        this.f2311b = obj2;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        J9.A a3 = J9.A.f4453a;
        Object obj2 = this.f2311b;
        Object obj3 = this.f2312c;
        switch (this.f2310a) {
            case 0:
                final t8.f dialog = (t8.f) obj;
                AbstractActivityC3295p activity = (AbstractActivityC3295p) obj3;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                final JinbiInfoData jinbiInfo = (JinbiInfoData) obj2;
                Intrinsics.checkNotNullParameter(jinbiInfo, "$jinbiInfo");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                final int i7 = 1;
                W9.a onAdCloseAndDone = new W9.a() { // from class: E4.v
                    @Override // W9.a
                    public final Object invoke() {
                        switch (i7) {
                            case 0:
                                t8.f dialog2 = dialog;
                                Intrinsics.checkNotNullParameter(dialog2, "$dialog");
                                JinbiInfoData jinbiInfo2 = jinbiInfo;
                                Intrinsics.checkNotNullParameter(jinbiInfo2, "$jinbiInfo");
                                com.facebook.appevents.g.x(dialog2, new F(dialog2, jinbiInfo2, null, 0));
                                break;
                            default:
                                t8.f dialog3 = dialog;
                                Intrinsics.checkNotNullParameter(dialog3, "$dialog");
                                JinbiInfoData jinbiInfo3 = jinbiInfo;
                                Intrinsics.checkNotNullParameter(jinbiInfo3, "$jinbiInfo");
                                com.facebook.appevents.g.x(dialog3, new F(dialog3, jinbiInfo3, null, 1));
                                break;
                        }
                        return J9.A.f4453a;
                    }
                };
                H onInfoDone = new H(dialog, jinbiInfo, null);
                C0424w onDefault = new C0424w(dialog, i7);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(jinbiInfo, "jinbiInfo");
                Intrinsics.checkNotNullParameter(onAdCloseAndDone, "onAdCloseAndDone");
                Intrinsics.checkNotNullParameter(onInfoDone, "onInfoDone");
                Intrinsics.checkNotNullParameter(onDefault, "onDefault");
                jinbiInfo.callback(new C0420s(0, onAdCloseAndDone, activity), new C0421t(jinbiInfo, activity, onInfoDone), new C4.i(onDefault, 1));
                break;
            case 1:
                final t8.f dialog2 = (t8.f) obj;
                PointRaceActivity activity2 = (PointRaceActivity) obj3;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                final JinbiInfoData jinbiInfo2 = (JinbiInfoData) obj2;
                Intrinsics.checkNotNullParameter(jinbiInfo2, "$jinbiInfo");
                Intrinsics.checkNotNullParameter(dialog2, "dialog");
                final int i9 = 0;
                W9.a onAdCloseAndDone2 = new W9.a() { // from class: E4.v
                    @Override // W9.a
                    public final Object invoke() {
                        switch (i9) {
                            case 0:
                                t8.f dialog22 = dialog2;
                                Intrinsics.checkNotNullParameter(dialog22, "$dialog");
                                JinbiInfoData jinbiInfo22 = jinbiInfo2;
                                Intrinsics.checkNotNullParameter(jinbiInfo22, "$jinbiInfo");
                                com.facebook.appevents.g.x(dialog22, new F(dialog22, jinbiInfo22, null, 0));
                                break;
                            default:
                                t8.f dialog3 = dialog2;
                                Intrinsics.checkNotNullParameter(dialog3, "$dialog");
                                JinbiInfoData jinbiInfo3 = jinbiInfo2;
                                Intrinsics.checkNotNullParameter(jinbiInfo3, "$jinbiInfo");
                                com.facebook.appevents.g.x(dialog3, new F(dialog3, jinbiInfo3, null, 1));
                                break;
                        }
                        return J9.A.f4453a;
                    }
                };
                G onInfoDone2 = new G(dialog2, jinbiInfo2, null);
                C0424w onDefault2 = new C0424w(dialog2, i9);
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(jinbiInfo2, "jinbiInfo");
                Intrinsics.checkNotNullParameter(onAdCloseAndDone2, "onAdCloseAndDone");
                Intrinsics.checkNotNullParameter(onInfoDone2, "onInfoDone");
                Intrinsics.checkNotNullParameter(onDefault2, "onDefault");
                jinbiInfo2.callback(new C0420s(i9, onAdCloseAndDone2, activity2), new C0421t(jinbiInfo2, activity2, onInfoDone2), new C4.i(onDefault2, 1));
                break;
            case 2:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                A4.h onSelectedResolution = (A4.h) obj3;
                Intrinsics.checkNotNullParameter(onSelectedResolution, "$onSelectedResolution");
                List resolutions = (List) obj2;
                Intrinsics.checkNotNullParameter(resolutions, "$resolutions");
                if (iIntValue != 0) {
                    onSelectedResolution.invoke(num, resolutions.get(iIntValue - 1));
                } else {
                    onSelectedResolution.invoke(num, null);
                }
                break;
            case 3:
                ((C4231b) obj3).f36103a.removeCallbacks((j6.b) obj2);
                break;
            case 4:
                b0 b0Var = b0.f2232a;
                b0.p(new C0420s(8, (StateLayout) obj3, (u4.j) obj2));
                break;
            case 5:
                b0 b0Var2 = b0.f2232a;
                b0.p(new C0420s(7, (u4.j) obj3, (PromoBoxData) obj2));
                break;
            case 6:
                t8.f dialog3 = (t8.f) obj;
                v4.x this$0 = (v4.x) obj3;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                r3.d this_run = (r3.d) obj2;
                Intrinsics.checkNotNullParameter(this_run, "$this_run");
                Intrinsics.checkNotNullParameter(dialog3, "dialog");
                com.facebook.appevents.g.u(this$0, new I(this_run, this$0, dialog3, (N9.d) null, 1));
                break;
            case 7:
                t8.f dialog4 = (t8.f) obj;
                C4520D this$02 = (C4520D) obj3;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                r3.d this_run2 = (r3.d) obj2;
                Intrinsics.checkNotNullParameter(this_run2, "$this_run");
                Intrinsics.checkNotNullParameter(dialog4, "dialog");
                com.facebook.appevents.g.u(this$02, new I(this_run2, this$02, dialog4, (N9.d) null, 2));
                break;
            case 8:
                break;
            case 9:
                t8.f dialog5 = (t8.f) obj;
                C4019d c4019d = PointTaskActivity.f19362g;
                PointTaskActivity this$03 = (PointTaskActivity) obj3;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                RewardTaskModel model = (RewardTaskModel) obj2;
                Intrinsics.checkNotNullParameter(model, "$model");
                Intrinsics.checkNotNullParameter(dialog5, "dialog");
                com.facebook.appevents.g.w(this$03, new A4.j(this$03, model, dialog5, null, 5));
                break;
            case 10:
                ((xb.b) obj2).getClass();
                ((xb.c) obj3).e(null);
                break;
            default:
                t8.f dialog6 = (t8.f) obj;
                y4.s this$04 = (y4.s) obj3;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                RewardTaskModel model2 = (RewardTaskModel) obj2;
                Intrinsics.checkNotNullParameter(model2, "$model");
                Intrinsics.checkNotNullParameter(dialog6, "dialog");
                com.facebook.appevents.g.u(this$04, new A4.j(this$04, model2, dialog6, null, 7));
                break;
        }
        return a3;
    }
}
