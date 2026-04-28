package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.e;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f12970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.apm.insight.e.a.b f12971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f12972c;

    private a() {
    }

    public static a a() {
        if (f12970a == null) {
            synchronized (a.class) {
                try {
                    if (f12970a == null) {
                        f12970a = new a();
                    }
                } finally {
                }
            }
        }
        return f12970a;
    }

    private void b() {
        if (this.f12971b == null) {
            a(e.g());
        }
    }

    public final synchronized void a(Context context) {
        try {
            this.f12972c = new b(context).getWritableDatabase();
        } finally {
        }
        this.f12971b = new com.apm.insight.e.a.b();
    }

    public final synchronized void a(com.apm.insight.d.a aVar) {
        b();
        com.apm.insight.e.a.b bVar = this.f12971b;
        if (bVar != null) {
            bVar.a(this.f12972c, aVar);
        }
    }

    public final synchronized boolean a(String str) {
        b();
        com.apm.insight.e.a.b bVar = this.f12971b;
        if (bVar == null) {
            return false;
        }
        return bVar.a(this.f12972c, str);
    }
}
