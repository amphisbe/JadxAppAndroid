package com.google.gson.internal.sql;

import com.google.gson.I;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f20638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f20639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f20640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I f20641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I f20642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I f20643f;

    static {
        boolean z3;
        try {
            Class.forName("java.sql.Date");
            z3 = true;
        } catch (ClassNotFoundException unused) {
            z3 = false;
        }
        f20638a = z3;
        if (z3) {
            f20639b = new d(Date.class, 0);
            f20640c = new d(Timestamp.class, 1);
            f20641d = a.f20631b;
            f20642e = b.f20633b;
            f20643f = c.f20635b;
            return;
        }
        f20639b = null;
        f20640c = null;
        f20641d = null;
        f20642e = null;
        f20643f = null;
    }
}
