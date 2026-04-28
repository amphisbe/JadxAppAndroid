package com.bytedance.dr;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface OaidApi {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f18092b;
    }

    String getName();

    a getOaid(Context context);

    boolean support(Context context);
}
