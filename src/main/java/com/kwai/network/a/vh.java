package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.sh;

/* JADX INFO: loaded from: classes3.dex */
public class vh extends sh {
    @Override // com.kwai.network.a.sh
    public int a() {
        return 2;
    }

    @Override // com.kwai.network.a.sh
    @NonNull
    public sh.a a(@NonNull nj njVar, @NonNull nj njVar2) {
        ij ijVar;
        nj njVar3 = new nj();
        int i7 = njVar.f22859a;
        int i9 = njVar.f22860b;
        float f5 = (i7 * 1.0f) / i9;
        int i10 = njVar2.f22860b;
        int i11 = njVar2.f22859a;
        if (i10 < i11) {
            njVar3.f22859a = i7;
            int i12 = (int) (((njVar.f22859a * 1.0f) / njVar2.f22859a) * i10);
            njVar3.f22860b = i12;
            ijVar = new ij(0, (njVar.f22860b - i12) / 2);
        } else if (f5 <= 0.5625f) {
            njVar3.f22860b = i9;
            int i13 = (int) (((njVar.f22860b * 1.0f) / njVar2.f22860b) * i11);
            njVar3.f22859a = i13;
            ijVar = new ij((njVar.f22859a - i13) / 2, 0);
        } else {
            njVar3.f22859a = i7;
            int i14 = (int) (((njVar.f22859a * 1.0f) / njVar2.f22859a) * i10);
            njVar3.f22860b = i14;
            ijVar = new ij(0, (njVar.f22860b - i14) / 2);
        }
        return new sh.a(njVar3, ijVar);
    }
}
