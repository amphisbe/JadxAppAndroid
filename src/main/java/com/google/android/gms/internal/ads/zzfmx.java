package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfmx implements zzfmu {
    private final int[] zza = new int[2];

    @Override // com.google.android.gms.internal.ads.zzfmu
    public final JSONObject zza(View view) {
        if (view == null) {
            return zzfne.zza(0, 0, 0, 0);
        }
        int[] iArr = this.zza;
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(iArr);
        return zzfne.zza(iArr[0], iArr[1], width, height);
    }

    @Override // com.google.android.gms.internal.ads.zzfmu
    public final void zzb(View view, JSONObject jSONObject, zzfmt zzfmtVar, boolean z3, boolean z7) {
        int i7;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!z3) {
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    zzfmtVar.zza(viewGroup.getChildAt(i9), this, jSONObject, z7);
                }
                return;
            }
            HashMap map = new HashMap();
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
            }
            ArrayList arrayList2 = new ArrayList(map.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i11 = 0;
            while (i11 < size) {
                ArrayList arrayList3 = (ArrayList) map.get((Float) arrayList2.get(i11));
                int size2 = arrayList3.size();
                int i12 = 0;
                while (true) {
                    i7 = i11 + 1;
                    if (i12 < size2) {
                        zzfmtVar.zza((View) arrayList3.get(i12), this, jSONObject, z7);
                        i12++;
                    }
                }
                i11 = i7;
            }
        }
    }
}
