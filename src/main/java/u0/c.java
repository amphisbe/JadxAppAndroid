package U0;

import A0.u;
import B.L;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f7715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f7716d;

    public static Serializable D0(int i7, u uVar) {
        if (i7 == 0) {
            return Double.valueOf(Double.longBitsToDouble(uVar.j()));
        }
        if (i7 == 1) {
            return Boolean.valueOf(uVar.o() == 1);
        }
        if (i7 == 2) {
            return F0(uVar);
        }
        if (i7 != 3) {
            if (i7 == 8) {
                return E0(uVar);
            }
            if (i7 != 10) {
                if (i7 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(uVar.j()));
                uVar.z(2);
                return date;
            }
            int iR = uVar.r();
            ArrayList arrayList = new ArrayList(iR);
            for (int i9 = 0; i9 < iR; i9++) {
                Serializable serializableD0 = D0(uVar.o(), uVar);
                if (serializableD0 != null) {
                    arrayList.add(serializableD0);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strF0 = F0(uVar);
            int iO = uVar.o();
            if (iO == 9) {
                return map;
            }
            Serializable serializableD02 = D0(iO, uVar);
            if (serializableD02 != null) {
                map.put(strF0, serializableD02);
            }
        }
    }

    public static HashMap E0(u uVar) {
        int iR = uVar.r();
        HashMap map = new HashMap(iR);
        for (int i7 = 0; i7 < iR; i7++) {
            String strF0 = F0(uVar);
            Serializable serializableD0 = D0(uVar.o(), uVar);
            if (serializableD0 != null) {
                map.put(strF0, serializableD0);
            }
        }
        return map;
    }

    public static String F0(u uVar) {
        int iT = uVar.t();
        int i7 = uVar.f68a;
        uVar.z(iT);
        return new String(uVar.f70c, i7, iT);
    }
}
