package com.google.gson.internal.bind;

import d7.AbstractC3323a;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.gson.internal.bind.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3035d extends com.google.gson.H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.I f20580c = new com.google.gson.I() { // from class: com.google.gson.internal.bind.DefaultDateTypeAdapter$1
        @Override // com.google.gson.I
        public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
            if (c3471a.f31913a == Date.class) {
                return new C3035d(AbstractC3034c.f20578b, 2, 2);
            }
            return null;
        }

        public final String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3034c f20581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f20582b;

    public C3035d(AbstractC3034c abstractC3034c, int i7, int i9) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        this.f20582b = arrayList;
        Objects.requireNonNull(abstractC3034c);
        this.f20581a = abstractC3034c;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i7, i9, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i7, i9));
        }
        if (c7.g.f12185a >= 9) {
            StringBuilder sb2 = new StringBuilder();
            if (i7 == 0) {
                str = "EEEE, MMMM d, yyyy";
            } else if (i7 == 1) {
                str = "MMMM d, yyyy";
            } else if (i7 == 2) {
                str = "MMM d, yyyy";
            } else {
                if (i7 != 3) {
                    throw new IllegalArgumentException(AbstractC3879d.k(i7, "Unknown DateFormat style: "));
                }
                str = "M/d/yy";
            }
            sb2.append(str);
            sb2.append(" ");
            if (i9 == 0 || i9 == 1) {
                str2 = "h:mm:ss a z";
            } else if (i9 == 2) {
                str2 = "h:mm:ss a";
            } else {
                if (i9 != 3) {
                    throw new IllegalArgumentException(AbstractC3879d.k(i9, "Unknown DateFormat style: "));
                }
                str2 = "h:mm a";
            }
            sb2.append(str2);
            arrayList.add(new SimpleDateFormat(sb2.toString(), locale));
        }
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        Date dateB;
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        String strX = c3517a.X();
        synchronized (this.f20582b) {
            try {
                Iterator it = this.f20582b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            dateB = AbstractC3323a.b(strX, new ParsePosition(0));
                            break;
                        } catch (ParseException e2) {
                            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Failed parsing '", strX, "' as Date; at path ");
                            sbK.append(c3517a.s());
                            throw new com.google.gson.y(sbK.toString(), e2);
                        }
                    }
                    DateFormat dateFormat = (DateFormat) it.next();
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            dateB = dateFormat.parse(strX);
                            break;
                        } catch (ParseException unused) {
                            dateFormat.setTimeZone(timeZone);
                        }
                    } finally {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f20581a.b(dateB);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.f20582b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            c3519c.q();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f20582b.get(0);
        synchronized (this.f20582b) {
            str = dateFormat.format(date);
        }
        c3519c.Q(str);
    }
}
