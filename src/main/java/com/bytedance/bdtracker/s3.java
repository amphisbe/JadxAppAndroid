package com.bytedance.bdtracker;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class s3 extends u3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccountManager f17934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Account f17935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f17936e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17937f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Account f17938a;

        public a(Account account) {
            this.f17938a = account;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (s3.this.f17936e.size() > 0) {
                    s3 s3Var = s3.this;
                    if (s3Var.f17934c == null) {
                        return;
                    }
                    for (Map.Entry<String, String> entry : s3Var.f17936e.entrySet()) {
                        if (entry != null) {
                            s3.this.f17934c.setUserData(this.f17938a, entry.getKey(), entry.getValue());
                        }
                    }
                    s3.this.f17936e.clear();
                }
            } catch (Throwable th) {
                s3.this.f17937f.f17455D.error(Collections.singletonList("AccountCacheHelper"), "Set account failed", th, new Object[0]);
            }
        }
    }

    public s3(d dVar, Context context) {
        this.f17937f = dVar;
        this.f17934c = AccountManager.get(context);
    }

    public void a(Account account) {
        if (account != null) {
            this.f17935d = account;
            if (this.f17936e.size() <= 0) {
                return;
            }
            this.f17987b.post(new a(account));
        }
    }

    @Override // com.bytedance.bdtracker.u3
    public String b(String str) {
        Account account = this.f17935d;
        if (account == null) {
            return this.f17936e.get(str);
        }
        try {
            return this.f17934c.getUserData(account, str);
        } catch (Throwable th) {
            this.f17937f.f17455D.error(Collections.singletonList("AccountCacheHelper"), "Get user data failed", th, new Object[0]);
            return null;
        }
    }

    @Override // com.bytedance.bdtracker.u3
    public void a(String str, String str2) {
        Account account = this.f17935d;
        if (account == null) {
            this.f17936e.put(str, str2);
            return;
        }
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.f17934c.setUserData(account, str, str2);
        } catch (Throwable th) {
            this.f17937f.f17455D.error(Collections.singletonList("AccountCacheHelper"), "Set user data failed", th, new Object[0]);
        }
    }

    @Override // com.bytedance.bdtracker.u3
    public void a(String str) {
        AccountManager accountManager;
        this.f17936e.remove(str);
        try {
            Account account = this.f17935d;
            if (account != null && (accountManager = this.f17934c) != null) {
                accountManager.setUserData(account, str, null);
            }
        } catch (Throwable unused) {
        }
        u3 u3Var = this.f17986a;
        if (u3Var != null) {
            u3Var.a(str);
        }
    }
}
