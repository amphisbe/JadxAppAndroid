package com.facebook.internal;

import K9.AbstractC0528l;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: com.facebook.internal.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3003j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f19691a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f19692b = 0;

    public static r a(int i7) {
        r[] rVarArrValuesCustom = r.valuesCustom();
        int length = rVarArrValuesCustom.length;
        int i9 = 0;
        while (i9 < length) {
            r rVar = rVarArrValuesCustom[i9];
            i9++;
            if (rVar.f19735a == i7) {
                return rVar;
            }
        }
        return r.Unknown;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0144 A[Catch: all -> 0x00ed, Exception -> 0x00f0, TryCatch #8 {Exception -> 0x00f0, all -> 0x00ed, blocks: (B:40:0x00c9, B:42:0x00d7, B:44:0x00db, B:52:0x00f2, B:54:0x010c, B:56:0x011b, B:63:0x013c, B:68:0x014e, B:70:0x0152, B:72:0x015b, B:66:0x0144, B:59:0x0125, B:61:0x0134, B:96:0x01bd, B:97:0x01c4), top: B:114:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014e A[Catch: all -> 0x00ed, Exception -> 0x00f0, TryCatch #8 {Exception -> 0x00f0, all -> 0x00ed, blocks: (B:40:0x00c9, B:42:0x00d7, B:44:0x00db, B:52:0x00f2, B:54:0x010c, B:56:0x011b, B:63:0x013c, B:68:0x014e, B:70:0x0152, B:72:0x015b, B:66:0x0144, B:59:0x0125, B:61:0x0134, B:96:0x01bd, B:97:0x01c4), top: B:114:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0152 A[Catch: all -> 0x00ed, Exception -> 0x00f0, TryCatch #8 {Exception -> 0x00f0, all -> 0x00ed, blocks: (B:40:0x00c9, B:42:0x00d7, B:44:0x00db, B:52:0x00f2, B:54:0x010c, B:56:0x011b, B:63:0x013c, B:68:0x014e, B:70:0x0152, B:72:0x015b, B:66:0x0144, B:59:0x0125, B:61:0x0134, B:96:0x01bd, B:97:0x01c4), top: B:114:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015b A[Catch: all -> 0x00ed, Exception -> 0x00f0, TRY_LEAVE, TryCatch #8 {Exception -> 0x00f0, all -> 0x00ed, blocks: (B:40:0x00c9, B:42:0x00d7, B:44:0x00db, B:52:0x00f2, B:54:0x010c, B:56:0x011b, B:63:0x013c, B:68:0x014e, B:70:0x0152, B:72:0x015b, B:66:0x0144, B:59:0x0125, B:61:0x0134, B:96:0x01bd, B:97:0x01c4), top: B:114:0x00c9 }] */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.internal.C2996c b(android.content.Context r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.AbstractC3003j.b(android.content.Context):com.facebook.internal.c");
    }

    public static final String c() {
        if (Y4.a.b(AbstractC3003j.class)) {
            return null;
        }
        try {
            Context contextA = com.facebook.v.a();
            List<ResolveInfo> listQueryIntentServices = contextA.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "context.packageManager.queryIntentServices(serviceIntent, 0)");
            String[] strArr = f19691a;
            Intrinsics.checkNotNullParameter(strArr, "<this>");
            HashSet hashSet = new HashSet(K9.F.A(3));
            AbstractC0528l.E0(strArr, hashSet);
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                    return serviceInfo.packageName;
                }
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(AbstractC3003j.class, th);
            return null;
        }
    }

    public static final String d() {
        if (Y4.a.b(AbstractC3003j.class)) {
            return null;
        }
        try {
            return Intrinsics.stringPlus("fbconnect://cct.", com.facebook.v.a().getPackageName());
        } catch (Throwable th) {
            Y4.a.a(AbstractC3003j.class, th);
            return null;
        }
    }

    public static final String e(String developerDefinedRedirectURI) {
        if (Y4.a.b(AbstractC3003j.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            return f(com.facebook.v.a(), developerDefinedRedirectURI) ? developerDefinedRedirectURI : f(com.facebook.v.a(), d()) ? d() : "";
        } catch (Throwable th) {
            Y4.a.a(AbstractC3003j.class, th);
            return null;
        }
    }

    public static final boolean f(Context context, String redirectURI) {
        List<ResolveInfo> listQueryIntentActivities;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(redirectURI, "redirectURI");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(redirectURI));
            listQueryIntentActivities = packageManager.queryIntentActivities(intent, 64);
        } else {
            listQueryIntentActivities = null;
        }
        if (listQueryIntentActivities == null) {
            return false;
        }
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (!Intrinsics.areEqual(activityInfo.name, "com.facebook.CustomTabActivity") || !Intrinsics.areEqual(activityInfo.packageName, context.getPackageName())) {
                return false;
            }
            z3 = true;
        }
        return z3;
    }

    public static boolean g(Context context) {
        Method methodV = L.v("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodV == null) {
            return false;
        }
        Object objY = L.y(null, methodV, context);
        return (objY instanceof Integer) && Intrinsics.areEqual(objY, (Object) 0);
    }

    public static final void h(String arg, String name) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        Intrinsics.checkNotNullParameter(name, "name");
        if (arg.length() <= 0) {
            throw new IllegalArgumentException(AbstractC4549a.g("Argument '", name, "' cannot be empty").toString());
        }
    }

    public static final void i(com.facebook.E container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter("requests", "name");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter("requests", "name");
        Iterator it = container.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("Container 'requests' cannot contain null values");
            }
        }
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter("requests", "name");
        if (container.isEmpty()) {
            throw new IllegalArgumentException("Container 'requests' cannot be empty".toString());
        }
    }

    public static final void j(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj == null) {
            throw new NullPointerException(AbstractC4549a.g("Argument '", name, "' cannot be null"));
        }
    }

    public static final void k(String str, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException(AbstractC4549a.g("Argument '", name, "' cannot be null or empty").toString());
        }
    }

    public static final void l() {
        if (!com.facebook.v.f19964o.get()) {
            throw new com.facebook.w("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
