package com.mbridge.msdk.tracker;

import android.database.Cursor;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class y {
    public static long a(int i7, long j, long j9) {
        if (i7 <= 0 || j == 0 || i7 <= 10) {
            return j9;
        }
        if (i7 <= 20) {
            return 60000L;
        }
        if (i7 <= 30) {
            return UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
        }
        if (i7 <= 40) {
            return 180000L;
        }
        return i7 <= 50 ? 240000L : 300000L;
    }

    public static boolean b(Object obj) {
        return obj == null;
    }

    public static boolean a(Object obj) {
        return obj != null;
    }

    public static boolean b(List<?> list) {
        return list == null || list.isEmpty();
    }

    public static boolean a(List<i> list) {
        if (b((List<?>) list)) {
            return false;
        }
        for (i iVar : list) {
            if (!b(iVar)) {
                e eVarA = iVar.a();
                if (!b(eVarA) && eVarA.c() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.mbridge.msdk.tracker.i> b(android.database.Cursor r19) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.y.b(android.database.Cursor):java.util.List");
    }

    public static boolean a(e eVar) {
        return a((Object) eVar) && eVar.c() == 1;
    }

    public static void a(Cursor cursor) {
        try {
            if (!a((Object) cursor) || cursor.isClosed()) {
                return;
            }
            cursor.close();
        } catch (Exception unused) {
        }
    }
}
