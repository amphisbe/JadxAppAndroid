package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.formal.shortsky.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f20207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20209c;

    public e() {
        Calendar calendarD = x.d(null);
        this.f20207a = calendarD;
        this.f20208b = calendarD.getMaximum(7);
        this.f20209c = calendarD.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f20208b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        int i9 = this.f20208b;
        if (i7 >= i9) {
            return null;
        }
        int i10 = i7 + this.f20209c;
        if (i10 > i9) {
            i10 -= i9;
        }
        return Integer.valueOf(i10);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i9 = i7 + this.f20209c;
        int i10 = this.f20208b;
        if (i9 > i10) {
            i9 -= i10;
        }
        Calendar calendar = this.f20207a;
        calendar.set(7, i9);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public e(int i7) {
        Calendar calendarD = x.d(null);
        this.f20207a = calendarD;
        this.f20208b = calendarD.getMaximum(7);
        this.f20209c = i7;
    }
}
