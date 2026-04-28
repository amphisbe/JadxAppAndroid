package com.kwai.network.a;

import android.content.Context;
import android.view.Surface;
import com.kuaishou.commercial.utility.ioc.interfaces.Service;

/* JADX INFO: loaded from: classes3.dex */
public interface b0 extends Service {

    public interface a {

        /* JADX INFO: renamed from: com.kwai.network.a.b0$a$a, reason: collision with other inner class name */
        public interface InterfaceC0194a {
        }

        public interface b {
            void a(a aVar);
        }

        public interface c {
            boolean a(a aVar, int i7, int i9);
        }

        public interface d {
        }

        public interface e {
            void a(a aVar);
        }

        public interface f {
            void a(a aVar);
        }

        public interface g {
            void a(a aVar, int i7, int i9, int i10, int i11);
        }

        public interface h {
        }

        void a(float f5, float f10);

        void a(long j);

        void a(Surface surface);

        boolean a();

        void b();

        int c();

        void d();

        long e();

        int f();

        long g();

        void release();

        void start();
    }

    @Deprecated
    a a(Context context);
}
