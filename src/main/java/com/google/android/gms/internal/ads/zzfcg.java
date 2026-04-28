package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfcg {
    private zzfcg(long j, int[] iArr) {
    }

    public static zzfyq zza(JsonReader jsonReader) throws IOException {
        int i7 = zzfyq.zzd;
        zzfyn zzfynVar = new zzfyn();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            zzfyq zzfyqVarZzn = zzfyq.zzn();
            jsonReader.beginObject();
            zzfcg zzfcgVar = null;
            Long lValueOf = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (Objects.equals(strNextName, "id")) {
                    lValueOf = Long.valueOf(jsonReader.nextLong());
                } else if (Objects.equals(strNextName, "event_types")) {
                    zzfyn zzfynVar2 = new zzfyn();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        zzfynVar2.zzf(Integer.valueOf(jsonReader.nextInt()));
                    }
                    jsonReader.endArray();
                    zzfyqVarZzn = zzfynVar2.zzi();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (lValueOf != null && !zzfyqVarZzn.isEmpty()) {
                long jLongValue = lValueOf.longValue();
                int[] iArr = new int[zzfyqVarZzn.size()];
                for (int i9 = 0; i9 < zzfyqVarZzn.size(); i9++) {
                    iArr[i9] = ((Integer) zzfyqVarZzn.get(i9)).intValue();
                }
                zzfcgVar = new zzfcg(jLongValue, iArr);
            }
            if (zzfcgVar != null) {
                zzfynVar.zzf(zzfcgVar);
            }
        }
        jsonReader.endArray();
        return zzfynVar.zzi();
    }
}
