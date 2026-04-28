package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;

/* JADX INFO: loaded from: classes.dex */
public class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f14096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14097b;

    public enum a {
        AD_UNIT_ID,
        AD_FORMAT,
        AD
    }

    private i3(a aVar, String str) {
        this.f14096a = aVar;
        this.f14097b = str;
    }

    public a a() {
        return this.f14096a;
    }

    public String b() {
        return this.f14097b;
    }

    public static i3 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new i3(a.AD_UNIT_ID, str);
    }

    public static i3 a(MaxAdFormat maxAdFormat) {
        String label = maxAdFormat.getLabel();
        if (TextUtils.isEmpty(label)) {
            return null;
        }
        return new i3(a.AD_FORMAT, label);
    }

    public static i3 a(q2 q2Var) {
        String strO = q2Var.O();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        return new i3(a.AD, strO);
    }
}
