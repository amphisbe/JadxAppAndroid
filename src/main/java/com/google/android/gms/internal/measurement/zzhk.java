package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import m.AbstractC3879d;
import r.e;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhk {
    private static final e zza = new e();

    public static synchronized Uri zza(String str) {
        Uri uri;
        e eVar = zza;
        uri = (Uri) eVar.getOrDefault(str, null);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            eVar.put(str, uri);
        }
        return uri;
    }

    public static String zza(Context context, String str) {
        if (!str.contains("#")) {
            return AbstractC3879d.n(str, "#", context.getPackageName());
        }
        throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
    }

    public static boolean zza(String str, String str2) {
        if (str.equals("eng") || str.equals("userdebug")) {
            return str2.contains("dev-keys") || str2.contains("test-keys");
        }
        return false;
    }
}
