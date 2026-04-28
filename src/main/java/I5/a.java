package I5;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4032d;

    public /* synthetic */ a(Object obj, int i7, int i9, Object obj2) {
        this.f4029a = i9;
        this.f4031c = obj;
        this.f4032d = obj2;
        this.f4030b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4029a) {
            case 0:
                ((BottomSheetBehavior) this.f4032d).L((View) this.f4031c, this.f4030b, false);
                break;
            case 1:
                Intent intent = (Intent) this.f4032d;
                ((U1.g) this.f4031c).a(this.f4030b, intent);
                break;
            case 2:
                ((SystemForegroundService) this.f4032d).f10410d.notify(this.f4030b, (Notification) this.f4031c);
                break;
            case 3:
                ((TextView) this.f4031c).setTypeface((Typeface) this.f4032d, this.f4030b);
                break;
            default:
                ((o.g) this.f4032d).f35242b.onNavigationEvent(this.f4030b, (Bundle) this.f4031c);
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i7, Parcelable parcelable, int i9) {
        this.f4029a = i9;
        this.f4032d = obj;
        this.f4030b = i7;
        this.f4031c = parcelable;
    }

    public a(BottomSheetBehavior bottomSheetBehavior, View view, int i7) {
        this.f4029a = 0;
        this.f4032d = bottomSheetBehavior;
        this.f4031c = view;
        this.f4030b = i7;
    }
}
