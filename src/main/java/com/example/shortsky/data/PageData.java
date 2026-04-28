package com.example.shortsky.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J3\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/data/PageData;", "T", "", "totalPage", "", "dataList", "", "totalCount", "<init>", "(ILjava/util/List;I)V", "getTotalPage", "()I", "setTotalPage", "(I)V", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "getTotalCount", "setTotalCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageData<T> {
    private List<? extends T> dataList;
    private int totalCount;
    private int totalPage;

    public PageData(int i7, List<? extends T> dataList, int i9) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.totalPage = i7;
        this.dataList = dataList;
        this.totalCount = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageData copy$default(PageData pageData, int i7, List list, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = pageData.totalPage;
        }
        if ((i10 & 2) != 0) {
            list = pageData.dataList;
        }
        if ((i10 & 4) != 0) {
            i9 = pageData.totalCount;
        }
        return pageData.copy(i7, list, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalPage() {
        return this.totalPage;
    }

    public final List<T> component2() {
        return this.dataList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    public final PageData<T> copy(int totalPage, List<? extends T> dataList, int totalCount) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return new PageData<>(totalPage, dataList, totalCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageData)) {
            return false;
        }
        PageData pageData = (PageData) other;
        return this.totalPage == pageData.totalPage && Intrinsics.areEqual(this.dataList, pageData.dataList) && this.totalCount == pageData.totalCount;
    }

    public final List<T> getDataList() {
        return this.dataList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalCount) + AbstractC4549a.d(this.dataList, Integer.hashCode(this.totalPage) * 31, 31);
    }

    public final void setDataList(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setTotalCount(int i7) {
        this.totalCount = i7;
    }

    public final void setTotalPage(int i7) {
        this.totalPage = i7;
    }

    public String toString() {
        int i7 = this.totalPage;
        List<? extends T> list = this.dataList;
        int i9 = this.totalCount;
        StringBuilder sb2 = new StringBuilder("PageData(totalPage=");
        sb2.append(i7);
        sb2.append(", dataList=");
        sb2.append(list);
        sb2.append(", totalCount=");
        return AbstractC3879d.p(sb2, i9, ")");
    }

    public /* synthetic */ PageData(int i7, List list, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, list, (i10 & 4) != 0 ? 0 : i9);
    }
}
