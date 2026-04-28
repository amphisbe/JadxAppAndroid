package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import o.AbstractC4089a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbeg extends AbstractC4089a {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private final List zzb = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkp)).split(","));
    private final zzbej zzc;

    @Nullable
    private final AbstractC4089a zzd;
    private final zzdso zze;

    public zzbeg(@NonNull zzbej zzbejVar, @Nullable AbstractC4089a abstractC4089a, zzdso zzdsoVar) {
        this.zzd = abstractC4089a;
        this.zzc = zzbejVar;
        this.zze = zzdsoVar;
    }

    private final void zzb(String str) {
        com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzd(this.zze, null, "pact_action", new Pair("pe", str));
    }

    @Override // o.AbstractC4089a
    public final void extraCallback(String str, @Nullable Bundle bundle) {
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            abstractC4089a.extraCallback(str, bundle);
        }
    }

    @Override // o.AbstractC4089a
    @Nullable
    public final Bundle extraCallbackWithResult(String str, @Nullable Bundle bundle) {
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            return abstractC4089a.extraCallbackWithResult(str, bundle);
        }
        return null;
    }

    @Override // o.AbstractC4089a
    public final void onActivityResized(int i7, int i9, Bundle bundle) {
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            abstractC4089a.onActivityResized(i7, i9, bundle);
        }
    }

    @Override // o.AbstractC4089a
    public final void onMessageChannelReady(@Nullable Bundle bundle) {
        this.zza.set(false);
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            abstractC4089a.onMessageChannelReady(bundle);
        }
    }

    @Override // o.AbstractC4089a
    public final void onNavigationEvent(int i7, @Nullable Bundle bundle) {
        this.zza.set(false);
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            abstractC4089a.onNavigationEvent(i7, bundle);
        }
        zzbej zzbejVar = this.zzc;
        zzbejVar.zzi(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        List list = this.zzb;
        if (list == null || !list.contains(String.valueOf(i7))) {
            return;
        }
        zzbejVar.zzf();
        zzb("pact_reqpmc");
    }

    @Override // o.AbstractC4089a
    public final void onPostMessage(String str, @Nullable Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.zza.set(true);
                zzb("pact_con");
                this.zzc.zzh(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e2) {
            com.google.android.gms.ads.internal.util.zze.zzb("Message is not in JSON format: ", e2);
        }
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            abstractC4089a.onPostMessage(str, bundle);
        }
    }

    @Override // o.AbstractC4089a
    public final void onRelationshipValidationResult(int i7, Uri uri, boolean z3, @Nullable Bundle bundle) {
        AbstractC4089a abstractC4089a = this.zzd;
        if (abstractC4089a != null) {
            abstractC4089a.onRelationshipValidationResult(i7, uri, z3, bundle);
        }
    }

    public final Boolean zza() {
        return Boolean.valueOf(this.zza.get());
    }
}
