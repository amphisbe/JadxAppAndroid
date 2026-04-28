package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemq implements zzeuc {
    private final zzeuc zza;
    private final zzfcw zzb;
    private final Context zzc;
    private final zzbzs zzd;

    public zzemq(zzeou zzeouVar, zzfcw zzfcwVar, Context context, zzbzs zzbzsVar) {
        this.zza = zzeouVar;
        this.zzb = zzfcwVar;
        this.zzc = context;
        this.zzd = zzbzsVar;
    }

    public static /* synthetic */ zzemr zzc(zzemq zzemqVar, zzeul zzeulVar) {
        String str;
        boolean z3;
        String strZzj;
        float f5;
        int i7;
        int i9;
        String str2;
        int i10;
        Insets insetsOf;
        DisplayMetrics displayMetrics;
        zzfcw zzfcwVar = zzemqVar.zzb;
        com.google.android.gms.ads.internal.client.zzr zzrVar = zzfcwVar.zze;
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr != null) {
            str = null;
            boolean z7 = false;
            boolean z10 = false;
            z3 = false;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                boolean z11 = zzrVar2.zzi;
                if (!z11 && !z7) {
                    str = zzrVar2.zza;
                    z7 = true;
                }
                if (z11) {
                    if (z10) {
                        z10 = true;
                    } else {
                        z10 = true;
                        z3 = true;
                    }
                }
                if (z7 && z10) {
                    break;
                }
            }
        } else {
            str = zzrVar.zza;
            z3 = zzrVar.zzi;
        }
        Context context = zzemqVar.zzc;
        Resources resources = context.getResources();
        int i11 = Build.VERSION.SDK_INT;
        Insets insets = i11 >= 29 ? Insets.NONE : null;
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            strZzj = null;
            f5 = 0.0f;
            i7 = 0;
            i9 = 0;
        } else {
            zzbzs zzbzsVar = zzemqVar.zzd;
            float f10 = displayMetrics.density;
            int i12 = displayMetrics.widthPixels;
            int i13 = displayMetrics.heightPixels;
            strZzj = zzbzsVar.zzi().zzj();
            f5 = f10;
            i9 = i13;
            i7 = i12;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznH)).booleanValue() || i11 < 35) {
            str2 = str;
        } else {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null || f5 == 0.0f) {
                str2 = str;
                insetsOf = Insets.NONE;
            } else {
                Insets insets2 = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar());
                str2 = str;
                insetsOf = Insets.of((int) Math.ceil(insets2.left / f5), (int) Math.ceil(insets2.top / f5), (int) Math.ceil(insets2.right / f5), (int) Math.ceil(insets2.bottom / f5));
            }
            insets = insetsOf;
        }
        StringBuilder sb2 = new StringBuilder();
        if (zzrVarArr != null) {
            boolean z12 = false;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar3 : zzrVarArr) {
                if (zzrVar3.zzi) {
                    z12 = true;
                } else {
                    if (sb2.length() != 0) {
                        sb2.append("|");
                    }
                    int i14 = zzrVar3.zze;
                    if (i14 == -1) {
                        i14 = f5 != 0.0f ? (int) (zzrVar3.zzf / f5) : -1;
                    }
                    sb2.append(i14);
                    sb2.append(TextureRenderKeys.KEY_IS_X);
                    int i15 = zzrVar3.zzb;
                    if (i15 == -2) {
                        i15 = f5 != 0.0f ? (int) (zzrVar3.zzc / f5) : -2;
                    }
                    sb2.append(i15);
                }
            }
            if (z12) {
                if (sb2.length() != 0) {
                    i10 = 0;
                    sb2.insert(0, "|");
                } else {
                    i10 = 0;
                }
                sb2.insert(i10, "320x50");
            }
        }
        return new zzemr(zzrVar, str2, z3, sb2.toString(), f5, i7, i9, strZzj, zzfcwVar.zzq, insets);
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 7;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return zzgdn.zzm(this.zza.zzb(), new zzfve() { // from class: com.google.android.gms.internal.ads.zzemp
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                return zzemq.zzc(this.zza, (zzeul) obj);
            }
        }, zzcaf.zzg);
    }
}
