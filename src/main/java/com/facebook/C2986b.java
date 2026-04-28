package com.facebook;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2986b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f19560a;

    public C2986b(int i7) {
        switch (i7) {
            case 1:
                SharedPreferences sharedPreferences = v.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
                this.f19560a = sharedPreferences;
                break;
            default:
                SharedPreferences sharedPreferences2 = v.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
                N6.e tokenCachingStrategyFactory = new N6.e(20);
                Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                Intrinsics.checkNotNullParameter(tokenCachingStrategyFactory, "tokenCachingStrategyFactory");
                this.f19560a = sharedPreferences2;
                break;
        }
    }
}
