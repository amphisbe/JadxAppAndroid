package com.facebook.internal;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.internal.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3012t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3012t f19738a = new C3012t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f19739b = new HashMap();

    public static final void a(InterfaceC3010q callback, r feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(callback, "callback");
        v.c(new C3011s(callback, feature));
    }

    public static final boolean b(r feature) {
        boolean z3;
        Intrinsics.checkNotNullParameter(feature, "feature");
        boolean z7 = false;
        if (r.Unknown == feature) {
            return false;
        }
        if (r.Core == feature) {
            return true;
        }
        SharedPreferences sharedPreferences = com.facebook.v.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0);
        feature.getClass();
        String string = sharedPreferences.getString(Intrinsics.stringPlus("FBSDKFeature", feature), null);
        if (string != null && Intrinsics.areEqual(string, "17.0.1")) {
            return false;
        }
        int i7 = feature.f19735a;
        r rVarA = (i7 & 255) > 0 ? AbstractC3003j.a(i7 & (-256)) : (65280 & i7) > 0 ? AbstractC3003j.a(i7 & (-65536)) : (16711680 & i7) > 0 ? AbstractC3003j.a(i7 & (-16777216)) : AbstractC3003j.a(0);
        if (rVarA == feature) {
            switch (feature.ordinal()) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 32:
                case 33:
                case 34:
                    break;
                case 28:
                case 29:
                case 30:
                case 31:
                default:
                    z7 = true;
                    break;
            }
            AtomicBoolean atomicBoolean = v.f19744a;
            return v.b(Intrinsics.stringPlus("FBSDKFeature", feature), com.facebook.v.b(), z7);
        }
        if (!b(rVarA)) {
            return false;
        }
        switch (feature.ordinal()) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 32:
            case 33:
            case 34:
                z3 = false;
                break;
            case 28:
            case 29:
            case 30:
            case 31:
            default:
                z3 = true;
                break;
        }
        AtomicBoolean atomicBoolean2 = v.f19744a;
        return v.b(Intrinsics.stringPlus("FBSDKFeature", feature), com.facebook.v.b(), z3);
    }
}
