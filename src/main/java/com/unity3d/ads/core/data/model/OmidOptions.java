package com.unity3d.ads.core.data.model;

import G7.f;
import G7.g;
import G7.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013Jb\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b0\u0010\u0013¨\u00061"}, d2 = {"Lcom/unity3d/ads/core/data/model/OmidOptions;", "", "", "isolateVerificationScripts", "LG7/h;", "impressionOwner", "videoEventsOwner", "", "customReferenceData", "LG7/g;", "impressionType", "LG7/f;", "creativeType", "mediaEventsOwner", "<init>", "(ZLG7/h;LG7/h;Ljava/lang/String;LG7/g;LG7/f;LG7/h;)V", "component1", "()Z", "component2", "()LG7/h;", "component3", "component4", "()Ljava/lang/String;", "component5", "()LG7/g;", "component6", "()LG7/f;", "component7", "copy", "(ZLG7/h;LG7/h;Ljava/lang/String;LG7/g;LG7/f;LG7/h;)Lcom/unity3d/ads/core/data/model/OmidOptions;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getIsolateVerificationScripts", "LG7/h;", "getImpressionOwner", "getVideoEventsOwner", "Ljava/lang/String;", "getCustomReferenceData", "LG7/g;", "getImpressionType", "LG7/f;", "getCreativeType", "getMediaEventsOwner", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class OmidOptions {
    private final f creativeType;
    private final String customReferenceData;
    private final h impressionOwner;
    private final g impressionType;
    private final boolean isolateVerificationScripts;
    private final h mediaEventsOwner;
    private final h videoEventsOwner;

    public OmidOptions() {
        this(false, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ OmidOptions copy$default(OmidOptions omidOptions, boolean z3, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = omidOptions.isolateVerificationScripts;
        }
        if ((i7 & 2) != 0) {
            hVar = omidOptions.impressionOwner;
        }
        h hVar4 = hVar;
        if ((i7 & 4) != 0) {
            hVar2 = omidOptions.videoEventsOwner;
        }
        h hVar5 = hVar2;
        if ((i7 & 8) != 0) {
            str = omidOptions.customReferenceData;
        }
        String str2 = str;
        if ((i7 & 16) != 0) {
            gVar = omidOptions.impressionType;
        }
        g gVar2 = gVar;
        if ((i7 & 32) != 0) {
            fVar = omidOptions.creativeType;
        }
        f fVar2 = fVar;
        if ((i7 & 64) != 0) {
            hVar3 = omidOptions.mediaEventsOwner;
        }
        return omidOptions.copy(z3, hVar4, hVar5, str2, gVar2, fVar2, hVar3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final h getImpressionOwner() {
        return this.impressionOwner;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final h getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final g getImpressionType() {
        return this.impressionType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final f getCreativeType() {
        return this.creativeType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final h getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    public final OmidOptions copy(boolean isolateVerificationScripts, h impressionOwner, h videoEventsOwner, String customReferenceData, g impressionType, f creativeType, h mediaEventsOwner) {
        return new OmidOptions(isolateVerificationScripts, impressionOwner, videoEventsOwner, customReferenceData, impressionType, creativeType, mediaEventsOwner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmidOptions)) {
            return false;
        }
        OmidOptions omidOptions = (OmidOptions) other;
        return this.isolateVerificationScripts == omidOptions.isolateVerificationScripts && this.impressionOwner == omidOptions.impressionOwner && this.videoEventsOwner == omidOptions.videoEventsOwner && Intrinsics.areEqual(this.customReferenceData, omidOptions.customReferenceData) && this.impressionType == omidOptions.impressionType && this.creativeType == omidOptions.creativeType && this.mediaEventsOwner == omidOptions.mediaEventsOwner;
    }

    public final f getCreativeType() {
        return this.creativeType;
    }

    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public final h getImpressionOwner() {
        return this.impressionOwner;
    }

    public final g getImpressionType() {
        return this.impressionType;
    }

    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    public final h getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    public final h getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean z3 = this.isolateVerificationScripts;
        ?? r02 = z3;
        if (z3) {
            r02 = 1;
        }
        int i7 = r02 * 31;
        h hVar = this.impressionOwner;
        int iHashCode = (i7 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        h hVar2 = this.videoEventsOwner;
        int iHashCode2 = (iHashCode + (hVar2 == null ? 0 : hVar2.hashCode())) * 31;
        String str = this.customReferenceData;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        g gVar = this.impressionType;
        int iHashCode4 = (iHashCode3 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        f fVar = this.creativeType;
        int iHashCode5 = (iHashCode4 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        h hVar3 = this.mediaEventsOwner;
        return iHashCode5 + (hVar3 != null ? hVar3.hashCode() : 0);
    }

    public String toString() {
        return "OmidOptions(isolateVerificationScripts=" + this.isolateVerificationScripts + ", impressionOwner=" + this.impressionOwner + ", videoEventsOwner=" + this.videoEventsOwner + ", customReferenceData=" + this.customReferenceData + ", impressionType=" + this.impressionType + ", creativeType=" + this.creativeType + ", mediaEventsOwner=" + this.mediaEventsOwner + ')';
    }

    public OmidOptions(boolean z3, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3) {
        this.isolateVerificationScripts = z3;
        this.impressionOwner = hVar;
        this.videoEventsOwner = hVar2;
        this.customReferenceData = str;
        this.impressionType = gVar;
        this.creativeType = fVar;
        this.mediaEventsOwner = hVar3;
    }

    public /* synthetic */ OmidOptions(boolean z3, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z3, (i7 & 2) != 0 ? null : hVar, (i7 & 4) != 0 ? null : hVar2, (i7 & 8) != 0 ? null : str, (i7 & 16) != 0 ? null : gVar, (i7 & 32) != 0 ? null : fVar, (i7 & 64) == 0 ? hVar3 : null);
    }
}
