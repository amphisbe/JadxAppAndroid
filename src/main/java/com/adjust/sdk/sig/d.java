package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Log;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.security.InvalidKeyException;
import java.security.UnrecoverableKeyException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f12435a = false;

    public static void a(Set set, Map map, Map map2) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (map.containsKey(str)) {
                map2.put(str, (String) map.get(str));
            }
        }
    }

    public static void a(Context context, c cVar, a aVar, Map map, String str, String str2) throws Exception {
        byte[] bArrA;
        if (f12435a) {
            Log.e("SignerInstance", "sign: library received error. It has locked down");
            return;
        }
        if (map == null || map.size() == 0 || str == null || str2 == null) {
            Log.e("SignerInstance", "sign: One or more parameters are null");
            return;
        }
        map.put("activity_kind", str);
        map.put("client_sdk", str2);
        int i7 = 2;
        while (true) {
            if (i7 <= 0) {
                bArrA = null;
                break;
            }
            try {
                cVar.b(context);
                bArrA = cVar.a(context, map.toString().getBytes("UTF-8"));
                break;
            } catch (b e2) {
                Log.e("SignerInstance", "sign: Api is less than JellyBean-4-18");
                f12435a = true;
                map.remove("activity_kind");
                map.remove("client_sdk");
                throw e2;
            } catch (InvalidKeyException e10) {
                e = e10;
            } catch (UnrecoverableKeyException e11) {
                e = e11;
            } catch (Exception e12) {
                Log.e("SignerInstance", "sign: Received an Exception: " + e12.getMessage(), e12);
                map.remove("activity_kind");
                map.remove("client_sdk");
                throw e12;
            }
            Log.e("SignerInstance", "sign: Received a retriable exception: " + e.getMessage(), e);
            Log.e("SignerInstance", "sign: Attempting retry #" + i7);
            i7 += -1;
            cVar.a(context);
        }
        if (i7 == 0) {
            f12435a = true;
            map.remove("activity_kind");
            map.remove("client_sdk");
            return;
        }
        byte[] bArrA2 = ((NativeLibHelper) aVar).a(context, map, bArrA, cVar.f12434a);
        if (bArrA2 == null) {
            Log.e("SignerInstance", "sign: Returned an null signature. Exiting...");
            map.remove("activity_kind");
            map.remove("client_sdk");
            return;
        }
        int length = bArrA2.length;
        char[] cArr = e.f12436a;
        char[] cArr2 = new char[length * 2];
        for (int i9 = 0; i9 < length; i9++) {
            byte b8 = bArrA2[i9];
            int i10 = i9 * 2;
            char[] cArr3 = e.f12436a;
            cArr2[i10] = cArr3[(b8 & 255) >>> 4];
            cArr2[i10 + 1] = cArr3[b8 & 15];
        }
        map.put(InAppPurchaseMetaData.KEY_SIGNATURE, new String(cArr2));
        map.remove("activity_kind");
        map.remove("client_sdk");
    }
}
