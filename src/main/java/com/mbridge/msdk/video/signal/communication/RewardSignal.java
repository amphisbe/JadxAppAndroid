package com.mbridge.msdk.video.signal.communication;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.tools.u0;

/* JADX INFO: loaded from: classes3.dex */
public class RewardSignal extends BaseRewardSignal implements BaseIRewardCommunication {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f29969i = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f29970h = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29972b;

        public a(Object obj, String str) {
            this.f29971a = obj;
            this.f29972b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.getEndScreenInfo(this.f29971a, this.f29972b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29975b;

        public b(Object obj, String str) {
            this.f29974a = obj;
            this.f29975b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.install(this.f29974a, this.f29975b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29978b;

        public c(Object obj, String str) {
            this.f29977a = obj;
            this.f29978b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.notifyCloseBtn(this.f29977a, this.f29978b);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29981b;

        public d(Object obj, String str) {
            this.f29980a = obj;
            this.f29981b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.toggleCloseBtn(this.f29980a, this.f29981b);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29984b;

        public e(Object obj, String str) {
            this.f29983a = obj;
            this.f29984b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.getEndScreenInfo(this.f29983a, this.f29984b);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29987b;

        public f(Object obj, String str) {
            this.f29986a = obj;
            this.f29987b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.setOrientation(this.f29986a, this.f29987b);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29990b;

        public g(Object obj, String str) {
            this.f29989a = obj;
            this.f29990b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.handlerPlayableException(this.f29989a, this.f29990b);
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29993b;

        public h(Object obj, String str) {
            this.f29992a = obj;
            this.f29993b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardSignal.super.openURL(this.f29992a, this.f29993b);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        if (u0.h()) {
            super.getEndScreenInfo(obj, str);
        } else {
            this.f29970h.post(new a(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
        if (u0.h()) {
            super.handlerPlayableException(obj, str);
        } else {
            this.f29970h.post(new g(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void install(Object obj, String str) {
        if (u0.h()) {
            super.install(obj, str);
        } else {
            this.f29970h.post(new b(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
        if (u0.h()) {
            super.notifyCloseBtn(obj, str);
        } else {
            this.f29970h.post(new c(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void openURL(Object obj, String str) {
        if (u0.h()) {
            super.openURL(obj, str);
        } else {
            this.f29970h.post(new h(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void setOrientation(Object obj, String str) {
        if (u0.h()) {
            super.setOrientation(obj, str);
        } else {
            this.f29970h.post(new f(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        if (u0.h()) {
            super.toggleCloseBtn(obj, str);
        } else {
            this.f29970h.post(new d(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseRewardSignal, com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        if (u0.h()) {
            super.triggerCloseBtn(obj, str);
        } else {
            this.f29970h.post(new e(obj, str));
        }
    }
}
