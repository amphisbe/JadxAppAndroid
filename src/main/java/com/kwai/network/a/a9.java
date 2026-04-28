package com.kwai.network.a;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class a9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SimpleDateFormat f21725a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String a(long j) {
        return j <= 0 ? "unknown" : f21725a.format(new Date(j));
    }
}
