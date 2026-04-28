package i4;

import E4.C0404b;
import E4.b0;
import J9.A;
import W9.l;
import Za.O;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0906j0;
import b4.AbstractC0921n;
import b4.O0;
import c4.C1048M;
import c4.C1050O;
import c4.C1070s;
import com.example.shortsky.Config;
import com.example.shortsky.common.net.entity.AppParseException;
import com.example.shortsky.model.FeedbackDetailsModel;
import com.example.shortsky.model.HelpTitleModel;
import com.example.shortsky.model.SectionPageModel;
import com.example.shortsky.modules.giftcard.GiftCardActivity;
import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.help.FeedbackHistoryActivity;
import com.example.shortsky.modules.help.HelpCenterActivity;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import java.net.URLDecoder;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.u;
import n7.C4041c;
import ob.AbstractC4167w;
import r8.C4352a;
import t3.EnumC4439a;
import w1.AbstractC4549a;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: i4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3670a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33208a;

    public /* synthetic */ C3670a(int i7) {
        this.f33208a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) throws IllegalAccessException, InvocationTargetException {
        AbstractC0921n abstractC0921n;
        AbstractC0921n abstractC0921n2;
        AbstractC0906j0 abstractC0906j0;
        O0 o02;
        EnumC4439a enumC4439a = EnumC4439a.f37431c;
        A a3 = A.f4453a;
        switch (this.f33208a) {
            case 0:
                r3.b onBind = (r3.b) obj;
                Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
                AbstractC3574m abstractC3574m = onBind.f36881w;
                if (abstractC3574m == null) {
                    try {
                        abstractC0921n = null;
                        try {
                            Object objInvoke = AbstractC0921n.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                            if (!(objInvoke instanceof AbstractC0921n)) {
                                objInvoke = null;
                            }
                            AbstractC0921n abstractC0921n3 = (AbstractC0921n) objInvoke;
                            onBind.f36881w = abstractC0921n3;
                            abstractC0921n2 = abstractC0921n3;
                        } catch (InvocationTargetException unused) {
                            abstractC0921n2 = abstractC0921n;
                        }
                    } catch (InvocationTargetException unused2) {
                        abstractC0921n = null;
                    }
                } else {
                    abstractC0921n2 = (AbstractC0921n) (!(abstractC3574m instanceof AbstractC0921n) ? null : abstractC3574m);
                }
                if (abstractC0921n2 != null) {
                    RecyclerView pageRv = abstractC0921n2.f11423r;
                    Intrinsics.checkNotNullExpressionValue(pageRv, "pageRv");
                    fc.a.z(pageRv, ((SectionPageModel) onBind.r()).getList());
                }
                return a3;
            case 1:
                r3.g divider = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider, "$this$divider");
                divider.f36914d = AbstractC4667b.p(10);
                divider.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider.f36912b = enumC4439a;
                return a3;
            case 2:
                r3.g divider2 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider2, "$this$divider");
                divider2.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f5 = 8;
                r3.g.c(divider2, AbstractC4667b.p(f5), AbstractC4667b.p(f5), false, 24);
                divider2.b(Color.parseColor("#42FFFFFF"));
                return a3;
            case 3:
                View it = (View) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                b0.p(new C3677h(0));
                return a3;
            case 4:
                C4352a build = (C4352a) obj;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                Boolean bool = Boolean.FALSE;
                O o9 = build.f36975a;
                o9.f8951f = bool;
                Boolean bool2 = Boolean.TRUE;
                o9.f8949d = bool2;
                o9.f8950e = bool2;
                return a3;
            case 5:
                r3.g divider3 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider3, "$this$divider");
                divider3.f36914d = M4.l.B(divider3.f36911a.getResources().getDisplayMetrics().density * 10);
                divider3.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider3.f36912b = enumC4439a;
                return a3;
            case 6:
                r3.g divider4 = (r3.g) obj;
                int i7 = GiftCardActivity.f19290e;
                Intrinsics.checkNotNullParameter(divider4, "$this$divider");
                divider4.f36914d = AbstractC4667b.p(10);
                divider4.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider4.f36912b = enumC4439a;
                return a3;
            case 7:
                t8.f it2 = (t8.f) obj;
                N6.e eVar = GiftCardDetailActivity.f19292g;
                Intrinsics.checkNotNullParameter(it2, "it");
                Activity activityI = AbstractC4667b.i();
                Intrinsics.checkNotNullExpressionValue(activityI, "getTopActivity(...)");
                C0404b.m(activityI);
                return a3;
            case 8:
                Throwable it3 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                y2.g.a("报错 " + it3);
                return a3;
            case 9:
                t8.f it4 = (t8.f) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                Activity activityI2 = AbstractC4667b.i();
                Intrinsics.checkNotNullExpressionValue(activityI2, "getTopActivity(...)");
                C0404b.m(activityI2);
                return a3;
            case 10:
                Config config = Config.INSTANCE;
                if (config.getShowEvaluationCount() < 2 && !config.getAudit()) {
                    config.setShowEvaluationCount(config.getShowEvaluationCount() + 1);
                    new C1070s().q();
                }
                return a3;
            case 11:
                Throwable it5 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                y2.g.a("报错 " + it5);
                if (it5 instanceof AppParseException) {
                    if (W3.d.a(it5) == 405) {
                        new C1050O(com.example.shortsky.common.language.e.a("apply_fail_coins"), com.example.shortsky.common.language.e.a("button_coins"), new C3670a(9)).q();
                    } else {
                        new C1048M(null, W3.d.b(it5), com.example.shortsky.common.language.e.a("ok"), 0, null, null, 117).q();
                    }
                }
                return a3;
            case 12:
                r3.g divider5 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider5, "$this$divider");
                divider5.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider5.b(Color.parseColor("#454857"));
                return a3;
            case 13:
                lb.i it6 = (lb.i) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return it6.iterator();
            case 14:
                return obj;
            case 15:
                return Boolean.valueOf(obj == null);
            case 16:
                t8.f it7 = (t8.f) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return a3;
            case 17:
                t8.f it8 = (t8.f) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                return a3;
            case 18:
                String entry = (String) obj;
                Intrinsics.checkNotNullParameter(entry, "entry");
                List listD0 = u.d0(entry, new String[]{"="}, 0, 6);
                return AbstractC3879d.n((String) listD0.get(0), ": ", listD0.size() > 1 ? URLDecoder.decode((String) listD0.get(1), "UTF-8") : "");
            case 19:
                mb.e it9 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                Matcher matcher = ((mb.f) it9).f34542a;
                return Integer.valueOf(S3.b.O(matcher.start(), matcher.end()).f9126a);
            case 20:
                r3.b onBind2 = (r3.b) obj;
                C4041c c4041c = FeedbackDetailsActivity.f19322e;
                Intrinsics.checkNotNullParameter(onBind2, "$this$onBind");
                FeedbackDetailsModel feedbackDetailsModel = (FeedbackDetailsModel) onBind2.r();
                AbstractC3574m abstractC3574m2 = onBind2.f36881w;
                if (abstractC3574m2 == null) {
                    Object objInvoke2 = AbstractC0906j0.class.getMethod("B", View.class).invoke(null, onBind2.itemView);
                    if (objInvoke2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.FeedbackDetailsItemBinding");
                    }
                    abstractC0906j0 = (AbstractC0906j0) objInvoke2;
                    onBind2.f36881w = abstractC0906j0;
                } else {
                    abstractC0906j0 = (AbstractC0906j0) abstractC3574m2;
                }
                RecyclerView imgRv = abstractC0906j0.f11328r;
                Intrinsics.checkNotNullExpressionValue(imgRv, "imgRv");
                fc.a.z(imgRv, feedbackDetailsModel.getImageList());
                return a3;
            case 21:
                r3.g divider6 = (r3.g) obj;
                C4041c c4041c2 = FeedbackDetailsActivity.f19322e;
                Intrinsics.checkNotNullParameter(divider6, "$this$divider");
                divider6.f36914d = AbstractC4667b.p(12);
                return a3;
            case 22:
                return Boolean.FALSE;
            case 23:
                r3.g divider7 = (r3.g) obj;
                int i9 = FeedbackHistoryActivity.f19325d;
                Intrinsics.checkNotNullParameter(divider7, "$this$divider");
                divider7.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f10 = 16;
                r3.g.c(divider7, AbstractC4667b.p(f10), AbstractC4667b.p(f10), false, 28);
                divider7.b(Color.parseColor("#1AEBEBEB"));
                return a3;
            case 24:
                r3.g divider8 = (r3.g) obj;
                int i10 = HelpCenterActivity.f19326d;
                Intrinsics.checkNotNullParameter(divider8, "$this$divider");
                divider8.f36914d = AbstractC4667b.p(15);
                divider8.b(0);
                return a3;
            case 25:
                r3.b onBind3 = (r3.b) obj;
                int i11 = HelpCenterActivity.f19326d;
                Intrinsics.checkNotNullParameter(onBind3, "$this$onBind");
                HelpTitleModel helpTitleModel = (HelpTitleModel) onBind3.r();
                AbstractC3574m abstractC3574m3 = onBind3.f36881w;
                if (abstractC3574m3 == null) {
                    Object objInvoke3 = O0.class.getMethod("B", View.class).invoke(null, onBind3.itemView);
                    if (objInvoke3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.HelpTitleItemBinding");
                    }
                    o02 = (O0) objInvoke3;
                    onBind3.f36881w = o02;
                } else {
                    o02 = (O0) abstractC3574m3;
                }
                RecyclerView contentRv = o02.f10894r;
                Intrinsics.checkNotNullExpressionValue(contentRv, "contentRv");
                fc.a.z(contentRv, helpTitleModel.getList());
                return a3;
            case 26:
                r3.g divider9 = (r3.g) obj;
                int i12 = HelpCenterActivity.f19326d;
                Intrinsics.checkNotNullParameter(divider9, "$this$divider");
                divider9.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f11 = 16;
                r3.g.c(divider9, AbstractC4667b.p(f11), AbstractC4667b.p(f11), false, 28);
                divider9.b(Color.parseColor("#1AEBEBEB"));
                return a3;
            case 27:
                ((t8.f) obj).c();
                return a3;
            case 28:
                return (String) obj;
            default:
                N9.g gVar = (N9.g) obj;
                if (gVar instanceof AbstractC4167w) {
                    return (AbstractC4167w) gVar;
                }
                return null;
        }
    }
}
