package com.facebook;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import r6.C4350b;
import x0.C4584b;

/* JADX INFO: renamed from: com.facebook.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3014k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C3014k f19778e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile C3014k f19780g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4584b f19781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Parcelable f19783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B8.c f19777d = new B8.c(21);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4350b f19779f = new C4350b();

    public C3014k(C4584b localBroadcastManager, C2986b profileCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(profileCache, "profileCache");
        this.f19781a = localBroadcastManager;
        this.f19782b = profileCache;
    }

    public void a(I profile, boolean z3) {
        I i7 = (I) this.f19783c;
        this.f19783c = profile;
        if (z3) {
            SharedPreferences sharedPreferences = ((C2986b) this.f19782b).f19560a;
            if (profile != null) {
                Intrinsics.checkNotNullParameter(profile, "profile");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", profile.f19431a);
                    jSONObject.put("first_name", profile.f19432b);
                    jSONObject.put("middle_name", profile.f19433c);
                    jSONObject.put("last_name", profile.f19434d);
                    jSONObject.put("name", profile.f19435e);
                    Uri uri = profile.f19436f;
                    if (uri != null) {
                        jSONObject.put("link_uri", uri.toString());
                    }
                    Uri uri2 = profile.f19437g;
                    if (uri2 != null) {
                        jSONObject.put("picture_uri", uri2.toString());
                    }
                } catch (JSONException unused) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObject.toString()).apply();
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
            }
        }
        if (com.facebook.internal.L.a(i7, profile)) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", i7);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile);
        this.f19781a.c(intent);
    }

    public C3014k(C4584b localBroadcastManager, V6.c authenticationTokenCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(authenticationTokenCache, "authenticationTokenCache");
        this.f19781a = localBroadcastManager;
        this.f19782b = authenticationTokenCache;
    }
}
