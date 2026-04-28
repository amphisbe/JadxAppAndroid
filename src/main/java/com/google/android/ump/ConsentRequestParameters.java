package com.google.android.ump;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
public class ConsentRequestParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConsentDebugSettings f20490c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f20491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f20492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ConsentDebugSettings f20493c;

        @RecentlyNonNull
        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this);
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setAdMobAppId(@Nullable String str) {
            this.f20492b = str;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentDebugSettings(@Nullable ConsentDebugSettings consentDebugSettings) {
            this.f20493c = consentDebugSettings;
            return this;
        }

        @RecentlyNonNull
        public Builder setTagForUnderAgeOfConsent(boolean z3) {
            this.f20491a = z3;
            return this;
        }
    }

    public /* synthetic */ ConsentRequestParameters(Builder builder) {
        this.f20488a = builder.f20491a;
        this.f20489b = builder.f20492b;
        this.f20490c = builder.f20493c;
    }

    @RecentlyNullable
    public ConsentDebugSettings getConsentDebugSettings() {
        return this.f20490c;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.f20488a;
    }

    @RecentlyNullable
    public final String zza() {
        return this.f20489b;
    }
}
