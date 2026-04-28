package com.bytedance.bdtracker;

import com.bytedance.applog.profile.UserProfileCallback;

/* JADX INFO: loaded from: classes.dex */
public class l3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n3 f17750b;

    public l3(n3 n3Var, int i7) {
        this.f17750b = n3Var;
        this.f17749a = i7;
    }

    @Override // java.lang.Runnable
    public void run() {
        UserProfileCallback userProfileCallback = this.f17750b.f17821d;
        if (userProfileCallback != null) {
            userProfileCallback.onFail(this.f17749a);
        }
    }
}
