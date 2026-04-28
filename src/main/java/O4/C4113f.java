package o4;

import E4.C0404b;
import J9.A;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b4.O0;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.example.shortsky.model.HelpTitleModel;
import com.example.shortsky.model.InvitationRecordItemModel;
import com.example.shortsky.model.InviteRuleModel;
import com.example.shortsky.model.PointInfoItemModel;
import com.example.shortsky.model.PointRaceRankModel;
import com.example.shortsky.model.PointRuleModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.help.HelpCenterActivity;
import com.example.shortsky.modules.point.PointInfoActivity;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.example.shortsky.modules.point.PointRuleActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.formal.shortsky.R;
import com.hjq.toast.Toaster;
import h0.AbstractC3574m;
import i4.C3670a;
import i4.C3674e;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n4.C4019d;
import n7.C4039a;
import n7.C4040b;
import n7.C4041c;
import ob.z0;
import q4.C4268e;
import q4.s;
import v4.C4524d;
import w4.C4558a;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: o4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4113f implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35442a;

    public /* synthetic */ C4113f(int i7) {
        this.f35442a = i7;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException {
        O0 o02;
        O0 o03;
        int i7 = 27;
        int i9 = 26;
        A a3 = A.f4453a;
        switch (this.f35442a) {
            case 0:
                r3.b onCreate = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i10 = HelpCenterActivity.f19326d;
                Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
                AbstractC3574m abstractC3574m = onCreate.f36881w;
                if (abstractC3574m == null) {
                    try {
                        o02 = null;
                        try {
                            Object objInvoke = O0.class.getMethod("B", View.class).invoke(null, onCreate.itemView);
                            if (!(objInvoke instanceof O0)) {
                                objInvoke = null;
                            }
                            O0 o04 = (O0) objInvoke;
                            onCreate.f36881w = o04;
                            o03 = o04;
                        } catch (InvocationTargetException unused) {
                            o03 = o02;
                        }
                    } catch (InvocationTargetException unused2) {
                        o02 = null;
                    }
                } else {
                    o03 = (O0) (!(abstractC3574m instanceof O0) ? null : abstractC3574m);
                }
                if (o03 != null) {
                    RecyclerView contentRv = o03.f10894r;
                    Intrinsics.checkNotNullExpressionValue(contentRv, "contentRv");
                    fc.a.v(contentRv, 11);
                    fc.a.m(contentRv, new C3670a(i9));
                    fc.a.C(contentRv, new B4.d(i7));
                }
                break;
            case 1:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).intValue();
                int i11 = HelpCenterActivity.f19326d;
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                HelpTitleModel helpTitleModel = (HelpTitleModel) onClick.r();
                helpTitleModel.setChecked(!helpTitleModel.getChecked());
                helpTitleModel.notifyChange();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                HttpTransaction httpTransaction = (HttpTransaction) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (httpTransaction != null) {
                }
                break;
            case 6:
                break;
            case 7:
                r3.d dVar = (r3.d) obj;
                if (!Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", InvitationRecordItemModel.class)) {
                    dVar.f36897r.put(Reflection.typeOf(InvitationRecordItemModel.class), new C3674e(2, 29));
                } else {
                    dVar.f36898s.put(Reflection.typeOf(InvitationRecordItemModel.class), new C3674e(2, 28));
                }
                break;
            case 8:
                r3.d dVar2 = (r3.d) obj;
                if (!Z1.a.z(dVar2, "$this$setup", (RecyclerView) obj2, "it", InvitationRecordItemModel.class)) {
                    dVar2.f36897r.put(Reflection.typeOf(InvitationRecordItemModel.class), new C4268e(2, 1));
                } else {
                    dVar2.f36898s.put(Reflection.typeOf(InvitationRecordItemModel.class), new C4268e(2, 0));
                }
                break;
            case 9:
                r3.d dVar3 = (r3.d) obj;
                C4039a c4039a = q4.m.f36293I;
                if (!Z1.a.z(dVar3, "$this$setup", (RecyclerView) obj2, "it", InviteRuleModel.class)) {
                    dVar3.f36897r.put(Reflection.typeOf(InviteRuleModel.class), new C4268e(2, 3));
                } else {
                    dVar3.f36898s.put(Reflection.typeOf(InviteRuleModel.class), new C4268e(2, 2));
                }
                break;
            case 10:
                r3.d dVar4 = (r3.d) obj;
                C4040b c4040b = s.f36305I;
                if (!Z1.a.z(dVar4, "$this$setup", (RecyclerView) obj2, "it", InviteRuleModel.class)) {
                    dVar4.f36897r.put(Reflection.typeOf(InviteRuleModel.class), new C4268e(2, 5));
                } else {
                    dVar4.f36898s.put(Reflection.typeOf(InviteRuleModel.class), new C4268e(2, 4));
                }
                break;
            case 11:
                break;
            case 12:
                N9.g gVar = (N9.g) obj2;
                if (gVar instanceof z0) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    int iIntValue = num != null ? num.intValue() : 1;
                    if (iIntValue != 0) {
                    }
                }
                break;
            case 13:
                z0 z0Var = (z0) obj;
                N9.g gVar2 = (N9.g) obj2;
                if (z0Var == null) {
                    break;
                }
                break;
            case 14:
                break;
            case 15:
                View onLoading = (View) obj;
                Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
                View viewFindViewById = onLoading.findViewById(R.id.fl);
                if (viewFindViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    layoutParams.height = AbstractC4667b.p(300);
                    viewFindViewById.setLayoutParams(layoutParams);
                }
                break;
            case 16:
                View onLoading2 = (View) obj;
                Intrinsics.checkNotNullParameter(onLoading2, "$this$onLoading");
                View viewFindViewById2 = onLoading2.findViewById(R.id.fl);
                if (viewFindViewById2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
                    }
                    layoutParams2.height = AbstractC4667b.p(200);
                    viewFindViewById2.setLayoutParams(layoutParams2);
                }
                break;
            case 17:
                r3.b onClick2 = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(onClick2, "$this$onClick");
                C0404b.k(onClick2.f36878t);
                break;
            case 18:
                View onEmpty = (View) obj;
                Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
                ((TextView) onEmpty.findViewById(R.id.tips)).setText(com.example.shortsky.common.language.e.a("default_content"));
                TextView textView = (TextView) onEmpty.findViewById(R.id.goLook);
                if (textView != null) {
                    textView.setText(com.example.shortsky.common.language.e.a("watch_go"));
                    fc.a.A(textView, new C4524d(3));
                }
                break;
            case 19:
                View onEmpty2 = (View) obj;
                Intrinsics.checkNotNullParameter(onEmpty2, "$this$onEmpty");
                ((TextView) onEmpty2.findViewById(R.id.tips)).setText(com.example.shortsky.common.language.e.a("default_content"));
                TextView textView2 = (TextView) onEmpty2.findViewById(R.id.goLook);
                if (textView2 != null) {
                    textView2.setText(com.example.shortsky.common.language.e.a("watch_go"));
                    fc.a.A(textView2, new C4524d(5));
                }
                break;
            case 20:
                r3.b onClick3 = (r3.b) obj;
                ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(onClick3, "$this$onClick");
                VideoModel videoModel = (VideoModel) onClick3.r();
                if (videoModel.isCollected()) {
                    videoModel.saveToCollect(false);
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("list_remove_tips"));
                } else {
                    videoModel.saveToCollect(true);
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("list_add_tips"));
                }
                videoModel.notifyChange();
                break;
            case 21:
                r3.d dVar5 = (r3.d) obj;
                C4558a c4558a = PointInfoActivity.f19353e;
                if (!Z1.a.z(dVar5, "$this$setup", (RecyclerView) obj2, "it", PointInfoItemModel.class)) {
                    dVar5.f36897r.put(Reflection.typeOf(PointInfoItemModel.class), new C4268e(2, 25));
                } else {
                    dVar5.f36898s.put(Reflection.typeOf(PointInfoItemModel.class), new C4268e(2, 24));
                }
                break;
            case 22:
                r3.d dVar6 = (r3.d) obj;
                int i12 = PointRaceActivity.f19356e;
                if (!Z1.a.z(dVar6, "$this$setup", (RecyclerView) obj2, "it", PointRaceRankModel.class)) {
                    dVar6.f36897r.put(Reflection.typeOf(PointRaceRankModel.class), new C4268e(2, 27));
                } else {
                    dVar6.f36898s.put(Reflection.typeOf(PointRaceRankModel.class), new C4268e(2, 26));
                }
                break;
            case 23:
                r3.d dVar7 = (r3.d) obj;
                C4041c c4041c = PointRuleActivity.f19358f;
                if (!Z1.a.z(dVar7, "$this$setup", (RecyclerView) obj2, "it", PointRuleModel.class)) {
                    dVar7.f36897r.put(Reflection.typeOf(PointRuleModel.class), new w4.m(2, 1));
                } else {
                    dVar7.f36898s.put(Reflection.typeOf(PointRuleModel.class), new w4.m(2, 0));
                }
                break;
            case 24:
                y3.f subscribe = (y3.f) obj;
                ((Long) obj2).longValue();
                C4019d c4019d = PointTaskActivity.f19362g;
                Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
                break;
            default:
                y3.f subscribe2 = (y3.f) obj;
                ((Long) obj2).longValue();
                Intrinsics.checkNotNullParameter(subscribe2, "$this$subscribe");
                break;
        }
        return a3;
    }
}
