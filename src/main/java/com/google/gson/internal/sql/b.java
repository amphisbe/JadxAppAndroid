package com.google.gson.internal.sql;

import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.o;
import com.google.gson.y;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f20633b = new I() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter$1
        @Override // com.google.gson.I
        public final H create(o oVar, C3471a c3471a) {
            if (c3471a.f31913a == Time.class) {
                return new b(0);
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f20634a;

    public /* synthetic */ b(int i7) {
        this();
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        Time time;
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        String strX = c3517a.X();
        synchronized (this) {
            TimeZone timeZone = this.f20634a.getTimeZone();
            try {
                try {
                    time = new Time(this.f20634a.parse(strX).getTime());
                } catch (ParseException e2) {
                    throw new y("Failed parsing '" + strX + "' as SQL Time; at path " + c3517a.s(), e2);
                }
            } finally {
                this.f20634a.setTimeZone(timeZone);
            }
        }
        return time;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            c3519c.q();
            return;
        }
        synchronized (this) {
            str = this.f20634a.format((Date) time);
        }
        c3519c.Q(str);
    }

    private b() {
        this.f20634a = new SimpleDateFormat("hh:mm:ss a");
    }
}
