package com.mbridge.msdk.video.signal.communication;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class VideoCommunication extends BaseVideoCommunication {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f29995i = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29997b;

        public a(Object obj, String str) {
            this.f29996a = obj;
            this.f29997b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.progressBarOperate(this.f29996a, this.f29997b);
        }
    }

    public class a0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30000b;

        public a0(Object obj, String str) {
            this.f29999a = obj;
            this.f30000b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setViewRect(this.f29999a, this.f30000b);
        }
    }

    public class a1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30003b;

        public a1(Object obj, String str) {
            this.f30002a = obj;
            this.f30003b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerUpdateFrame(this.f30002a, this.f30003b);
        }
    }

    public class a2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30006b;

        public a2(Object obj, String str) {
            this.f30005a = obj;
            this.f30006b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getRewardUnitSetting(this.f30005a, this.f30006b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30009b;

        public b(Object obj, String str) {
            this.f30008a = obj;
            this.f30009b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getCurrentProgress(this.f30008a, this.f30009b);
        }
    }

    public class b0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30012b;

        public b0(Object obj, String str) {
            this.f30011a = obj;
            this.f30012b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.removeFromSuperView(this.f30011a, this.f30012b);
        }
    }

    public class b1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30015b;

        public b1(Object obj, String str) {
            this.f30014a = obj;
            this.f30015b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerMute(this.f30014a, this.f30015b);
        }
    }

    public class b2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30018b;

        public b2(Object obj, String str) {
            this.f30017a = obj;
            this.f30018b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getUnitSetting(this.f30017a, this.f30018b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30021b;

        public c(Object obj, String str) {
            this.f30020a = obj;
            this.f30021b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.showVideoClickView(this.f30020a, this.f30021b);
        }
    }

    public class c0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30024b;

        public c0(Object obj, String str) {
            this.f30023a = obj;
            this.f30024b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.appendSubView(this.f30023a, this.f30024b);
        }
    }

    public class c1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30027b;

        public c1(Object obj, String str) {
            this.f30026a = obj;
            this.f30027b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.showVideoLocation(this.f30026a, this.f30027b);
        }
    }

    public class c2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30030b;

        public c2(Object obj, String str) {
            this.f30029a = obj;
            this.f30030b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getEncryptPrice(this.f30029a, this.f30030b);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30033b;

        public d(Object obj, String str) {
            this.f30032a = obj;
            this.f30033b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setScaleFitXY(this.f30032a, this.f30033b);
        }
    }

    public class d0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30036b;

        public d0(Object obj, String str) {
            this.f30035a = obj;
            this.f30036b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.appendViewTo(this.f30035a, this.f30036b);
        }
    }

    public class d1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30039b;

        public d1(Object obj, String str) {
            this.f30038a = obj;
            this.f30039b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerUnmute(this.f30038a, this.f30039b);
        }
    }

    public class d2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30042b;

        public d2(Object obj, String str) {
            this.f30041a = obj;
            this.f30042b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.closeVideoOperte(this.f30041a, this.f30042b);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30045b;

        public e(Object obj, String str) {
            this.f30044a = obj;
            this.f30045b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.notifyCloseBtn(this.f30044a, this.f30045b);
        }
    }

    public class e0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30048b;

        public e0(Object obj, String str) {
            this.f30047a = obj;
            this.f30048b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.onlyAppendSubView(this.f30047a, this.f30048b);
        }
    }

    public class e1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30051b;

        public e1(Object obj, String str) {
            this.f30050a = obj;
            this.f30051b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerGetMuteState(this.f30050a, this.f30051b);
        }
    }

    public class e2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30054b;

        public e2(Object obj, String str) {
            this.f30053a = obj;
            this.f30054b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.progressOperate(this.f30053a, this.f30054b);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30057b;

        public f(Object obj, String str) {
            this.f30056a = obj;
            this.f30057b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.toggleCloseBtn(this.f30056a, this.f30057b);
        }
    }

    public class f0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30060b;

        public f0(Object obj, String str) {
            this.f30059a = obj;
            this.f30060b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.onlyAppendViewTo(this.f30059a, this.f30060b);
        }
    }

    public class f1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30063b;

        public f1(Object obj, String str) {
            this.f30062a = obj;
            this.f30063b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerSetSource(this.f30062a, this.f30063b);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30066b;

        public g(Object obj, String str) {
            this.f30065a = obj;
            this.f30066b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.handlerH5Exception(this.f30065a, this.f30066b);
        }
    }

    public class g0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30069b;

        public g0(Object obj, String str) {
            this.f30068a = obj;
            this.f30069b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.statistics(this.f30068a, this.f30069b);
        }
    }

    public class g1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30072b;

        public g1(Object obj, String str) {
            this.f30071a = obj;
            this.f30072b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerSetRenderType(this.f30071a, this.f30072b);
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30075b;

        public h(Object obj, String str) {
            this.f30074a = obj;
            this.f30075b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.isSystemResume(this.f30074a, this.f30075b);
        }
    }

    public class h0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30078b;

        public h0(Object obj, String str) {
            this.f30077a = obj;
            this.f30078b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.bringViewToFront(this.f30077a, this.f30078b);
        }
    }

    public class h1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30081b;

        public h1(Object obj, String str) {
            this.f30080a = obj;
            this.f30081b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.preloadSubPlayTemplateView(this.f30080a, this.f30081b);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30084b;

        public i(Object obj, String str) {
            this.f30083a = obj;
            this.f30084b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.readyStatus(this.f30083a, this.f30084b);
        }
    }

    public class i0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30087b;

        public i0(Object obj, String str) {
            this.f30086a = obj;
            this.f30087b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.hideView(this.f30086a, this.f30087b);
        }
    }

    public class i1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30090b;

        public i1(Object obj, String str) {
            this.f30089a = obj;
            this.f30090b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.closeAd(this.f30089a, this.f30090b);
        }
    }

    public class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30093b;

        public j(Object obj, String str) {
            this.f30092a = obj;
            this.f30093b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playVideoFinishOperate(this.f30092a, this.f30093b);
        }
    }

    public class j0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30096b;

        public j0(Object obj, String str) {
            this.f30095a = obj;
            this.f30096b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.showView(this.f30095a, this.f30096b);
        }
    }

    public class j1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30099b;

        public j1(Object obj, String str) {
            this.f30098a = obj;
            this.f30099b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.broadcast(this.f30098a, this.f30099b);
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30102b;

        public k(Object obj, String str) {
            this.f30101a = obj;
            this.f30102b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.init(this.f30101a, this.f30102b);
        }
    }

    public class k0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30105b;

        public k0(Object obj, String str) {
            this.f30104a = obj;
            this.f30105b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setViewBgColor(this.f30104a, this.f30105b);
        }
    }

    public class k1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30108b;

        public k1(Object obj, String str) {
            this.f30107a = obj;
            this.f30108b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.ivRewardAdsWithoutVideo(this.f30107a, this.f30108b);
        }
    }

    public class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30111b;

        public l(Object obj, String str) {
            this.f30110a = obj;
            this.f30111b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.openURL(this.f30110a, this.f30111b);
        }
    }

    public class l0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30114b;

        public l0(Object obj, String str) {
            this.f30113a = obj;
            this.f30114b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setViewAlpha(this.f30113a, this.f30114b);
        }
    }

    public class l1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30117b;

        public l1(Object obj, String str) {
            this.f30116a = obj;
            this.f30117b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setSubPlayTemplateInfo(this.f30116a, this.f30117b);
        }
    }

    public class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30120b;

        public m(Object obj, String str) {
            this.f30119a = obj;
            this.f30120b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.showAlertView(this.f30119a, this.f30120b);
        }
    }

    public class m0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30123b;

        public m0(Object obj, String str) {
            this.f30122a = obj;
            this.f30123b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setViewScale(this.f30122a, this.f30123b);
        }
    }

    public class m1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30126b;

        public m1(Object obj, String str) {
            this.f30125a = obj;
            this.f30126b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.webviewFireEvent(this.f30125a, this.f30126b);
        }
    }

    public class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30129b;

        public n(Object obj, String str) {
            this.f30128a = obj;
            this.f30129b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.closeWeb(this.f30128a, this.f30129b);
        }
    }

    public class n0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30132b;

        public n0(Object obj, String str) {
            this.f30131a = obj;
            this.f30132b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.insertViewAbove(this.f30131a, this.f30132b);
        }
    }

    public class n1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30135b;

        public n1(Object obj, String str) {
            this.f30134a = obj;
            this.f30135b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.soundOperate(this.f30134a, this.f30135b);
        }
    }

    public class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30138b;

        public o(Object obj, String str) {
            this.f30137a = obj;
            this.f30138b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getSDKInfo(this.f30137a, this.f30138b);
        }
    }

    public class o0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30141b;

        public o0(Object obj, String str) {
            this.f30140a = obj;
            this.f30141b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.insertViewBelow(this.f30140a, this.f30141b);
        }
    }

    public class o1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30144b;

        public o1(Object obj, String str) {
            this.f30143a = obj;
            this.f30144b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.increaseOfferFrequence(this.f30143a, this.f30144b);
        }
    }

    public class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30147b;

        public p(Object obj, String str) {
            this.f30146a = obj;
            this.f30147b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getFileInfo(this.f30146a, this.f30147b);
        }
    }

    public class p0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30150b;

        public p0(Object obj, String str) {
            this.f30149a = obj;
            this.f30150b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.onlyInsertViewAbove(this.f30149a, this.f30150b);
        }
    }

    public class p1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30153b;

        public p1(Object obj, String str) {
            this.f30152a = obj;
            this.f30153b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.handleNativeObject(this.f30152a, this.f30153b);
        }
    }

    public class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30156b;

        public q(Object obj, String str) {
            this.f30155a = obj;
            this.f30156b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.loadads(this.f30155a, this.f30156b);
        }
    }

    public class q0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30159b;

        public q0(Object obj, String str) {
            this.f30158a = obj;
            this.f30159b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.onlyInsertViewBelow(this.f30158a, this.f30159b);
        }
    }

    public class q1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30162b;

        public q1(Object obj, String str) {
            this.f30161a = obj;
            this.f30162b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.loadingResourceStatus(this.f30161a, this.f30162b);
        }
    }

    public class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30165b;

        public r(Object obj, String str) {
            this.f30164a = obj;
            this.f30165b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.reactDeveloper(this.f30164a, this.f30165b);
        }
    }

    public class r0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30168b;

        public r0(Object obj, String str) {
            this.f30167a = obj;
            this.f30168b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.triggerCloseBtn(this.f30167a, this.f30168b);
        }
    }

    public class r1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30171b;

        public r1(Object obj, String str) {
            this.f30170a = obj;
            this.f30171b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.createNativeEC(this.f30170a, this.f30171b);
        }
    }

    public class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30174b;

        public s(Object obj, String str) {
            this.f30173a = obj;
            this.f30174b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.reportUrls(this.f30173a, this.f30174b);
        }
    }

    public class s0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30177b;

        public s0(Object obj, String str) {
            this.f30176a = obj;
            this.f30177b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.webviewLoad(this.f30176a, this.f30177b);
        }
    }

    public class s1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30180b;

        public s1(Object obj, String str) {
            this.f30179a = obj;
            this.f30180b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.setCacheItem(this.f30179a, this.f30180b);
        }
    }

    public class t implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30183b;

        public t(Object obj, String str) {
            this.f30182a = obj;
            this.f30183b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.createWebview(this.f30182a, this.f30183b);
        }
    }

    public class t0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30186b;

        public t0(Object obj, String str) {
            this.f30185a = obj;
            this.f30186b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.webviewReload(this.f30185a, this.f30186b);
        }
    }

    public class t1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30189b;

        public t1(Object obj, String str) {
            this.f30188a = obj;
            this.f30189b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.removeCacheItem(this.f30188a, this.f30189b);
        }
    }

    public class u implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30192b;

        public u(Object obj, String str) {
            this.f30191a = obj;
            this.f30192b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.createView(this.f30191a, this.f30192b);
        }
    }

    public class u0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30195b;

        public u0(Object obj, String str) {
            this.f30194a = obj;
            this.f30195b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.webviewGoBack(this.f30194a, this.f30195b);
        }
    }

    public class u1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30198b;

        public u1(Object obj, String str) {
            this.f30197a = obj;
            this.f30198b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getAllCache(this.f30197a, this.f30198b);
        }
    }

    public class v implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30201b;

        public v(Object obj, String str) {
            this.f30200a = obj;
            this.f30201b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.click(this.f30200a, this.f30201b);
        }
    }

    public class v0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30204b;

        public v0(Object obj, String str) {
            this.f30203a = obj;
            this.f30204b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.webviewGoForward(this.f30203a, this.f30204b);
        }
    }

    public class v1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30207b;

        public v1(Object obj, String str) {
            this.f30206a = obj;
            this.f30207b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.clearAllCache(this.f30206a, this.f30207b);
        }
    }

    public class w implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30210b;

        public w(Object obj, String str) {
            this.f30209a = obj;
            this.f30210b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.createPlayerView(this.f30209a, this.f30210b);
        }
    }

    public class w0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30213b;

        public w0(Object obj, String str) {
            this.f30212a = obj;
            this.f30213b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerPlay(this.f30212a, this.f30213b);
        }
    }

    public class w1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30216b;

        public w1(Object obj, String str) {
            this.f30215a = obj;
            this.f30216b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getCutout(this.f30215a, this.f30216b);
        }
    }

    public class x implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30219b;

        public x(Object obj, String str) {
            this.f30218a = obj;
            this.f30219b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.createSubPlayTemplateView(this.f30218a, this.f30219b);
        }
    }

    public class x0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30222b;

        public x0(Object obj, String str) {
            this.f30221a = obj;
            this.f30222b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerPause(this.f30221a, this.f30222b);
        }
    }

    public class x1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30225b;

        public x1(Object obj, String str) {
            this.f30224a = obj;
            this.f30225b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getAppSetting(this.f30224a, this.f30225b);
        }
    }

    public class y implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30228b;

        public y(Object obj, String str) {
            this.f30227a = obj;
            this.f30228b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.destroyComponent(this.f30227a, this.f30228b);
        }
    }

    public class y0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30231b;

        public y0(Object obj, String str) {
            this.f30230a = obj;
            this.f30231b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerResume(this.f30230a, this.f30231b);
        }
    }

    public class y1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30234b;

        public y1(Object obj, String str) {
            this.f30233a = obj;
            this.f30234b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.videoOperate(this.f30233a, this.f30234b);
        }
    }

    public class z implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30237b;

        public z(Object obj, String str) {
            this.f30236a = obj;
            this.f30237b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getComponentOptions(this.f30236a, this.f30237b);
        }
    }

    public class z0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30240b;

        public z0(Object obj, String str) {
            this.f30239a = obj;
            this.f30240b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.playerStop(this.f30239a, this.f30240b);
        }
    }

    public class z1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30243b;

        public z1(Object obj, String str) {
            this.f30242a = obj;
            this.f30243b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoCommunication.super.getRewardSetting(this.f30242a, this.f30243b);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void appendSubView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.appendSubView(obj, str);
        } else {
            this.f29995i.post(new c0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void appendViewTo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.appendViewTo(obj, str);
        } else {
            this.f29995i.post(new d0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void bringViewToFront(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.bringViewToFront(obj, str);
        } else {
            this.f29995i.post(new h0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void broadcast(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.broadcast(obj, str);
        } else {
            this.f29995i.post(new j1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void clearAllCache(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.clearAllCache(obj, str);
        } else {
            this.f29995i.post(new v1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void click(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.click(obj, str);
        } else {
            this.f29995i.post(new v(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeAd(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.closeAd(obj, str);
        } else {
            this.f29995i.post(new i1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeVideoOperte(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.closeVideoOperte(obj, str);
        } else {
            this.f29995i.post(new d2(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeWeb(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.closeWeb(obj, str);
            return;
        }
        this.f29995i.post(new n(obj, str));
        com.mbridge.msdk.foundation.tools.p0.b("JS-Video-Brigde", "type" + str);
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createNativeEC(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.createNativeEC(obj, str);
        } else {
            this.f29995i.post(new r1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createPlayerView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.createPlayerView(obj, str);
        } else {
            this.f29995i.post(new w(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createSubPlayTemplateView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.createSubPlayTemplateView(obj, str);
        } else {
            this.f29995i.post(new x(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.createView(obj, str);
        } else {
            this.f29995i.post(new u(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createWebview(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.createWebview(obj, str);
        } else {
            this.f29995i.post(new t(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void destroyComponent(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.destroyComponent(obj, str);
        } else {
            this.f29995i.post(new y(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getAllCache(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getAllCache(obj, str);
        } else {
            this.f29995i.post(new u1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getAppSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getAppSetting(obj, str);
        } else {
            this.f29995i.post(new x1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getComponentOptions(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getComponentOptions(obj, str);
        } else {
            this.f29995i.post(new z(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getCurrentProgress(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getCurrentProgress(obj, str);
        } else {
            this.f29995i.post(new b(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getCutout(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getCutout(obj, str);
        } else {
            this.f29995i.post(new w1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getEncryptPrice(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getEncryptPrice(obj, str);
        } else {
            this.f29995i.post(new c2(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getFileInfo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getFileInfo(obj, str);
        } else {
            this.f29995i.post(new p(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getRewardSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getRewardSetting(obj, str);
        } else {
            this.f29995i.post(new z1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getRewardUnitSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getRewardUnitSetting(obj, str);
        } else {
            this.f29995i.post(new a2(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getSDKInfo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getSDKInfo(obj, str);
        } else {
            this.f29995i.post(new o(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getUnitSetting(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.getUnitSetting(obj, str);
        } else {
            this.f29995i.post(new b2(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void handleNativeObject(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.handleNativeObject(obj, str);
        } else {
            this.f29995i.post(new p1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void handlerH5Exception(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.handlerH5Exception(obj, str);
        } else {
            this.f29995i.post(new g(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void hideView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.hideView(obj, str);
        } else {
            this.f29995i.post(new i0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void increaseOfferFrequence(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.increaseOfferFrequence(obj, str);
        } else {
            this.f29995i.post(new o1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void init(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.init(obj, str);
        } else {
            this.f29995i.post(new k(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void insertViewAbove(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.insertViewAbove(obj, str);
        } else {
            this.f29995i.post(new n0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void insertViewBelow(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.insertViewBelow(obj, str);
        } else {
            this.f29995i.post(new o0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void isSystemResume(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.isSystemResume(obj, str);
        } else {
            this.f29995i.post(new h(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.ivRewardAdsWithoutVideo(obj, str);
        } else {
            this.f29995i.post(new k1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void loadads(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.loadads(obj, str);
        } else {
            this.f29995i.post(new q(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void loadingResourceStatus(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.loadingResourceStatus(obj, str);
        } else {
            this.f29995i.post(new q1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void notifyCloseBtn(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.notifyCloseBtn(obj, str);
        } else {
            this.f29995i.post(new e(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyAppendSubView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.onlyAppendSubView(obj, str);
        } else {
            this.f29995i.post(new e0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyAppendViewTo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.onlyAppendViewTo(obj, str);
        } else {
            this.f29995i.post(new f0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyInsertViewAbove(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.onlyInsertViewAbove(obj, str);
        } else {
            this.f29995i.post(new p0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyInsertViewBelow(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.onlyInsertViewBelow(obj, str);
        } else {
            this.f29995i.post(new q0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void openURL(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.openURL(obj, str);
        } else {
            this.f29995i.post(new l(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playVideoFinishOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playVideoFinishOperate(obj, str);
        } else {
            this.f29995i.post(new j(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerGetMuteState(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerGetMuteState(obj, str);
        } else {
            this.f29995i.post(new e1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerMute(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerMute(obj, str);
        } else {
            this.f29995i.post(new b1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerPause(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerPause(obj, str);
        } else {
            this.f29995i.post(new x0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerPlay(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerPlay(obj, str);
        } else {
            this.f29995i.post(new w0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerResume(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerResume(obj, str);
        } else {
            this.f29995i.post(new y0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerSetRenderType(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerSetRenderType(obj, str);
        } else {
            this.f29995i.post(new g1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerSetSource(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerSetSource(obj, str);
        } else {
            this.f29995i.post(new f1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerStop(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerStop(obj, str);
        } else {
            this.f29995i.post(new z0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerUnmute(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerUnmute(obj, str);
        } else {
            this.f29995i.post(new d1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerUpdateFrame(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.playerUpdateFrame(obj, str);
        } else {
            this.f29995i.post(new a1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void preloadSubPlayTemplateView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.preloadSubPlayTemplateView(obj, str);
        } else {
            this.f29995i.post(new h1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void progressBarOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.progressBarOperate(obj, str);
        } else {
            this.f29995i.post(new a(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void progressOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.progressOperate(obj, str);
        } else {
            this.f29995i.post(new e2(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reactDeveloper(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.reactDeveloper(obj, str);
        } else {
            this.f29995i.post(new r(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void readyStatus(Object obj, String str) {
        com.mbridge.msdk.foundation.tools.p0.c("JS-Video-Brigde", "VIDEOBridge readyStatus");
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.readyStatus(obj, str);
        } else {
            this.f29995i.post(new i(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void removeCacheItem(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.removeCacheItem(obj, str);
        } else {
            this.f29995i.post(new t1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void removeFromSuperView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.removeFromSuperView(obj, str);
        } else {
            this.f29995i.post(new b0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reportUrls(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.reportUrls(obj, str);
        } else {
            this.f29995i.post(new s(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setCacheItem(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setCacheItem(obj, str);
        } else {
            this.f29995i.post(new s1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setScaleFitXY(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setScaleFitXY(obj, str);
        } else {
            this.f29995i.post(new d(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setSubPlayTemplateInfo(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setSubPlayTemplateInfo(obj, str);
        } else {
            this.f29995i.post(new l1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewAlpha(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setViewAlpha(obj, str);
        } else {
            this.f29995i.post(new l0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewBgColor(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setViewBgColor(obj, str);
        } else {
            this.f29995i.post(new k0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewRect(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setViewRect(obj, str);
        } else {
            this.f29995i.post(new a0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewScale(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.setViewScale(obj, str);
        } else {
            this.f29995i.post(new m0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showAlertView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.showAlertView(obj, str);
        } else {
            this.f29995i.post(new m(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showVideoClickView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.showVideoClickView(obj, str);
        } else {
            this.f29995i.post(new c(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showVideoLocation(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.showVideoLocation(obj, str);
        } else {
            this.f29995i.post(new c1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showView(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.showView(obj, str);
        } else {
            this.f29995i.post(new j0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void soundOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.soundOperate(obj, str);
        } else {
            this.f29995i.post(new n1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void statistics(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.statistics(obj, str);
        } else {
            this.f29995i.post(new g0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void toggleCloseBtn(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.toggleCloseBtn(obj, str);
        } else {
            this.f29995i.post(new f(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void triggerCloseBtn(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.triggerCloseBtn(obj, str);
        } else {
            this.f29995i.post(new r0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void videoOperate(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.videoOperate(obj, str);
        } else {
            this.f29995i.post(new y1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewFireEvent(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.webviewFireEvent(obj, str);
        } else {
            this.f29995i.post(new m1(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewGoBack(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.webviewGoBack(obj, str);
        } else {
            this.f29995i.post(new u0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewGoForward(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.webviewGoForward(obj, str);
        } else {
            this.f29995i.post(new v0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewLoad(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.webviewLoad(obj, str);
        } else {
            this.f29995i.post(new s0(obj, str));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseVideoCommunication, com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewReload(Object obj, String str) {
        if (com.mbridge.msdk.foundation.tools.u0.h()) {
            super.webviewReload(obj, str);
        } else {
            this.f29995i.post(new t0(obj, str));
        }
    }
}
