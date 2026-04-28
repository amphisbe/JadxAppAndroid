package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.kuaishou.weapon.p0.jni.A;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f21550c;

    public w(Context context) {
        this.f21549b = 0;
        this.f21548a = context;
        h hVarA = h.a(context, "re_po_rt");
        this.f21550c = hVarA;
        if (hVarA != null) {
            this.f21549b = hVarA.b(dd.f21355r, 0);
        }
    }

    public JSONArray a(int i7) {
        try {
            new A(this.f21548a, i7);
            JSONArray jsonObject = A.getJsonObject();
            JSONArray jSONArray = new JSONArray();
            if (jsonObject != null) {
                for (int i9 = 0; i9 < jsonObject.length(); i9++) {
                    jSONArray.put(jsonObject.get(i9));
                }
                A.setJsonObject(null);
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public JSONArray b(int i7) {
        try {
            return c(i7);
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONArray c(int i7) {
        return d(i7);
    }

    public JSONArray d(int i7) {
        String[] packagesForUid;
        JSONArray jSONArray = new JSONArray();
        try {
            PackageManager packageManager = this.f21548a.getPackageManager();
            for (int i9 = 1000; i9 <= 19999; i9++) {
                try {
                    packagesForUid = packageManager.getPackagesForUid(i9);
                } catch (Exception unused) {
                    packagesForUid = null;
                }
                if (packagesForUid != null) {
                    for (String str : packagesForUid) {
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                            if (i7 != 1 || (packageInfo.applicationInfo.flags & 1) != 1) {
                                v vVar = new v(packageInfo, this.f21548a);
                                vVar.h();
                                jSONArray.put(vVar.k());
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return jSONArray;
    }
}
