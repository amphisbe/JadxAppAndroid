package com.bytedance.applog.exposure;

import com.bytedance.bdtracker.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/bytedance/applog/exposure/ViewExposureConfig;", "", "areaRatio", "", "visualDiagnosis", "", "(Ljava/lang/Float;Ljava/lang/Boolean;)V", "getAreaRatio", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getVisualDiagnosis", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/bytedance/applog/exposure/ViewExposureConfig;", "equals", "other", "hashCode", "", "toString", "", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ViewExposureConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f17357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f17358b;

    public ViewExposureConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ViewExposureConfig copy$default(ViewExposureConfig viewExposureConfig, Float f5, Boolean bool, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f5 = viewExposureConfig.f17357a;
        }
        if ((i7 & 2) != 0) {
            bool = viewExposureConfig.f17358b;
        }
        return viewExposureConfig.copy(f5, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getF17357a() {
        return this.f17357a;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getF17358b() {
        return this.f17358b;
    }

    public final ViewExposureConfig copy(Float areaRatio, Boolean visualDiagnosis) {
        return new ViewExposureConfig(areaRatio, visualDiagnosis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewExposureConfig)) {
            return false;
        }
        ViewExposureConfig viewExposureConfig = (ViewExposureConfig) other;
        return Intrinsics.areEqual((Object) this.f17357a, (Object) viewExposureConfig.f17357a) && Intrinsics.areEqual(this.f17358b, viewExposureConfig.f17358b);
    }

    public final Float getAreaRatio() {
        return this.f17357a;
    }

    public final Boolean getVisualDiagnosis() {
        return this.f17358b;
    }

    public int hashCode() {
        Float f5 = this.f17357a;
        int iHashCode = (f5 != null ? f5.hashCode() : 0) * 31;
        Boolean bool = this.f17358b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = a.a("ViewExposureConfig(areaRatio=");
        sbA.append(this.f17357a);
        sbA.append(", visualDiagnosis=");
        sbA.append(this.f17358b);
        sbA.append(")");
        return sbA.toString();
    }

    public ViewExposureConfig(Float f5) {
        this(f5, null, 2, 0 == true ? 1 : 0);
    }

    public ViewExposureConfig(Float f5, Boolean bool) {
        this.f17357a = f5;
        this.f17358b = bool;
    }

    public /* synthetic */ ViewExposureConfig(Float f5, Boolean bool, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : f5, (i7 & 2) != 0 ? Boolean.FALSE : bool);
    }
}
