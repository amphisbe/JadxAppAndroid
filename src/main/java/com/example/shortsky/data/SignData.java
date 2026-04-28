package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/shortsky/data/SignData;", "", "day", "", "jinbiXinxi", "Lcom/example/shortsky/data/JinbiInfoData;", "<init>", "(ILcom/example/shortsky/data/JinbiInfoData;)V", "getDay", "()I", "getJinbiXinxi", "()Lcom/example/shortsky/data/JinbiInfoData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SignData {

    @InterfaceC0981b("day")
    private final int day;

    @InterfaceC0981b("jinbi_xinxi")
    private final JinbiInfoData jinbiXinxi;

    public SignData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SignData copy$default(SignData signData, int i7, JinbiInfoData jinbiInfoData, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = signData.day;
        }
        if ((i9 & 2) != 0) {
            jinbiInfoData = signData.jinbiXinxi;
        }
        return signData.copy(i7, jinbiInfoData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    public final SignData copy(int day, JinbiInfoData jinbiXinxi) {
        return new SignData(day, jinbiXinxi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignData)) {
            return false;
        }
        SignData signData = (SignData) other;
        return this.day == signData.day && Intrinsics.areEqual(this.jinbiXinxi, signData.jinbiXinxi);
    }

    public final int getDay() {
        return this.day;
    }

    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.day) * 31;
        JinbiInfoData jinbiInfoData = this.jinbiXinxi;
        return iHashCode + (jinbiInfoData == null ? 0 : jinbiInfoData.hashCode());
    }

    public String toString() {
        return "SignData(day=" + this.day + ", jinbiXinxi=" + this.jinbiXinxi + ")";
    }

    public SignData(int i7, JinbiInfoData jinbiInfoData) {
        this.day = i7;
        this.jinbiXinxi = jinbiInfoData;
    }

    public /* synthetic */ SignData(int i7, JinbiInfoData jinbiInfoData, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? null : jinbiInfoData);
    }
}
