package O4;

import C1.x;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.v;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f6147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f6148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UUID f6149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f6151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x f6152f;

    public m(Long l9, Long l10) {
        UUID sessionId = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(sessionId, "randomUUID()");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f6147a = l9;
        this.f6148b = l10;
        this.f6149c = sessionId;
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(v.a()).edit();
        Long l9 = this.f6147a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l9 == null ? 0L : l9.longValue());
        Long l10 = this.f6148b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l10 != null ? l10.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f6150d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f6149c.toString());
        editorEdit.apply();
        x xVar = this.f6152f;
        if (xVar == null || xVar == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(v.a()).edit();
        editorEdit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", xVar.f829b);
        editorEdit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", xVar.f830c);
        editorEdit2.apply();
    }
}
