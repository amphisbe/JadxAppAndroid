package com.example.shortsky.data;

import K9.w;
import b7.InterfaceC0981b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/data/HomeRecommendData;", "", "shortDramaList", "", "Lcom/example/shortsky/data/DramaData;", "<init>", "(Ljava/util/List;)V", "getShortDramaList", "()Ljava/util/List;", "setShortDramaList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeRecommendData {

    @InterfaceC0981b("short_drama_list")
    private List<DramaData> shortDramaList;

    public HomeRecommendData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeRecommendData copy$default(HomeRecommendData homeRecommendData, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = homeRecommendData.shortDramaList;
        }
        return homeRecommendData.copy(list);
    }

    public final List<DramaData> component1() {
        return this.shortDramaList;
    }

    public final HomeRecommendData copy(List<DramaData> shortDramaList) {
        Intrinsics.checkNotNullParameter(shortDramaList, "shortDramaList");
        return new HomeRecommendData(shortDramaList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HomeRecommendData) && Intrinsics.areEqual(this.shortDramaList, ((HomeRecommendData) other).shortDramaList);
    }

    public final List<DramaData> getShortDramaList() {
        return this.shortDramaList;
    }

    public int hashCode() {
        return this.shortDramaList.hashCode();
    }

    public final void setShortDramaList(List<DramaData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shortDramaList = list;
    }

    public String toString() {
        return "HomeRecommendData(shortDramaList=" + this.shortDramaList + ")";
    }

    public HomeRecommendData(List<DramaData> shortDramaList) {
        Intrinsics.checkNotNullParameter(shortDramaList, "shortDramaList");
        this.shortDramaList = shortDramaList;
    }

    public /* synthetic */ HomeRecommendData(List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? w.f4882a : list);
    }
}
