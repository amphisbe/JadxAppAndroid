package com.kwai.network.a;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class e8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set<String> f21990a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set<String> f21991b = new HashSet();

    public synchronized void a(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f21990a.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!TextUtils.isEmpty(str2)) {
                    this.f21991b.add(str2);
                }
            }
        }
    }

    public synchronized String[] b() {
        Set<String> set;
        set = this.f21990a;
        return (String[]) set.toArray(new String[set.size()]);
    }

    public synchronized String[] a() {
        Set<String> set;
        set = this.f21991b;
        return (String[]) set.toArray(new String[set.size()]);
    }
}
