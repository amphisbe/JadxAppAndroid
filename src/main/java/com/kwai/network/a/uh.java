package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.sh;

/* JADX INFO: loaded from: classes3.dex */
public class uh extends sh {
    @Override // com.kwai.network.a.sh
    public int a() {
        return 1;
    }

    @Override // com.kwai.network.a.sh
    @NonNull
    public sh.a a(@NonNull nj njVar, @NonNull nj njVar2) {
        ij ijVar;
        nj njVar3 = new nj();
        int i7 = njVar2.f22859a;
        int i9 = njVar.f22859a;
        float f5 = (i7 * 1.0f) / i9;
        int i10 = njVar2.f22860b;
        int i11 = njVar.f22860b;
        float f10 = (i10 * 1.0f) / i11;
        if (f5 > 1.0f && f10 > 1.0f) {
            njVar3.f22859a = i7;
            njVar3.f22860b = i10;
            ijVar = new ij((njVar.f22859a - i7) / 2, (njVar.f22860b - i10) / 2);
        } else if (f5 < f10) {
            njVar3.f22859a = i9;
            int i12 = (int) (i10 / f5);
            njVar3.f22860b = i12;
            ijVar = new ij(0, (njVar.f22860b - i12) / 2);
        } else {
            int i13 = (int) (i7 / f10);
            njVar3.f22859a = i13;
            njVar3.f22860b = i11;
            ijVar = new ij((njVar.f22859a - i13) / 2, 0);
        }
        return new sh.a(njVar3, ijVar);
    }
}
