package com.bytedance.bdtracker;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f2 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17559f;

    public f2(d dVar, Context context) {
        super(true, false);
        this.f17559f = dVar;
        this.f17558e = context;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "SigHash";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        PackageInfo packageInfoA;
        Signature[] signatureArr;
        Signature signature;
        String strA = null;
        try {
            Context context = this.f17558e;
            packageInfoA = t4.a(context, context.getPackageName(), 64);
        } catch (Throwable th) {
            this.f17559f.f17455D.error("Get package info failed", th, new Object[0]);
            packageInfoA = null;
        }
        if (packageInfoA != null && (signatureArr = packageInfoA.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
            strA = n4.a(signature.toByteArray());
        }
        if (strA == null) {
            return true;
        }
        jSONObject.put("sig_hash", strA);
        return true;
    }
}
