package com.example.shortsky.data;

import K9.w;
import b7.InterfaceC0981b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/HomeMoreData;", "", "dramaData", "", "Lcom/example/shortsky/data/DramaData;", "pageInfo", "Lcom/example/shortsky/data/PageInfoData;", "<init>", "(Ljava/util/List;Lcom/example/shortsky/data/PageInfoData;)V", "getDramaData", "()Ljava/util/List;", "setDramaData", "(Ljava/util/List;)V", "getPageInfo", "()Lcom/example/shortsky/data/PageInfoData;", "setPageInfo", "(Lcom/example/shortsky/data/PageInfoData;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeMoreData {

    @InterfaceC0981b("drama_data")
    private List<DramaData> dramaData;

    @InterfaceC0981b("page_info")
    private PageInfoData pageInfo;

    public HomeMoreData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeMoreData copy$default(HomeMoreData homeMoreData, List list, PageInfoData pageInfoData, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = homeMoreData.dramaData;
        }
        if ((i7 & 2) != 0) {
            pageInfoData = homeMoreData.pageInfo;
        }
        return homeMoreData.copy(list, pageInfoData);
    }

    public final List<DramaData> component1() {
        return this.dramaData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PageInfoData getPageInfo() {
        return this.pageInfo;
    }

    public final HomeMoreData copy(List<DramaData> dramaData, PageInfoData pageInfo) {
        Intrinsics.checkNotNullParameter(dramaData, "dramaData");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        return new HomeMoreData(dramaData, pageInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeMoreData)) {
            return false;
        }
        HomeMoreData homeMoreData = (HomeMoreData) other;
        return Intrinsics.areEqual(this.dramaData, homeMoreData.dramaData) && Intrinsics.areEqual(this.pageInfo, homeMoreData.pageInfo);
    }

    public final List<DramaData> getDramaData() {
        return this.dramaData;
    }

    public final PageInfoData getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        return this.pageInfo.hashCode() + (this.dramaData.hashCode() * 31);
    }

    public final void setDramaData(List<DramaData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dramaData = list;
    }

    public final void setPageInfo(PageInfoData pageInfoData) {
        Intrinsics.checkNotNullParameter(pageInfoData, "<set-?>");
        this.pageInfo = pageInfoData;
    }

    public String toString() {
        return "HomeMoreData(dramaData=" + this.dramaData + ", pageInfo=" + this.pageInfo + ")";
    }

    public HomeMoreData(List<DramaData> dramaData, PageInfoData pageInfo) {
        Intrinsics.checkNotNullParameter(dramaData, "dramaData");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        this.dramaData = dramaData;
        this.pageInfo = pageInfo;
    }

    public /* synthetic */ HomeMoreData(List list, PageInfoData pageInfoData, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? w.f4882a : list, (i7 & 2) != 0 ? new PageInfoData(0, 0, 3, null) : pageInfoData);
    }
}
