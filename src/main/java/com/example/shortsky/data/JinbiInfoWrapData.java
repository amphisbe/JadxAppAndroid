package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/shortsky/data/JinbiInfoWrapData;", "", "jinbiXinxi", "Lcom/example/shortsky/data/JinbiInfoData;", "vipDays", "", "<init>", "(Lcom/example/shortsky/data/JinbiInfoData;Ljava/lang/String;)V", "getJinbiXinxi", "()Lcom/example/shortsky/data/JinbiInfoData;", "getVipDays", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class JinbiInfoWrapData {

    @InterfaceC0981b("jinbi_xinxi")
    private final JinbiInfoData jinbiXinxi;

    @InterfaceC0981b("vip_days")
    private final String vipDays;

    public JinbiInfoWrapData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ JinbiInfoWrapData copy$default(JinbiInfoWrapData jinbiInfoWrapData, JinbiInfoData jinbiInfoData, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            jinbiInfoData = jinbiInfoWrapData.jinbiXinxi;
        }
        if ((i7 & 2) != 0) {
            str = jinbiInfoWrapData.vipDays;
        }
        return jinbiInfoWrapData.copy(jinbiInfoData, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVipDays() {
        return this.vipDays;
    }

    public final JinbiInfoWrapData copy(JinbiInfoData jinbiXinxi, String vipDays) {
        Intrinsics.checkNotNullParameter(jinbiXinxi, "jinbiXinxi");
        Intrinsics.checkNotNullParameter(vipDays, "vipDays");
        return new JinbiInfoWrapData(jinbiXinxi, vipDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JinbiInfoWrapData)) {
            return false;
        }
        JinbiInfoWrapData jinbiInfoWrapData = (JinbiInfoWrapData) other;
        return Intrinsics.areEqual(this.jinbiXinxi, jinbiInfoWrapData.jinbiXinxi) && Intrinsics.areEqual(this.vipDays, jinbiInfoWrapData.vipDays);
    }

    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    public final String getVipDays() {
        return this.vipDays;
    }

    public int hashCode() {
        return this.vipDays.hashCode() + (this.jinbiXinxi.hashCode() * 31);
    }

    public String toString() {
        return "JinbiInfoWrapData(jinbiXinxi=" + this.jinbiXinxi + ", vipDays=" + this.vipDays + ")";
    }

    public JinbiInfoWrapData(JinbiInfoData jinbiXinxi, String vipDays) {
        Intrinsics.checkNotNullParameter(jinbiXinxi, "jinbiXinxi");
        Intrinsics.checkNotNullParameter(vipDays, "vipDays");
        this.jinbiXinxi = jinbiXinxi;
        this.vipDays = vipDays;
    }

    public /* synthetic */ JinbiInfoWrapData(JinbiInfoData jinbiInfoData, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new JinbiInfoData(null, 0, null, null, null, null, null, null, null, null, 0, 2047, null) : jinbiInfoData, (i7 & 2) != 0 ? "" : str);
    }
}
