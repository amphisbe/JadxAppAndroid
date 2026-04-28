package o;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import n7.C4039a;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f35246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4039a f35247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActivityOptions f35248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray f35249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f35250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35252g;

    public l() {
        this.f35246a = new Intent("android.intent.action.VIEW");
        this.f35247b = new C4039a();
        this.f35251f = 0;
        this.f35252g = true;
    }

    public final m a() {
        Intent intent = this.f35246a;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f35252g);
        this.f35247b.getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = this.f35250e;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        if (this.f35249d != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f35249d);
            intent.putExtras(bundle3);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f35251f);
        int i7 = Build.VERSION.SDK_INT;
        String strA = j.a();
        if (!TextUtils.isEmpty(strA)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", strA);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i7 >= 34) {
            if (this.f35248c == null) {
                this.f35248c = i.a();
            }
            k.a(this.f35248c, false);
        }
        ActivityOptions activityOptions = this.f35248c;
        return new m(intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public final void b(int i7) {
        if (i7 < 0 || i7 > 2) {
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }
        this.f35251f = i7;
        Intent intent = this.f35246a;
        if (i7 == 1) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        } else if (i7 == 2) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
        } else {
            intent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        }
    }

    public l(r rVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f35246a = intent;
        this.f35247b = new C4039a();
        this.f35251f = 0;
        this.f35252g = true;
        if (rVar != null) {
            intent.setPackage(rVar.f35264d.getPackageName());
            g gVar = rVar.f35263c;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", gVar);
            intent.putExtras(bundle);
        }
    }
}
