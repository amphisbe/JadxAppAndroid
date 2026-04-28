package com.example.shortsky.modules.point;

import D2.n;
import K9.q;
import P3.c;
import androidx.recyclerview.widget.RecyclerView;
import b4.O1;
import ba.z;
import com.bumptech.glide.e;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.PointRaceData;
import com.formal.shortsky.R;
import d4.C3303a;
import fc.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o4.C4113f;
import o4.C4118k;
import v4.C4524d;
import w4.C4558a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/point/PointInfoActivity;", "LP3/c;", "Lb4/O1;", "<init>", "()V", "w4/a", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointInfoActivity.kt\ncom/example/shortsky/modules/point/PointInfoActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 5 Color.kt\nandroidx/core/graphics/ColorKt\n+ 6 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,68:1\n14#2,11:69\n1557#3:80\n1628#3,3:81\n31#4,6:84\n13#4,6:90\n470#5:96\n243#6,6:97\n*S KotlinDebug\n*F\n+ 1 PointInfoActivity.kt\ncom/example/shortsky/modules/point/PointInfoActivity\n*L\n27#1:69,11\n62#1:80\n62#1:81,3\n50#1:84,6\n51#1:90,6\n52#1:96\n54#1:97,6\n*E\n"})
public final class PointInfoActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19355d = e.x(new C4118k(9));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z[] f19354f = {com.mbridge.msdk.video.bt.component.e.d(PointInfoActivity.class, "recordData", "getRecordData()Lcom/example/shortsky/data/PointRaceData$RecordInfo;", 0)};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4558a f19353e = new C4558a();

    @Override // P3.c
    public final void i() {
        c.q(this, ((O1) j()).f10899t, 1);
        ((O1) j()).f10899t.setOnTitleBarListener(new C3303a(this, 27));
        RecyclerView rv = ((O1) j()).f10898s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.m(rv, new C4524d(6));
        a.C(rv, new C4113f(21));
    }

    @Override // P3.c
    public final void k() {
        z[] zVarArr = f19354f;
        z zVar = zVarArr[0];
        n nVar = this.f19355d;
        if (((PointRaceData.RecordInfo) nVar.b(this, zVar)).getList().isEmpty()) {
            StateLayout.h(((O1) j()).f10897r);
        } else {
            RecyclerView rv = ((O1) j()).f10898s;
            Intrinsics.checkNotNullExpressionValue(rv, "rv");
            List<PointRaceData.Record> list = ((PointRaceData.RecordInfo) nVar.b(this, zVarArr[0])).getList();
            ArrayList arrayList = new ArrayList(q.k0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PointRaceData.Record) it.next()).toPointInfoItemModel());
            }
            a.z(rv, arrayList);
        }
        ((O1) j()).f10900u.setText(((PointRaceData.RecordInfo) nVar.b(this, zVarArr[0])).getTotalCoin());
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.point_info_activity;
    }
}
