package n6;

import J9.j;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import p6.InterfaceC4215d;
import t6.InterfaceC4444a;

/* JADX INFO: renamed from: n6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4034b implements InterfaceC4215d, h7.d, InterfaceC4444a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C4034b f35011a;

    public static void b(Context context, int i7) {
        Intrinsics.checkNotNullParameter(context, "context");
        j[] jVarArr = (j[]) Arrays.copyOf(new j[]{new j("parentId", Integer.valueOf(i7))}, 1);
        Intent intent = new Intent(context, (Class<?>) SubmitFeedbackActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    @Override // p6.InterfaceC4215d
    public Object a(Ba.d dVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(dVar);
    }

    @Override // t6.InterfaceC4444a
    public void c(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e2, code lost:
    
        r4 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    @Override // h7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k7.C3783b i(java.lang.String r25, int r26, java.util.EnumMap r27) throws h7.e {
        /*
            Method dump skipped, instruction units count: 2096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n6.C4034b.i(java.lang.String, int, java.util.EnumMap):k7.b");
    }
}
