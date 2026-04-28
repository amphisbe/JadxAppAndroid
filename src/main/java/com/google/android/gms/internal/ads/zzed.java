package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzed {
    public static void zza(MediaFormat mediaFormat, String str, int i7) {
        if (i7 != -1) {
            mediaFormat.setInteger(str, i7);
        }
    }

    public static void zzb(MediaFormat mediaFormat, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            mediaFormat.setByteBuffer(AbstractC3879d.k(i7, "csd-"), ByteBuffer.wrap((byte[]) list.get(i7)));
        }
    }
}
