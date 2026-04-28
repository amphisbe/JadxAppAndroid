package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.example.shortsky.model.RedeemRecordModel;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J/\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/data/RedeemRecordData;", "", "exchangeData", "", "Lcom/example/shortsky/model/RedeemRecordModel;", "currPage", "", "totalPage", "<init>", "(Ljava/util/List;II)V", "getExchangeData", "()Ljava/util/List;", "setExchangeData", "(Ljava/util/List;)V", "getCurrPage", "()I", "setCurrPage", "(I)V", "getTotalPage", "setTotalPage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RedeemRecordData {

    @InterfaceC0981b("curr_page")
    private int currPage;

    @InterfaceC0981b("exchange_data")
    private List<RedeemRecordModel> exchangeData;

    @InterfaceC0981b("total_page")
    private int totalPage;

    public RedeemRecordData() {
        this(null, 0, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RedeemRecordData copy$default(RedeemRecordData redeemRecordData, List list, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = redeemRecordData.exchangeData;
        }
        if ((i10 & 2) != 0) {
            i7 = redeemRecordData.currPage;
        }
        if ((i10 & 4) != 0) {
            i9 = redeemRecordData.totalPage;
        }
        return redeemRecordData.copy(list, i7, i9);
    }

    public final List<RedeemRecordModel> component1() {
        return this.exchangeData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurrPage() {
        return this.currPage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalPage() {
        return this.totalPage;
    }

    public final RedeemRecordData copy(List<RedeemRecordModel> exchangeData, int currPage, int totalPage) {
        return new RedeemRecordData(exchangeData, currPage, totalPage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemRecordData)) {
            return false;
        }
        RedeemRecordData redeemRecordData = (RedeemRecordData) other;
        return Intrinsics.areEqual(this.exchangeData, redeemRecordData.exchangeData) && this.currPage == redeemRecordData.currPage && this.totalPage == redeemRecordData.totalPage;
    }

    public final int getCurrPage() {
        return this.currPage;
    }

    public final List<RedeemRecordModel> getExchangeData() {
        return this.exchangeData;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        List<RedeemRecordModel> list = this.exchangeData;
        return Integer.hashCode(this.totalPage) + e.a(this.currPage, (list == null ? 0 : list.hashCode()) * 31, 31);
    }

    public final void setCurrPage(int i7) {
        this.currPage = i7;
    }

    public final void setExchangeData(List<RedeemRecordModel> list) {
        this.exchangeData = list;
    }

    public final void setTotalPage(int i7) {
        this.totalPage = i7;
    }

    public String toString() {
        List<RedeemRecordModel> list = this.exchangeData;
        int i7 = this.currPage;
        int i9 = this.totalPage;
        StringBuilder sb2 = new StringBuilder("RedeemRecordData(exchangeData=");
        sb2.append(list);
        sb2.append(", currPage=");
        sb2.append(i7);
        sb2.append(", totalPage=");
        return AbstractC3879d.p(sb2, i9, ")");
    }

    public RedeemRecordData(List<RedeemRecordModel> list, int i7, int i9) {
        this.exchangeData = list;
        this.currPage = i7;
        this.totalPage = i9;
    }

    public /* synthetic */ RedeemRecordData(List list, int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? 1 : i7, (i10 & 4) != 0 ? 1 : i9);
    }
}
