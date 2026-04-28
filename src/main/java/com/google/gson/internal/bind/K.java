package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.C3520d;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes3.dex */
public final class K extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) throws C3520d {
        int iK;
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        c3517a.h();
        int i7 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (c3517a.Z() != EnumC3518b.f32365d) {
            String strQ = c3517a.Q();
            iK = c3517a.K();
            strQ.getClass();
            switch (strQ) {
                case "dayOfMonth":
                    i10 = iK;
                    break;
                case "minute":
                    i12 = iK;
                    break;
                case "second":
                    i13 = iK;
                    break;
                case "year":
                    i7 = iK;
                    break;
                case "month":
                    i9 = iK;
                    break;
                case "hourOfDay":
                    i11 = iK;
                    break;
            }
        }
        c3517a.n();
        return new GregorianCalendar(i7, i9, i10, i11, i12, i13);
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (((Calendar) obj) == null) {
            c3519c.q();
            return;
        }
        c3519c.k();
        c3519c.o("year");
        c3519c.I(r4.get(1));
        c3519c.o("month");
        c3519c.I(r4.get(2));
        c3519c.o("dayOfMonth");
        c3519c.I(r4.get(5));
        c3519c.o("hourOfDay");
        c3519c.I(r4.get(11));
        c3519c.o("minute");
        c3519c.I(r4.get(12));
        c3519c.o("second");
        c3519c.I(r4.get(13));
        c3519c.n();
    }
}
