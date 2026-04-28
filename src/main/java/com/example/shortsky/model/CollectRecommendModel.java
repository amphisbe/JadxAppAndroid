package com.example.shortsky.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h0.AbstractC3562a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\bR*\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/model/CollectRecommendModel;", "Lh0/a;", "", "Lcom/example/shortsky/model/VideoModel;", "list", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/example/shortsky/model/CollectRecommendModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getList", AppMeasurementSdk.ConditionalUserProperty.VALUE, "isShow", "Z", "()Z", "setShow", "(Z)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectRecommendModel extends AbstractC3562a {
    private boolean isShow;
    private final List<VideoModel> list;

    public CollectRecommendModel(List<VideoModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.isShow = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectRecommendModel copy$default(CollectRecommendModel collectRecommendModel, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = collectRecommendModel.list;
        }
        return collectRecommendModel.copy(list);
    }

    public final List<VideoModel> component1() {
        return this.list;
    }

    public final CollectRecommendModel copy(List<VideoModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new CollectRecommendModel(list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CollectRecommendModel) && Intrinsics.areEqual(this.list, ((CollectRecommendModel) other).list);
    }

    public final List<VideoModel> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    /* JADX INFO: renamed from: isShow, reason: from getter */
    public final boolean getIsShow() {
        return this.isShow;
    }

    public final void setShow(boolean z3) {
        this.isShow = z3;
        notifyChange();
    }

    public String toString() {
        return "CollectRecommendModel(list=" + this.list + ")";
    }
}
