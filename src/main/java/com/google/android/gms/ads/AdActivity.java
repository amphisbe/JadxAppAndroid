package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbtq;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class AdActivity extends Activity {

    @NonNull
    @KeepForSdk
    public static final String CLASS_NAME = "com.google.android.gms.ads.AdActivity";

    @Nullable
    private zzbtq zza;

    private final void zza() {
        zzbtq zzbtqVar = this.zza;
        if (zzbtqVar != null) {
            try {
                zzbtqVar.zzx();
            } catch (RemoteException e2) {
                zzo.zzl("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i7, int i9, @NonNull Intent intent) {
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzh(i7, i9, intent);
            }
        } catch (Exception e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
        }
        super.onActivityResult(i7, i9, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                if (!zzbtqVar.zzH()) {
                    return;
                }
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
        }
        super.onBackPressed();
        try {
            zzbtq zzbtqVar2 = this.zza;
            if (zzbtqVar2 != null) {
                zzbtqVar2.zzi();
            }
        } catch (RemoteException e10) {
            zzo.zzl("#007 Could not call remote method.", e10);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzk(ObjectWrapper.wrap(configuration));
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        zzo.zze("AdActivity onCreate");
        zzbtq zzbtqVarZzq = zzbb.zza().zzq(this);
        this.zza = zzbtqVarZzq;
        if (zzbtqVarZzq == null) {
            zzo.zzl("#007 Could not call remote method.", null);
            finish();
            return;
        }
        try {
            zzbtqVarZzq.zzl(bundle);
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        zzo.zze("AdActivity onDestroy");
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzm();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        zzo.zze("AdActivity onPause");
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzo();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i7, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzp(i7, strArr, iArr);
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        zzo.zze("AdActivity onRestart");
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzq();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        zzo.zze("AdActivity onResume");
        super.onResume();
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzr();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzs(bundle);
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        zzo.zze("AdActivity onStart");
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzt();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        zzo.zze("AdActivity onStop");
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzu();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            zzbtq zzbtqVar = this.zza;
            if (zzbtqVar != null) {
                zzbtqVar.zzv();
            }
        } catch (RemoteException e2) {
            zzo.zzl("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i7) {
        super.setContentView(i7);
        zza();
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View view) {
        super.setContentView(view);
        zza();
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        zza();
    }
}
