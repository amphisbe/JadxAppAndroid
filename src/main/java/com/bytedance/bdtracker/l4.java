package com.bytedance.bdtracker;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<String> f17751a = new ArrayList<>();

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(Z1.a.m(a.a(str), File.separator, str2, ".dat"));
        if (file.exists()) {
            file.delete();
        }
    }
}
