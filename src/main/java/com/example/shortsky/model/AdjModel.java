package com.example.shortsky.model;

import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/example/shortsky/model/AdjModel;", "", "utmSource", "", "utmCampaign", "utmContent", "utmTerm", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUtmSource", "()Ljava/lang/String;", "getUtmCampaign", "getUtmContent", "getUtmTerm", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdjModel {
    private final String utmCampaign;
    private final String utmContent;
    private final String utmSource;
    private final String utmTerm;

    public AdjModel(String utmSource, String utmCampaign, String utmContent, String utmTerm) {
        Intrinsics.checkNotNullParameter(utmSource, "utmSource");
        Intrinsics.checkNotNullParameter(utmCampaign, "utmCampaign");
        Intrinsics.checkNotNullParameter(utmContent, "utmContent");
        Intrinsics.checkNotNullParameter(utmTerm, "utmTerm");
        this.utmSource = utmSource;
        this.utmCampaign = utmCampaign;
        this.utmContent = utmContent;
        this.utmTerm = utmTerm;
    }

    public static /* synthetic */ AdjModel copy$default(AdjModel adjModel, String str, String str2, String str3, String str4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = adjModel.utmSource;
        }
        if ((i7 & 2) != 0) {
            str2 = adjModel.utmCampaign;
        }
        if ((i7 & 4) != 0) {
            str3 = adjModel.utmContent;
        }
        if ((i7 & 8) != 0) {
            str4 = adjModel.utmTerm;
        }
        return adjModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUtmSource() {
        return this.utmSource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUtmCampaign() {
        return this.utmCampaign;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUtmContent() {
        return this.utmContent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUtmTerm() {
        return this.utmTerm;
    }

    public final AdjModel copy(String utmSource, String utmCampaign, String utmContent, String utmTerm) {
        Intrinsics.checkNotNullParameter(utmSource, "utmSource");
        Intrinsics.checkNotNullParameter(utmCampaign, "utmCampaign");
        Intrinsics.checkNotNullParameter(utmContent, "utmContent");
        Intrinsics.checkNotNullParameter(utmTerm, "utmTerm");
        return new AdjModel(utmSource, utmCampaign, utmContent, utmTerm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdjModel)) {
            return false;
        }
        AdjModel adjModel = (AdjModel) other;
        return Intrinsics.areEqual(this.utmSource, adjModel.utmSource) && Intrinsics.areEqual(this.utmCampaign, adjModel.utmCampaign) && Intrinsics.areEqual(this.utmContent, adjModel.utmContent) && Intrinsics.areEqual(this.utmTerm, adjModel.utmTerm);
    }

    public final String getUtmCampaign() {
        return this.utmCampaign;
    }

    public final String getUtmContent() {
        return this.utmContent;
    }

    public final String getUtmSource() {
        return this.utmSource;
    }

    public final String getUtmTerm() {
        return this.utmTerm;
    }

    public int hashCode() {
        return this.utmTerm.hashCode() + AbstractC3879d.f(AbstractC3879d.f(this.utmSource.hashCode() * 31, 31, this.utmCampaign), 31, this.utmContent);
    }

    public String toString() {
        String str = this.utmSource;
        String str2 = this.utmCampaign;
        return e.j(Z1.a.q("AdjModel(utmSource=", str, ", utmCampaign=", str2, ", utmContent="), this.utmContent, ", utmTerm=", this.utmTerm, ")");
    }
}
