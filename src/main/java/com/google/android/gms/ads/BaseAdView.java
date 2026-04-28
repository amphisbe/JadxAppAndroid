package com.google.android.gms.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.client.zzen;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbfc;
import com.google.android.gms.internal.ads.zzbun;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAdView extends ViewGroup {
    protected final zzen zza;

    public BaseAdView(@NonNull Context context, int i7) {
        super(context);
        this.zza = new zzen(this, i7);
    }

    public void destroy() {
        zzbde.zza(getContext());
        if (((Boolean) zzbfc.zze.zze()).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlB)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new Runnable() { // from class: com.google.android.gms.ads.zze
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseAdView baseAdView = this.zza;
                        try {
                            baseAdView.zza.zzm();
                        } catch (IllegalStateException e2) {
                            zzbun.zza(baseAdView.getContext()).zzh(e2, "BaseAdView.destroy");
                        }
                    }
                });
                return;
            }
        }
        this.zza.zzm();
    }

    @NonNull
    public AdListener getAdListener() {
        return this.zza.zzb();
    }

    @Nullable
    public AdSize getAdSize() {
        return this.zza.zzc();
    }

    @NonNull
    public String getAdUnitId() {
        return this.zza.zzk();
    }

    @Nullable
    public OnPaidEventListener getOnPaidEventListener() {
        return this.zza.zzd();
    }

    public long getPlacementId() {
        return this.zza.zza();
    }

    @Nullable
    public ResponseInfo getResponseInfo() {
        return this.zza.zze();
    }

    public boolean isCollapsible() {
        return this.zza.zzC();
    }

    public boolean isLoading() {
        return this.zza.zzD();
    }

    public void loadAd(@NonNull final AdRequest adRequest) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbde.zza(getContext());
        if (((Boolean) zzbfc.zzf.zze()).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlE)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new Runnable() { // from class: com.google.android.gms.ads.zzg
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseAdView baseAdView = this.zza;
                        try {
                            baseAdView.zza.zzn(adRequest.zza);
                        } catch (IllegalStateException e2) {
                            zzbun.zza(baseAdView.getContext()).zzh(e2, "BaseAdView.loadAd");
                        }
                    }
                });
                return;
            }
        }
        this.zza.zzn(adRequest.zza);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i12 = ((i10 - i7) - measuredWidth) / 2;
        int i13 = ((i11 - i9) - measuredHeight) / 2;
        childAt.layout(i12, i13, measuredWidth + i12, measuredHeight + i13);
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        AdSize adSize;
        int heightInPixels;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e2) {
                zzo.zzh("Unable to retrieve ad size.", e2);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int widthInPixels = adSize.getWidthInPixels(context);
                heightInPixels = adSize.getHeightInPixels(context);
                measuredWidth = widthInPixels;
            } else {
                heightInPixels = 0;
            }
        } else {
            measureChild(childAt, i7, i9);
            measuredWidth = childAt.getMeasuredWidth();
            heightInPixels = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i7), View.resolveSize(Math.max(heightInPixels, getSuggestedMinimumHeight()), i9));
    }

    public void pause() {
        zzbde.zza(getContext());
        if (((Boolean) zzbfc.zzg.zze()).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlC)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new Runnable() { // from class: com.google.android.gms.ads.zzf
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseAdView baseAdView = this.zza;
                        try {
                            baseAdView.zza.zzo();
                        } catch (IllegalStateException e2) {
                            zzbun.zza(baseAdView.getContext()).zzh(e2, "BaseAdView.pause");
                        }
                    }
                });
                return;
            }
        }
        this.zza.zzo();
    }

    public void resume() {
        zzbde.zza(getContext());
        if (((Boolean) zzbfc.zzh.zze()).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlA)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new Runnable() { // from class: com.google.android.gms.ads.zzd
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseAdView baseAdView = this.zza;
                        try {
                            baseAdView.zza.zzq();
                        } catch (IllegalStateException e2) {
                            zzbun.zza(baseAdView.getContext()).zzh(e2, "BaseAdView.resume");
                        }
                    }
                });
                return;
            }
        }
        this.zza.zzq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(@NonNull AdListener adListener) {
        zzen zzenVar = this.zza;
        zzenVar.zzs(adListener);
        if (adListener == 0) {
            zzenVar.zzr(null);
            return;
        }
        if (adListener instanceof com.google.android.gms.ads.internal.client.zza) {
            zzenVar.zzr((com.google.android.gms.ads.internal.client.zza) adListener);
        }
        if (adListener instanceof AppEventListener) {
            zzenVar.zzw((AppEventListener) adListener);
        }
    }

    public void setAdSize(@NonNull AdSize adSize) {
        this.zza.zzt(adSize);
    }

    public void setAdUnitId(@NonNull String str) {
        this.zza.zzv(str);
    }

    public void setOnPaidEventListener(@Nullable OnPaidEventListener onPaidEventListener) {
        this.zza.zzy(onPaidEventListener);
    }

    public void setPlacementId(long j) {
        this.zza.zzz(j);
    }

    public BaseAdView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i7) {
        super(context, attributeSet);
        this.zza = new zzen(this, attributeSet, false, i7);
    }

    public BaseAdView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7);
        this.zza = new zzen(this, attributeSet, false, i9);
    }

    public BaseAdView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i7, int i9, boolean z3) {
        super(context, attributeSet, i7);
        this.zza = new zzen(this, attributeSet, z3, i9);
    }

    public BaseAdView(@NonNull Context context, @NonNull AttributeSet attributeSet, boolean z3) {
        super(context, attributeSet);
        this.zza = new zzen(this, attributeSet, z3);
    }
}
