package com.bytedance.bdtracker;

import android.accounts.Account;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile q4 f18011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Account f18012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s3 f18013c;

    public q4 a(d dVar, Context context, q1 q1Var) {
        if (this.f18011a == null) {
            synchronized (v1.class) {
                try {
                    if (this.f18011a == null) {
                        if (context == null) {
                            throw new IllegalArgumentException("context == null");
                        }
                        if (this.f18013c == null) {
                            this.f18013c = new s3(dVar, context);
                        }
                        if (this.f18011a == null) {
                            this.f18011a = new m4(dVar, context, q1Var, this.f18013c);
                            if (this.f18012b != null) {
                                ((m4) this.f18011a).a(this.f18012b);
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return this.f18011a;
    }
}
