package com.android.billingclient.api;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12802c;

    public /* synthetic */ zzc(JSONObject jSONObject) {
        this.f12800a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.f12801b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f12802c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return this.f12800a.equals(zzcVar.f12800a) && this.f12801b.equals(zzcVar.f12801b) && Objects.equals(this.f12802c, zzcVar.f12802c);
    }

    public final int hashCode() {
        return Objects.hash(this.f12800a, this.f12801b, this.f12802c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{id: ");
        sb2.append(this.f12800a);
        sb2.append(", type: ");
        sb2.append(this.f12801b);
        sb2.append(", offer token: ");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f12802c, "}");
    }
}
