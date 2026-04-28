package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/shortsky/data/TransInfoData;", "", "latestTimestamp", "", CampaignEx.JSON_KEY_DESC, "", "<init>", "(JLjava/lang/String;)V", "getLatestTimestamp", "()J", "getDesc", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransInfoData {
    private final String desc;

    @InterfaceC0981b("latest_timestamp")
    private final long latestTimestamp;

    public TransInfoData(long j, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.latestTimestamp = j;
        this.desc = desc;
    }

    public static /* synthetic */ TransInfoData copy$default(TransInfoData transInfoData, long j, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j = transInfoData.latestTimestamp;
        }
        if ((i7 & 2) != 0) {
            str = transInfoData.desc;
        }
        return transInfoData.copy(j, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLatestTimestamp() {
        return this.latestTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    public final TransInfoData copy(long latestTimestamp, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new TransInfoData(latestTimestamp, desc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransInfoData)) {
            return false;
        }
        TransInfoData transInfoData = (TransInfoData) other;
        return this.latestTimestamp == transInfoData.latestTimestamp && Intrinsics.areEqual(this.desc, transInfoData.desc);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final long getLatestTimestamp() {
        return this.latestTimestamp;
    }

    public int hashCode() {
        return this.desc.hashCode() + (Long.hashCode(this.latestTimestamp) * 31);
    }

    public String toString() {
        return "TransInfoData(latestTimestamp=" + this.latestTimestamp + ", desc=" + this.desc + ")";
    }
}
