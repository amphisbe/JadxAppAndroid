package A4;

import J9.A;
import K9.t;
import android.content.Context;
import android.widget.ImageView;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import b4.AbstractC0851C;
import b4.AbstractC0878d0;
import b4.W0;
import c4.C1036A;
import c4.C1037B;
import c4.C1070s;
import c4.r;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.model.ClassifyTabModel;
import com.example.shortsky.model.InviteKolSubsidiesModel;
import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RightFloatItemModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.model.VipItemModel;
import com.example.shortsky.model.WithdrawItemModel;
import com.example.shortsky.model.WithdrawModel;
import com.example.shortsky.modules.classify.ClassifyActivity;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.example.shortsky.modules.settings.LanguageActivity;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.toast.Toaster;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import d4.C3310h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import n4.C4019d;
import n7.C4040b;
import ob.AbstractC4133C;
import q4.s;
import v4.C4520D;
import v4.x;
import v4.z;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f151c;

    public /* synthetic */ h(int i7, Object obj, Object obj2) {
        this.f149a = i7;
        this.f151c = obj;
        this.f150b = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [N9.d] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        int i7 = 2;
        InviteKolSubsidiesModel inviteKolSubsidiesModel = 0;
        A a3 = A.f4453a;
        Object obj3 = this.f150b;
        Object obj4 = this.f151c;
        switch (this.f149a) {
            case 0:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i9 = LanguageActivity.f19374d;
                LanguageActivity this$0 = (LanguageActivity) obj4;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                r3.d this_setup = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                com.facebook.appevents.g.w(this$0, new j((LanguageModel) onClick.r(), this_setup, onClick, null, 0));
                break;
            case 1:
                r3.b onClick2 = (r3.b) obj;
                ((Integer) obj2).getClass();
                r3.d this_setup2 = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup2, "$this_setup");
                C4.k this$02 = (C4.k) obj4;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(onClick2, "$this$onClick");
                this_setup2.p(onClick2.q(), true);
                com.facebook.appevents.g.x(this$02, new j(this$02, (VipItemModel) onClick2.r(), onClick2, null, 1));
                break;
            case 2:
                int id = ((WithdrawItemModel) obj3).getId();
                int i10 = WithdrawActivity.f19380f;
                WithdrawActivity withdrawActivity = (WithdrawActivity) obj4;
                withdrawActivity.getClass();
                com.facebook.appevents.g.w(withdrawActivity, new D4.j(withdrawActivity, id, (WithdrawModel) obj, (t8.f) obj2, null));
                break;
            case 3:
                N9.g element = (N9.g) obj2;
                Intrinsics.checkNotNullParameter((A) obj, "<unused var>");
                Intrinsics.checkNotNullParameter(element, "element");
                Ref.IntRef intRef = (Ref.IntRef) obj3;
                int i11 = intRef.element;
                intRef.element = 1 + i11;
                ((N9.i[]) obj4)[i11] = element;
                break;
            case 4:
                r3.b onClick3 = (r3.b) obj;
                ((Integer) obj2).getClass();
                C1070s this$03 = (C1070s) obj4;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                r3.d this_setup3 = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup3, "$this_setup");
                Intrinsics.checkNotNullParameter(onClick3, "$this$onClick");
                this$03.f12121y = onClick3.q();
                ArrayList arrayList = this_setup3.f36885A;
                if (arrayList != null) {
                    for (Object obj5 : arrayList) {
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.example.shortsky.dialog.EvaluationDialog.StarModel");
                        r rVar = (r) obj5;
                        rVar.f12120b = rVar.f12119a <= this$03.f12121y;
                        rVar.notifyChange();
                    }
                }
                ShapeTextView submit = ((AbstractC0878d0) this$03.getBinding()).f11175t;
                Intrinsics.checkNotNullExpressionValue(submit, "submit");
                submit.setVisibility(0);
                break;
            case 5:
                r3.b onClick4 = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i12 = ClassifyActivity.f19256f;
                ClassifyActivity this$04 = (ClassifyActivity) obj4;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                r3.d this_setup4 = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup4, "$this_setup");
                Intrinsics.checkNotNullParameter(onClick4, "$this$onClick");
                ClassifyTabModel classifyTabModel = (ClassifyTabModel) onClick4.r();
                if (classifyTabModel.getShowMore()) {
                    classifyTabModel.setOpenMore(true);
                    classifyTabModel.notifyChange();
                    RecyclerView tabRv = ((AbstractC0851C) this$04.j()).f10613t;
                    Intrinsics.checkNotNullExpressionValue(tabRv, "tabRv");
                    ArrayList arrayList2 = fc.a.n(tabRv).f36885A;
                    Intrinsics.checkNotNull(arrayList2);
                    ArrayList arrayList3 = new ArrayList(K9.q.k0(arrayList2, 10));
                    for (Object obj6 : arrayList2) {
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.example.shortsky.model.ClassifyTabModel");
                        arrayList3.add(Long.valueOf(((ClassifyTabModel) obj6).getId()));
                    }
                    RecyclerView tabRv2 = ((AbstractC0851C) this$04.j()).f10613t;
                    Intrinsics.checkNotNullExpressionValue(tabRv2, "tabRv");
                    ArrayList arrayListQ0 = t.Q0(this$04.f19258e, fc.a.n(tabRv2).f());
                    ArrayList arrayList4 = new ArrayList(K9.q.k0(arrayListQ0, 10));
                    Iterator it = arrayListQ0.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(Long.valueOf(((ClassifyTabModel) it.next()).getId()));
                    }
                    List<ClassifyTabModel> list = this$04.f19257d;
                    ArrayList arrayList5 = new ArrayList(K9.q.k0(list, 10));
                    for (ClassifyTabModel classifyTabModel2 : list) {
                        arrayList5.add(ClassifyTabModel.copy$default(classifyTabModel2, 0L, null, arrayList4.contains(Long.valueOf(classifyTabModel2.getId())), false, false, 27, null));
                    }
                    C3310h c3310h = new C3310h(arrayList5, new B4.c(2, this$04, classifyTabModel, arrayList3));
                    a onDismiss = new a(classifyTabModel, 8);
                    Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                    S3.c.t(c3310h, null, onDismiss, 55);
                    c3310h.q();
                } else if (this_setup4.f36888D.size() < 3 || classifyTabModel.getChecked()) {
                    this_setup4.p(onClick4.getLayoutPosition(), !classifyTabModel.getChecked());
                    ((AbstractC0851C) this$04.j()).f10611r.n();
                }
                break;
            case 6:
                int iIntValue = ((Integer) obj).intValue();
                Resolution resolution = (Resolution) obj2;
                DramaPlayActivity this$05 = (DramaPlayActivity) obj4;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                PSSDK.VideoPlayInfo it2 = (PSSDK.VideoPlayInfo) obj3;
                Intrinsics.checkNotNullParameter(it2, "$it");
                this$05.f19280s = iIntValue;
                if (resolution == null) {
                    resolution = it2.currentResolution;
                }
                ShortPlayFragment shortPlayFragment = this$05.j;
                if (shortPlayFragment != null) {
                    shortPlayFragment.setResolution(resolution);
                }
                CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) this$05.f19274m.get(this$05.f19273l);
                if (updateCustomOverlay != null) {
                    Intrinsics.checkNotNullParameter(this$05, "this$0");
                    Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
                    String strA = iIntValue == 0 ? com.example.shortsky.common.language.e.a("play_auto") : resolution.toString(VideoRef.TYPE_VIDEO);
                    this$05.f19281t = strA;
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.b("quality_successful", strA));
                    Intrinsics.checkNotNull(strA);
                    updateCustomOverlay.onResolutionChanged(strA);
                }
                break;
            case 7:
                r3.b onClick5 = (r3.b) obj;
                ((Integer) obj2).getClass();
                C4040b c4040b = s.f36305I;
                s this$06 = (s) obj4;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                r3.d this_setup5 = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup5, "$this_setup");
                Intrinsics.checkNotNullParameter(onClick5, "$this$onClick");
                InviteKolSubsidiesModel inviteKolSubsidiesModel2 = (InviteKolSubsidiesModel) onClick5.r();
                if (inviteKolSubsidiesModel2.getActiveState()) {
                    N activity = this$06.getActivity();
                    if (activity != null) {
                        new C1036A(activity, inviteKolSubsidiesModel2.getIndex(), inviteKolSubsidiesModel2.getTotalCoin(), inviteKolSubsidiesModel2.getExtractCoin(), inviteKolSubsidiesModel2.getCoins(), new C4.i(this$06, 16)).q();
                    }
                } else {
                    int iQ = onClick5.q() - 1;
                    if (this_setup5.l(iQ)) {
                        Object obj7 = this_setup5.f36904y.get(iQ);
                        inviteKolSubsidiesModel = (InviteKolSubsidiesModel) (obj7 instanceof InviteKolSubsidiesModel ? obj7 : null);
                    } else if (this_setup5.k(iQ)) {
                        Object obj8 = this_setup5.f36905z.get((iQ - this_setup5.f36904y.size()) - this_setup5.h());
                        inviteKolSubsidiesModel = (InviteKolSubsidiesModel) (obj8 instanceof InviteKolSubsidiesModel ? obj8 : null);
                    } else {
                        ArrayList arrayList6 = this_setup5.f36885A;
                        if (arrayList6 != null) {
                            Object objF0 = t.F0(iQ - this_setup5.f36904y.size(), arrayList6);
                            inviteKolSubsidiesModel = (InviteKolSubsidiesModel) (objF0 instanceof InviteKolSubsidiesModel ? objF0 : null);
                        }
                    }
                    new C1037B(inviteKolSubsidiesModel2.getIndex(), this$06.o().f36324q, inviteKolSubsidiesModel2.getTotalCoin(), inviteKolSubsidiesModel2.getMoney(), inviteKolSubsidiesModel != 0 ? inviteKolSubsidiesModel.getNeedCount() : 0, inviteKolSubsidiesModel2.getNeedCount()).q();
                }
                break;
            case 8:
                W0 itemBinding = (W0) obj;
                RightFloatItemModel model = (RightFloatItemModel) obj2;
                Context context = (Context) obj4;
                Intrinsics.checkNotNullParameter(context, "$context");
                String position = (String) obj3;
                Intrinsics.checkNotNullParameter(position, "$position");
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                Intrinsics.checkNotNullParameter(model, "model");
                itemBinding.B(model);
                ImageView icon = itemBinding.f11037r;
                Intrinsics.checkNotNullExpressionValue(icon, "icon");
                fc.a.A(icon, new B4.c(context, model, position));
                break;
            case 9:
                r3.b onClick6 = (r3.b) obj;
                ((Integer) obj2).getClass();
                r3.d this_setup6 = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup6, "$this_setup");
                x this$07 = (x) obj4;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                Intrinsics.checkNotNullParameter(onClick6, "$this$onClick");
                if (this_setup6.f36886B) {
                    this_setup6.p(onClick6.getLayoutPosition(), !((VideoModel) onClick6.r()).getChecked());
                } else {
                    VideoModel videoModel = (VideoModel) onClick6.r();
                    Z5.e eVar = DramaPlayActivity.f19263w;
                    Context contextRequireContext = this$07.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    Z5.e.z(eVar, contextRequireContext, videoModel.getId(), 0, false, 0, 28);
                }
                break;
            case 10:
                r3.b onClick7 = (r3.b) obj;
                ((Integer) obj2).getClass();
                r3.d this_setup7 = (r3.d) obj3;
                Intrinsics.checkNotNullParameter(this_setup7, "$this_setup");
                C4520D this$08 = (C4520D) obj4;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                Intrinsics.checkNotNullParameter(onClick7, "$this$onClick");
                if (this_setup7.f36886B) {
                    this_setup7.p(onClick7.getLayoutPosition(), !((VideoModel) onClick7.r()).getChecked());
                } else {
                    VideoModel videoModel2 = (VideoModel) onClick7.r();
                    Z5.e.z(DramaPlayActivity.f19263w, onClick7.f36878t, videoModel2.getId(), 0, false, 0, 28);
                    AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$08), null, null, new z(this_setup7, onClick7, videoModel2, null), 3);
                }
                break;
            case 11:
                y3.f finish = (y3.f) obj;
                ((Long) obj2).getClass();
                C4019d c4019d = PointTaskActivity.f19362g;
                PointTaskActivity this$09 = (PointTaskActivity) obj4;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                RewardTaskModel model2 = (RewardTaskModel) obj3;
                Intrinsics.checkNotNullParameter(model2, "$model");
                Intrinsics.checkNotNullParameter(finish, "$this$finish");
                this$09.f19365e.remove(model2.getTid());
                com.facebook.appevents.g.w(this$09, new w4.r(this$09, model2, inviteKolSubsidiesModel, i7));
                break;
            default:
                y3.f finish2 = (y3.f) obj;
                ((Long) obj2).getClass();
                y4.s this$010 = (y4.s) obj4;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                RewardTaskModel model3 = (RewardTaskModel) obj3;
                Intrinsics.checkNotNullParameter(model3, "$model");
                Intrinsics.checkNotNullParameter(finish2, "$this$finish");
                this$010.f39379I.remove(model3.getTid());
                com.facebook.appevents.g.u(this$010, new y4.h(this$010, model3, inviteKolSubsidiesModel, i7));
                break;
        }
        return a3;
    }

    public /* synthetic */ h(r3.d dVar, LifecycleOwner lifecycleOwner, int i7) {
        this.f149a = i7;
        this.f150b = dVar;
        this.f151c = lifecycleOwner;
    }
}
