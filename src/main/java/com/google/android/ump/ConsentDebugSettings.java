package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzcm;
import com.google.android.gms.internal.consent_sdk.zzcu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ConsentDebugSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20482b;

    public static class Builder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f20484b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20486d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f20483a = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20485c = 0;

        public Builder(@RecentlyNonNull Context context) {
            this.f20484b = context.getApplicationContext();
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String str) {
            this.f20483a.add(str);
            return this;
        }

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean z3 = true;
            if (!zzcu.zza(true) && !this.f20483a.contains(zzcm.zza(this.f20484b)) && !this.f20486d) {
                z3 = false;
            }
            return new ConsentDebugSettings(z3, this);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int i7) {
            this.f20485c = i7;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean z3) {
            this.f20486d = z3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
        public static final int DEBUG_GEOGRAPHY_DISABLED = 0;
        public static final int DEBUG_GEOGRAPHY_EEA = 1;

        @Deprecated
        public static final int DEBUG_GEOGRAPHY_NOT_EEA = 2;
        public static final int DEBUG_GEOGRAPHY_OTHER = 4;
        public static final int DEBUG_GEOGRAPHY_REGULATED_US_STATE = 3;
    }

    public /* synthetic */ ConsentDebugSettings(boolean z3, Builder builder) {
        this.f20481a = z3;
        this.f20482b = builder.f20485c;
    }

    public int getDebugGeography() {
        return this.f20482b;
    }

    public boolean isTestDevice() {
        return this.f20481a;
    }
}
