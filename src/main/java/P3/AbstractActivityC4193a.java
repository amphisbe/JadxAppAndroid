package p3;

import C1.t;
import R0.G;
import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractActivityC4193a extends AppCompatActivity {
    public static void h(AbstractActivityC4193a abstractActivityC4193a, String message) {
        abstractActivityC4193a.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        Toast.makeText(abstractActivityC4193a.getApplicationContext(), message, 0).show();
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (com.facebook.appevents.i.f19518c == null) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            t tVarA = C1.k.a(applicationContext, ChuckerDatabase.class, "chucker.db");
            tVarA.f806l = false;
            tVarA.f807m = true;
            com.facebook.appevents.i.f19518c = new G((ChuckerDatabase) tVarA.b());
        }
    }
}
