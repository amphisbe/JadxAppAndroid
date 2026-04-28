package com.bytedance.bdtracker;

import com.bytedance.applog.profile.UserProfileCallback;

/* JADX INFO: loaded from: classes.dex */
public class m3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n3 f17758a;

    public m3(n3 n3Var) {
        this.f17758a = n3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        UserProfileCallback userProfileCallback = this.f17758a.f17821d;
        if (userProfileCallback != null) {
            userProfileCallback.onSuccess();
        }
    }
}
