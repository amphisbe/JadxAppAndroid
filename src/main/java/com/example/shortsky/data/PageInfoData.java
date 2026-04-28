package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/data/PageInfoData;", "", "currPage", "", "totalPage", "<init>", "(II)V", "getCurrPage", "()I", "getTotalPage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageInfoData {

    @InterfaceC0981b("curr_page")
    private final int currPage;

    @InterfaceC0981b("total_page")
    private final int totalPage;

    /* JADX WARN: Illegal instructions before constructor call */
    public PageInfoData() {
        int i7 = 0;
        this(i7, i7, 3, null);
    }

    public static /* synthetic */ PageInfoData copy$default(PageInfoData pageInfoData, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = pageInfoData.currPage;
        }
        if ((i10 & 2) != 0) {
            i9 = pageInfoData.totalPage;
        }
        return pageInfoData.copy(i7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurrPage() {
        return this.currPage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalPage() {
        return this.totalPage;
    }

    public final PageInfoData copy(int currPage, int totalPage) {
        return new PageInfoData(currPage, totalPage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageInfoData)) {
            return false;
        }
        PageInfoData pageInfoData = (PageInfoData) other;
        return this.currPage == pageInfoData.currPage && this.totalPage == pageInfoData.totalPage;
    }

    public final int getCurrPage() {
        return this.currPage;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalPage) + (Integer.hashCode(this.currPage) * 31);
    }

    public String toString() {
        return AbstractC4549a.f("PageInfoData(currPage=", this.currPage, ", totalPage=", this.totalPage, ")");
    }

    public PageInfoData(int i7, int i9) {
        this.currPage = i7;
        this.totalPage = i9;
    }

    public /* synthetic */ PageInfoData(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
    }
}
