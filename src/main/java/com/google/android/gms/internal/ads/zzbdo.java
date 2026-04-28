package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzbdo extends zzbdp {
    @Nullable
    private static final String zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i7 = 0;
        int i9 = 0;
        while (i9 < str.length() && str.charAt(i9) == ',') {
            i9++;
        }
        while (length > 0) {
            int i10 = length - 1;
            if (str.charAt(i10) != ',') {
                break;
            }
            length = i10;
        }
        if (length < i9) {
            return null;
        }
        if (i9 != 0) {
            i7 = i9;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i7, length);
    }

    @Override // com.google.android.gms.internal.ads.zzbdp
    public final String zza(@Nullable String str, String str2) {
        String strZzb = zzb(str);
        String strZzb2 = zzb(str2);
        return TextUtils.isEmpty(strZzb) ? strZzb2 : TextUtils.isEmpty(strZzb2) ? strZzb : AbstractC3879d.n(strZzb, ",", strZzb2);
    }
}
