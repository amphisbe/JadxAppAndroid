package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Comparable, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new C0827b(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f20256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f20262g;

    public o(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = x.b(calendar);
        this.f20256a = calendarB;
        this.f20257b = calendarB.get(2);
        this.f20258c = calendarB.get(1);
        this.f20259d = calendarB.getMaximum(7);
        this.f20260e = calendarB.getActualMaximum(5);
        this.f20261f = calendarB.getTimeInMillis();
    }

    public static o a(int i7, int i9) {
        Calendar calendarD = x.d(null);
        calendarD.set(1, i7);
        calendarD.set(2, i9);
        return new o(calendarD);
    }

    public static o b(long j) {
        Calendar calendarD = x.d(null);
        calendarD.setTimeInMillis(j);
        return new o(calendarD);
    }

    public final String c() {
        if (this.f20262g == null) {
            this.f20262g = x.a("yMMMM", Locale.getDefault()).format(new Date(this.f20256a.getTimeInMillis()));
        }
        return this.f20262g;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f20256a.compareTo(((o) obj).f20256a);
    }

    public final int d(o oVar) {
        if (!(this.f20256a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (oVar.f20257b - this.f20257b) + ((oVar.f20258c - this.f20258c) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f20257b == oVar.f20257b && this.f20258c == oVar.f20258c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20257b), Integer.valueOf(this.f20258c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f20258c);
        parcel.writeInt(this.f20257b);
    }
}
