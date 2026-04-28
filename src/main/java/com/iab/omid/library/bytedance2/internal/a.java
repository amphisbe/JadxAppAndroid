package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f20902f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.bytedance2.utils.f f20903a = new com.iab.omid.library.bytedance2.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f20904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f20906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20907e;

    private a(d dVar) {
        this.f20906d = dVar;
    }

    public static a a() {
        return f20902f;
    }

    private void c() {
        if (!this.f20905c || this.f20904b == null) {
            return;
        }
        Iterator<com.iab.omid.library.bytedance2.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f20904b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f20903a.a();
        Date date = this.f20904b;
        if (date == null || dateA.after(date)) {
            this.f20904b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f20905c) {
            return;
        }
        this.f20906d.a(context);
        this.f20906d.a(this);
        this.f20906d.e();
        this.f20907e = this.f20906d.c();
        this.f20905c = true;
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean z3) {
        if (!this.f20907e && z3) {
            d();
        }
        this.f20907e = z3;
    }
}
