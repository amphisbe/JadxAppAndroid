package com.mbridge.msdk.video.signal;

import android.app.Activity;
import com.mbridge.msdk.out.NativeListener;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public interface a extends e {

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0299a extends NativeListener.NativeTrackingListener {
        void a();

        void a(int i7, String str);

        void a(boolean z3);

        void onInitSuccess();
    }

    void a(int i7);

    void a(int i7, String str);

    void a(InterfaceC0299a interfaceC0299a);

    void a(String str);

    void a(boolean z3);

    boolean a();

    int b();

    void b(int i7);

    void b(boolean z3);

    String c();

    void c(int i7);

    int d();

    void d(int i7);

    String e();

    void e(int i7);

    String f(int i7);

    void f();

    String g();

    void g(int i7);

    void h();

    int i();

    void release();

    void setActivity(Activity activity);

    void setAdEvents(C4529a c4529a);

    void setAdSession(AbstractC4530b abstractC4530b);

    void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c cVar);

    void setUnitId(String str);

    void setVideoEvents(w7.b bVar);

    void setWebViewFront(int i7);
}
