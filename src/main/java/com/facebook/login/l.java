package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.N;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f19858e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f19857d = new z();
    public static final Parcelable.Creator<l> CREATOR = new C3017b(2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f19859c = "device_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.B
    public final String e() {
        return this.f19859c;
    }

    @Override // com.facebook.login.B
    public final int r(r request) {
        Intrinsics.checkNotNullParameter(request, "request");
        N nE = d().e();
        if (nE == null || nE.isFinishing()) {
            return 1;
        }
        k kVar = new k();
        kVar.show(nE.getSupportFragmentManager(), "login_with_facebook");
        kVar.r(request);
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f19859c = "device_auth";
    }
}
