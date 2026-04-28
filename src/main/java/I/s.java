package i;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class s extends I2.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33072c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f33073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f33074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, a2.f fVar) {
        super(vVar);
        this.f33073d = vVar;
        this.f33074e = fVar;
    }

    @Override // I2.b
    public final IntentFilter d() {
        switch (this.f33072c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // I2.b
    public final int e() {
        Location location;
        boolean z3;
        long j;
        switch (this.f33072c) {
            case 0:
                return ((PowerManager) this.f33074e).isPowerSaveMode() ? 2 : 1;
            default:
                a2.f fVar = (a2.f) this.f33074e;
                C3643E c3643e = (C3643E) fVar.f9078d;
                if (c3643e.f32969b <= System.currentTimeMillis()) {
                    Context context = (Context) fVar.f9076b;
                    int iE = C8.a.e(context, com.kuaishou.weapon.p0.g.f21397h);
                    Location lastKnownLocation = null;
                    LocationManager locationManager = (LocationManager) fVar.f9077c;
                    if (iE == 0) {
                        try {
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                        Location lastKnownLocation2 = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        location = lastKnownLocation2;
                    } else {
                        location = null;
                    }
                    if (C8.a.e(context, com.kuaishou.weapon.p0.g.f21396g) == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e10) {
                            Log.d("TwilightManager", "Failed to get last known location", e10);
                        }
                    }
                    if (lastKnownLocation == null || location == null ? lastKnownLocation != null : lastKnownLocation.getTime() > location.getTime()) {
                        location = lastKnownLocation;
                    }
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (C3642D.f32964d == null) {
                            C3642D.f32964d = new C3642D();
                        }
                        C3642D c3642d = C3642D.f32964d;
                        c3642d.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - SignalManager.TWENTY_FOUR_HOURS_MILLIS);
                        c3642d.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z3 = c3642d.f32967c == 1;
                        long j9 = c3642d.f32966b;
                        long j10 = c3642d.f32965a;
                        c3642d.a(location.getLatitude(), location.getLongitude(), SignalManager.TWENTY_FOUR_HOURS_MILLIS + jCurrentTimeMillis);
                        long j11 = c3642d.f32966b;
                        if (j9 == -1 || j10 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis <= j10) {
                                j11 = jCurrentTimeMillis > j9 ? j10 : j9;
                            }
                            j = j11 + 60000;
                        }
                        c3643e.f32968a = z3;
                        c3643e.f32969b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i7 = Calendar.getInstance().get(11);
                        if (i7 < 6 || i7 >= 22) {
                            z3 = true;
                        }
                    }
                    break;
                } else {
                    z3 = c3643e.f32968a;
                }
                return z3 ? 2 : 1;
        }
    }

    @Override // I2.b
    public final void k() {
        switch (this.f33072c) {
            case 0:
                this.f33073d.n(true, true);
                break;
            default:
                this.f33073d.n(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, Context context) {
        super(vVar);
        this.f33073d = vVar;
        this.f33074e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
