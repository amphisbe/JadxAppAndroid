package com.bytedance.applog.exposure;

import com.bytedance.bdtracker.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/bytedance/applog/exposure/ViewExposureData;", "", "eventName", "", "properties", "Lorg/json/JSONObject;", "config", "Lcom/bytedance/applog/exposure/ViewExposureConfig;", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/bytedance/applog/exposure/ViewExposureConfig;)V", "getConfig", "()Lcom/bytedance/applog/exposure/ViewExposureConfig;", "setConfig", "(Lcom/bytedance/applog/exposure/ViewExposureConfig;)V", "getEventName", "()Ljava/lang/String;", "getProperties", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ViewExposureData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f17360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewExposureConfig f17361c;

    public ViewExposureData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ViewExposureData copy$default(ViewExposureData viewExposureData, String str, JSONObject jSONObject, ViewExposureConfig viewExposureConfig, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = viewExposureData.f17359a;
        }
        if ((i7 & 2) != 0) {
            jSONObject = viewExposureData.f17360b;
        }
        if ((i7 & 4) != 0) {
            viewExposureConfig = viewExposureData.f17361c;
        }
        return viewExposureData.copy(str, jSONObject, viewExposureConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getF17359a() {
        return this.f17359a;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JSONObject getF17360b() {
        return this.f17360b;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ViewExposureConfig getF17361c() {
        return this.f17361c;
    }

    public final ViewExposureData copy(String eventName, JSONObject properties, ViewExposureConfig config) {
        return new ViewExposureData(eventName, properties, config);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewExposureData)) {
            return false;
        }
        ViewExposureData viewExposureData = (ViewExposureData) other;
        return Intrinsics.areEqual(this.f17359a, viewExposureData.f17359a) && Intrinsics.areEqual(this.f17360b, viewExposureData.f17360b) && Intrinsics.areEqual(this.f17361c, viewExposureData.f17361c);
    }

    public final ViewExposureConfig getConfig() {
        return this.f17361c;
    }

    public final String getEventName() {
        return this.f17359a;
    }

    public final JSONObject getProperties() {
        return this.f17360b;
    }

    public int hashCode() {
        String str = this.f17359a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        JSONObject jSONObject = this.f17360b;
        int iHashCode2 = (iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        ViewExposureConfig viewExposureConfig = this.f17361c;
        return iHashCode2 + (viewExposureConfig != null ? viewExposureConfig.hashCode() : 0);
    }

    public final void setConfig(ViewExposureConfig viewExposureConfig) {
        this.f17361c = viewExposureConfig;
    }

    public String toString() {
        StringBuilder sbA = a.a("ViewExposureData(eventName=");
        sbA.append(this.f17359a);
        sbA.append(", properties=");
        sbA.append(this.f17360b);
        sbA.append(", config=");
        sbA.append(this.f17361c);
        sbA.append(")");
        return sbA.toString();
    }

    public ViewExposureData(String str, JSONObject jSONObject, ViewExposureConfig viewExposureConfig) {
        this.f17359a = str;
        this.f17360b = jSONObject;
        this.f17361c = viewExposureConfig;
    }

    public /* synthetic */ ViewExposureData(String str, JSONObject jSONObject, ViewExposureConfig viewExposureConfig, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : jSONObject, (i7 & 4) != 0 ? null : viewExposureConfig);
    }
}
