package com.example.shortsky.modules.point;

import D2.n;
import K9.p;
import K9.t;
import K9.w;
import P3.c;
import Yb.l;
import b4.AbstractC0875c2;
import ba.z;
import com.bumptech.glide.e;
import com.example.shortsky.model.PointRuleInfoModel;
import com.example.shortsky.model.PointRuleModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import fc.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4041c;
import o4.C4113f;
import o4.C4118k;
import pa.C4227c;
import r3.d;
import v4.C4524d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/point/PointRuleActivity;", "LP3/c;", "Lb4/c2;", "<init>", "()V", "n7/c", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointRuleActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointRuleActivity.kt\ncom/example/shortsky/modules/point/PointRuleActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,138:1\n14#2,11:139\n14#2,11:150\n31#3,6:161\n470#4:167\n243#5,6:168\n*S KotlinDebug\n*F\n+ 1 PointRuleActivity.kt\ncom/example/shortsky/modules/point/PointRuleActivity\n*L\n25#1:139,11\n27#1:150,11\n64#1:161,6\n65#1:167\n67#1:168,6\n*E\n"})
public final class PointRuleActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19360d = e.x(new C4118k(10));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19361e = e.x(new C4118k(11));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f19359g = {com.mbridge.msdk.video.bt.component.e.d(PointRuleActivity.class, "type", "getType()I", 0), com.mbridge.msdk.video.bt.component.e.d(PointRuleActivity.class, "model", "getModel()Lcom/example/shortsky/model/PointRuleInfoModel;", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4041c f19358f = new C4041c();

    @Override // P3.c
    public final void i() {
        String ranking;
        String num;
        String magnification1;
        List listF0;
        String magnification2;
        c.q(this, ((AbstractC0875c2) j()).f11166s, 1);
        ((AbstractC0875c2) j()).f11166s.setOnTitleBarListener(new C4227c(this, 8));
        ShapeRecyclerView rv = ((AbstractC0875c2) j()).f11165r;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.m(rv, new C4524d(9));
        d dVarC = a.C(rv, new C4113f(23));
        int iIntValue = ((Number) this.f19360d.b(this, f19359g[0])).intValue();
        if (iIntValue == 0) {
            ((AbstractC0875c2) j()).f11166s.setTitle(com.example.shortsky.common.language.e.a("KeyLan.pointsRaceRules"));
            String strA = com.example.shortsky.common.language.e.a("KeyLan.ranking");
            PointRuleInfoModel pointRuleInfoModelS = s();
            String str = "";
            if (pointRuleInfoModelS == null || (ranking = pointRuleInfoModelS.getRanking()) == null) {
                ranking = "";
            }
            PointRuleModel pointRuleModel = new PointRuleModel(strA, t.J0(p.f0(com.example.shortsky.common.language.e.b("KeyLan.pointsRaceRules1", ranking), com.example.shortsky.common.language.e.a("KeyLan.pointsRaceRules2"), com.example.shortsky.common.language.e.a("KeyLan.pointsRaceRules3")), "\n\n", null, null, null, 62));
            PointRuleModel pointRuleModel2 = new PointRuleModel(com.example.shortsky.common.language.e.a("KeyLan.pointsReset"), t.J0(p.f0(com.example.shortsky.common.language.e.a("KeyLan.pointsReset1"), com.example.shortsky.common.language.e.a("KeyLan.pointsReset2"), com.example.shortsky.common.language.e.a("KeyLan.pointsReset3")), "\n\n", null, null, null, 62));
            String strA2 = com.example.shortsky.common.language.e.a("KeyLan.superSeason3");
            PointRuleInfoModel pointRuleInfoModelS2 = s();
            if (pointRuleInfoModelS2 == null || (num = pointRuleInfoModelS2.getNum()) == null) {
                num = "";
            }
            PointRuleInfoModel pointRuleInfoModelS3 = s();
            if (pointRuleInfoModelS3 == null || (magnification1 = pointRuleInfoModelS3.getMagnification1()) == null) {
                magnification1 = "";
            }
            PointRuleInfoModel pointRuleInfoModelS4 = s();
            if (pointRuleInfoModelS4 != null && (magnification2 = pointRuleInfoModelS4.getMagnification2()) != null) {
                str = magnification2;
            }
            listF0 = p.f0(pointRuleModel, pointRuleModel2, new PointRuleModel(strA2, t.J0(p.f0(com.example.shortsky.common.language.e.b("KeyLan.superSeasonTips1", num, magnification1, str), com.example.shortsky.common.language.e.a("KeyLan.superSeasonTips2")), "\n\n", null, null, null, 62)));
        } else if (iIntValue != 1) {
            listF0 = w.f4882a;
        } else {
            ((AbstractC0875c2) j()).f11166s.setTitle(com.example.shortsky.common.language.e.a("KeyLan.pointsRules"));
            listF0 = p.f0(new PointRuleModel(com.example.shortsky.common.language.e.a("KeyLan.season4"), t.J0(l.X(com.example.shortsky.common.language.e.a("KeyLan.pointsRules1")), "\n\n", null, null, null, 62)), new PointRuleModel(com.example.shortsky.common.language.e.a("KeyLan.tasksEarnPoints"), t.J0(l.X(com.example.shortsky.common.language.e.a("KeyLan.tasksEarn1")), "\n\n", null, null, null, 62)), new PointRuleModel(com.example.shortsky.common.language.e.a("KeyLan.inviteEarnPoints"), t.J0(l.X(com.example.shortsky.common.language.e.a("KeyLan.tasksEarn2")), "\n\n", null, null, null, 62)));
        }
        dVarC.q(listF0);
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.point_rule_activity;
    }

    public final PointRuleInfoModel s() {
        return (PointRuleInfoModel) this.f19361e.b(this, f19359g[1]);
    }
}
