package W3;

import E4.C0405c;
import E4.b0;
import J9.A;
import W9.l;
import Za.O;
import android.graphics.Color;
import android.view.View;
import b4.M2;
import b4.O2;
import com.example.shortsky.common.view.SignView;
import com.example.shortsky.model.DayWatchModel;
import com.example.shortsky.model.PointRaceTaskModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.SignModel;
import com.example.shortsky.modules.classify.ClassifyActivity;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.layout.ShapeLinearLayout;
import f4.S;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import mb.e;
import r3.g;
import r8.C4352a;
import t3.EnumC4439a;
import t8.f;
import w1.AbstractC4549a;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8087a;

    public /* synthetic */ a(int i7) {
        this.f8087a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) throws IllegalAccessException, InvocationTargetException {
        O2 o22;
        M2 m22;
        EnumC4439a enumC4439a = EnumC4439a.f37431c;
        A a3 = A.f4453a;
        switch (this.f8087a) {
            case 0:
                Throwable it = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.FALSE;
            case 1:
                Throwable it2 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return "";
            case 2:
                g divider = (g) obj;
                int i7 = SignView.f19213c;
                Intrinsics.checkNotNullParameter(divider, "$this$divider");
                divider.f36914d = AbstractC4667b.p(11);
                divider.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider.f36912b = enumC4439a;
                return a3;
            case 3:
                r3.b onBind = (r3.b) obj;
                int i9 = SignView.f19213c;
                Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
                SignModel signModel = (SignModel) onBind.r();
                if (onBind.q() < 6) {
                    AbstractC3574m abstractC3574m = onBind.f36881w;
                    if (abstractC3574m == null) {
                        Object objInvoke = M2.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                        if (objInvoke == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.SignDialogRvItem1Binding");
                        }
                        m22 = (M2) objInvoke;
                        onBind.f36881w = m22;
                    } else {
                        m22 = (M2) abstractC3574m;
                    }
                    boolean firstNoSign = signModel.getFirstNoSign();
                    ShapeLinearLayout shapeLinearLayout = m22.f10880r;
                    if (firstNoSign) {
                        ShapeDrawableBuilder shapeDrawableBuilder = shapeLinearLayout.getShapeDrawableBuilder();
                        shapeDrawableBuilder.setStrokeColor(0);
                        shapeDrawableBuilder.setSolidColor(0);
                        shapeDrawableBuilder.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
                        shapeDrawableBuilder.setAngle(270);
                        shapeDrawableBuilder.intoBackground();
                    } else if (signModel.isSign()) {
                        ShapeDrawableBuilder shapeDrawableBuilder2 = shapeLinearLayout.getShapeDrawableBuilder();
                        shapeDrawableBuilder2.setSolidGradientColors(0, 0);
                        shapeDrawableBuilder2.setStrokeColor(Color.parseColor("#FFB99E"));
                        shapeDrawableBuilder2.setSolidColor(Color.parseColor("#FFF6F2"));
                        shapeDrawableBuilder2.intoBackground();
                    } else {
                        ShapeDrawableBuilder shapeDrawableBuilder3 = shapeLinearLayout.getShapeDrawableBuilder();
                        shapeDrawableBuilder3.setSolidGradientColors(0, 0);
                        shapeDrawableBuilder3.setStrokeColor(0);
                        shapeDrawableBuilder3.setSolidColor(Color.parseColor("#FFFFFF"));
                        shapeDrawableBuilder3.intoBackground();
                    }
                } else {
                    AbstractC3574m abstractC3574m2 = onBind.f36881w;
                    if (abstractC3574m2 == null) {
                        Object objInvoke2 = O2.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                        if (objInvoke2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.SignDialogRvItem2Binding");
                        }
                        o22 = (O2) objInvoke2;
                        onBind.f36881w = o22;
                    } else {
                        o22 = (O2) abstractC3574m2;
                    }
                    boolean firstNoSign2 = signModel.getFirstNoSign();
                    ShapeLinearLayout shapeLinearLayout2 = o22.f10901r;
                    if (firstNoSign2) {
                        ShapeDrawableBuilder shapeDrawableBuilder4 = shapeLinearLayout2.getShapeDrawableBuilder();
                        shapeDrawableBuilder4.setStrokeColor(0);
                        shapeDrawableBuilder4.setSolidColor(0);
                        shapeDrawableBuilder4.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
                        shapeDrawableBuilder4.setAngle(270);
                        shapeDrawableBuilder4.intoBackground();
                    } else {
                        ShapeDrawableBuilder shapeDrawableBuilder5 = shapeLinearLayout2.getShapeDrawableBuilder();
                        shapeDrawableBuilder5.setSolidGradientColors(0, 0);
                        shapeDrawableBuilder5.setStrokeColor(0);
                        shapeDrawableBuilder5.setSolidColor(Color.parseColor("#FFFFFF"));
                        shapeDrawableBuilder5.intoBackground();
                    }
                }
                return a3;
            case 4:
                C4352a build = (C4352a) obj;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.f36975a.f8951f = Boolean.FALSE;
                return a3;
            case 5:
                e it3 = (e) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return new C3.b("#FFD100");
            case 6:
                e it4 = (e) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return new C3.b("#FFD100");
            case 7:
                e it5 = (e) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return new C3.b("#FFD100");
            case 8:
                View it6 = (View) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                b0.p(new C0405c(17));
                return a3;
            case 9:
                e it7 = (e) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return new C3.b("#FF6F17");
            case 10:
                C4352a build2 = (C4352a) obj;
                Intrinsics.checkNotNullParameter(build2, "$this$build");
                Boolean bool = Boolean.TRUE;
                O o9 = build2.f36975a;
                o9.f8949d = bool;
                o9.f8950e = bool;
                o9.f8948c = true;
                return a3;
            case 11:
                f it8 = (f) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                it8.c();
                return a3;
            case 12:
                f it9 = (f) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                it9.c();
                return a3;
            case 13:
                g divider2 = (g) obj;
                Intrinsics.checkNotNullParameter(divider2, "$this$divider");
                divider2.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider2.b(Color.parseColor("#F1F1F1"));
                return a3;
            case 14:
                return PointRaceTaskModel.Companion.doTaskModel$lambda$0((e) obj);
            case 15:
                return PointRaceTaskModel.Companion.inviteModel$lambda$1((e) obj);
            case 16:
                return RewardTaskModel.rewardStr$lambda$1((e) obj);
            case 17:
                g divider3 = (g) obj;
                int i10 = ClassifyActivity.f19256f;
                Intrinsics.checkNotNullParameter(divider3, "$this$divider");
                divider3.f36914d = AbstractC4667b.p(10);
                divider3.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider3.f36912b = enumC4439a;
                return a3;
            case 18:
                g divider4 = (g) obj;
                Intrinsics.checkNotNullParameter(divider4, "$this$divider");
                divider4.f36914d = AbstractC4667b.p(10);
                divider4.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider4.f36912b = enumC4439a;
                return a3;
            case 19:
                C4352a build3 = (C4352a) obj;
                Intrinsics.checkNotNullParameter(build3, "$this$build");
                Boolean bool2 = Boolean.TRUE;
                O o10 = build3.f36975a;
                o10.f8949d = bool2;
                o10.f8950e = bool2;
                return a3;
            case 20:
                g divider5 = (g) obj;
                Intrinsics.checkNotNullParameter(divider5, "$this$divider");
                divider5.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f5 = 15;
                g.c(divider5, AbstractC4667b.p(f5), AbstractC4667b.p(f5), false, 28);
                divider5.b(Color.parseColor("#1AEBEBEB"));
                return a3;
            case 21:
                Throwable it10 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                return a3;
            case 22:
                g divider6 = (g) obj;
                Intrinsics.checkNotNullParameter(divider6, "$this$divider");
                divider6.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f10 = 15;
                g.c(divider6, AbstractC4667b.p(f10), AbstractC4667b.p(f10), false, 24);
                divider6.b(Color.parseColor("#1AEBEBEB"));
                return a3;
            case 23:
                Throwable it11 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                return a3;
            case 24:
                S.k = null;
                return a3;
            case 25:
                DayWatchModel updateDayWatchModel = (DayWatchModel) obj;
                Intrinsics.checkNotNullParameter(updateDayWatchModel, "$this$updateDayWatchModel");
                updateDayWatchModel.setWatchCount(0);
                return a3;
            case 26:
                DayWatchModel updateDayWatchModel2 = (DayWatchModel) obj;
                Intrinsics.checkNotNullParameter(updateDayWatchModel2, "$this$updateDayWatchModel");
                updateDayWatchModel2.setWatchCount(updateDayWatchModel2.getWatchCount() + 1);
                return a3;
            case 27:
                DayWatchModel updateDayWatchModel3 = (DayWatchModel) obj;
                Intrinsics.checkNotNullParameter(updateDayWatchModel3, "$this$updateDayWatchModel");
                updateDayWatchModel3.setWatchCount(updateDayWatchModel3.getWatchCount() + 1);
                return a3;
            case 28:
                DayWatchModel updateDayWatchModel4 = (DayWatchModel) obj;
                Intrinsics.checkNotNullParameter(updateDayWatchModel4, "$this$updateDayWatchModel");
                updateDayWatchModel4.setWatchCount(updateDayWatchModel4.getWatchCount() - 1);
                return a3;
            default:
                C4352a build4 = (C4352a) obj;
                Intrinsics.checkNotNullParameter(build4, "$this$build");
                Boolean bool3 = Boolean.FALSE;
                O o11 = build4.f36975a;
                o11.f8951f = bool3;
                Boolean bool4 = Boolean.TRUE;
                o11.f8949d = bool4;
                o11.f8950e = bool4;
                return a3;
        }
    }
}
