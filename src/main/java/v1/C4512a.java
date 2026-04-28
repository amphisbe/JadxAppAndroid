package v1;

import android.os.ext.SdkExtensions;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: renamed from: v1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4512a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4512a f38069a = new C4512a();

    public final int a() {
        return SdkExtensions.getExtensionVersion(TTVideoEngineInterface.PLAYER_TIME_BASE);
    }
}
