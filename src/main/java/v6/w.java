package v6;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f38298g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f38299h = Pattern.quote("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c7.e f38300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f38301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P6.e f38303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f38304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C4527b f38305f;

    public w(Context context, String str, P6.e eVar, s sVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f38301b = context;
        this.f38302c = str;
        this.f38303d = eVar;
        this.f38304e = sVar;
        this.f38300a = new c7.e();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f38298g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final v b(boolean z3) {
        String str;
        w6.d.a(new Gb.k(7), w6.c.f38552h);
        P6.e eVar = this.f38303d;
        String str2 = null;
        if (z3) {
            try {
                str = ((P6.a) Tasks.await(((P6.d) eVar).e(), 10000L, TimeUnit.MILLISECONDS)).f6352a;
            } catch (Exception e2) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e2);
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.await(((P6.d) eVar).c(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", e10);
        }
        return new v(str2, str);
    }

    public final synchronized C4527b c() {
        String str;
        C4527b c4527b = this.f38305f;
        if (c4527b != null && (c4527b.f38212b != null || !this.f38304e.a())) {
            return this.f38305f;
        }
        s6.b bVar = s6.b.f37253a;
        bVar.f("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.f38301b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        bVar.f("Cached Firebase Installation ID: " + string);
        if (this.f38304e.a()) {
            v vVarB = b(false);
            bVar.f("Fetched Firebase Installation ID: " + vVarB.f38296a);
            if (vVarB.f38296a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                vVarB = new v(str, null);
            }
            if (Objects.equals(vVarB.f38296a, string)) {
                this.f38305f = new C4527b(sharedPreferences.getString("crashlytics.installation.id", null), vVarB.f38296a, vVarB.f38297b);
            } else {
                this.f38305f = new C4527b(a(sharedPreferences, vVarB.f38296a), vVarB.f38296a, vVarB.f38297b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f38305f = new C4527b(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f38305f = new C4527b(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        bVar.f("Install IDs: " + this.f38305f);
        return this.f38305f;
    }

    public final String d() {
        String str;
        c7.e eVar = this.f38300a;
        Context context = this.f38301b;
        synchronized (eVar) {
            try {
                if (eVar.f12178a == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    eVar.f12178a = installerPackageName;
                }
                str = "".equals(eVar.f12178a) ? null : eVar.f12178a;
            } finally {
            }
        }
        return str;
    }
}
