package com.google.gson.internal.sql;

import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.o;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f20635b = new I() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter$1
        @Override // com.google.gson.I
        public final H create(o oVar, C3471a c3471a) {
            if (c3471a.f31913a != Timestamp.class) {
                return null;
            }
            oVar.getClass();
            return new c(oVar.d(new C3471a(Date.class)));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f20636a;

    public c(H h9) {
        this.f20636a = h9;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        Date date = (Date) this.f20636a.read(c3517a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) {
        this.f20636a.write(c3519c, (Timestamp) obj);
    }
}
