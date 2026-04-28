package com.example.shortsky.model;

import J9.A;
import W9.p;
import android.text.style.AbsoluteSizeSpan;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import b7.InterfaceC0981b;
import com.applovin.impl.N;
import com.applovin.sdk.AppLovinEventTypes;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import h0.AbstractC3562a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import mb.e;
import mb.u;
import u3.InterfaceC4494a;
import w1.AbstractC4549a;
import y0.AbstractC4653o;
import y3.f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bµ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010\u001fJ\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020!¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020!¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u001d¢\u0006\u0004\b&\u0010\u001fJ\r\u0010'\u001a\u00020\u0003¢\u0006\u0004\b'\u0010\u001bJ\r\u0010(\u001a\u00020!¢\u0006\u0004\b(\u0010#J\r\u0010)\u001a\u00020!¢\u0006\u0004\b)\u0010#J\r\u0010*\u001a\u00020!¢\u0006\u0004\b*\u0010#J\r\u0010+\u001a\u00020!¢\u0006\u0004\b+\u0010#J\r\u0010,\u001a\u00020!¢\u0006\u0004\b,\u0010#J\r\u0010-\u001a\u00020!¢\u0006\u0004\b-\u0010#J\r\u0010.\u001a\u00020!¢\u0006\u0004\b.\u0010#J\r\u0010/\u001a\u00020!¢\u0006\u0004\b/\u0010#J\r\u00100\u001a\u00020!¢\u0006\u0004\b0\u0010#J\r\u00101\u001a\u00020!¢\u0006\u0004\b1\u0010#J\r\u00102\u001a\u00020!¢\u0006\u0004\b2\u0010#J\r\u00103\u001a\u00020!¢\u0006\u0004\b3\u0010#J\r\u00104\u001a\u00020!¢\u0006\u0004\b4\u0010#J\u001b\u00109\u001a\u0002082\n\u00107\u001a\u000605R\u000206H\u0016¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u0002082\n\u00107\u001a\u000605R\u000206H\u0016¢\u0006\u0004\b;\u0010:J\u0010\u0010<\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b<\u0010\u001bJ\u0010\u0010=\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b=\u0010\u001bJ\u0010\u0010>\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b>\u0010\u001bJ\u0010\u0010?\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b?\u0010\u001bJ\u0010\u0010@\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b@\u0010\u0019J\u0010\u0010A\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bA\u0010\u001bJ\u0010\u0010B\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bB\u0010\u001bJ\u0010\u0010C\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bC\u0010\u001bJ\u0010\u0010D\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bD\u0010\u001bJ\u0010\u0010E\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bE\u0010\u0019J\u0010\u0010F\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bF\u0010\u0019J\u0010\u0010G\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bG\u0010\u001bJ\u0010\u0010H\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bH\u0010\u0019J\u0010\u0010I\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bI\u0010\u001bJ\u0010\u0010J\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bJ\u0010\u001bJ\u001e\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\bK\u0010LJ¾\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bO\u0010\u001bJ\u0010\u0010P\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bP\u0010\u0019J\u001a\u0010S\u001a\u00020!2\b\u0010R\u001a\u0004\u0018\u00010QHÖ\u0003¢\u0006\u0004\bS\u0010TR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010U\u001a\u0004\bV\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010U\u001a\u0004\bW\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010U\u001a\u0004\bX\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010U\u001a\u0004\bY\u0010\u001bR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010Z\u001a\u0004\b[\u0010\u0019\"\u0004\b\\\u0010]R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010U\u001a\u0004\b^\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010U\u001a\u0004\b_\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010U\u001a\u0004\b`\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010U\u001a\u0004\ba\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010Z\u001a\u0004\bb\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Z\u001a\u0004\bc\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010U\u001a\u0004\bd\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010Z\u001a\u0004\be\u0010\u0019R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010U\u001a\u0004\bf\u0010\u001bR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bg\u0010\u001bR(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010h\u001a\u0004\bi\u0010LR*\u0010l\u001a\n\u0012\u0004\u0012\u00020k\u0018\u00010j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010r\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010U\u001a\u0004\bs\u0010\u001b\"\u0004\bt\u0010uR\"\u0010v\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010Z\u001a\u0004\bw\u0010\u0019\"\u0004\bx\u0010]R\"\u0010y\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010Z\u001a\u0004\bz\u0010\u0019\"\u0004\b{\u0010]R&\u0010|\u001a\u0004\u0018\u00010k8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R)\u0010\u0082\u0001\u001a\u0004\u0018\u00010k8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010}\u001a\u0005\b\u0083\u0001\u0010\u007f\"\u0006\b\u0084\u0001\u0010\u0081\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R(\u0010\u008c\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b\u008e\u0001\u0010#\"\u0006\b\u008f\u0001\u0010\u0090\u0001R,\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/example/shortsky/model/RewardTaskModel;", "Lh0/a;", "Lu3/a;", "", ScarConstants.TOKEN_ID_KEY, "renwuMing", "jianjie", "chongfuRenwu", "", "state", "reward", "baoshi", "jifen", "activeScore", NotificationCompat.CATEGORY_PROGRESS, "total", "finishedCondition", "subTaskCount", "tiaozhuan", "tanchuangLeixing", "", "peiZhi", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "watchScrollPosition", "()I", "watchBtnText", "()Ljava/lang/String;", "countTimeBtnText", "", "rewardStr", "()Ljava/lang/CharSequence;", "baoshiStr", "", "showBaoshi", "()Z", "showJifen", "showActiveScore", "activeScoreStr", "btnText", "undone", "done", "isVideoTask", "isLoginTask", "isEmailTask", "isInviteTask", "isFollowingTask", "isDramaTask", "isFireflyTask", "isDownloadsTask", "isInviteCode", "isHdTask", "isH5Task", "Lr3/b;", "Lr3/d;", "holder", "LJ9/A;", "onViewAttachedToWindow", "(Lr3/b;)V", "onViewDetachedFromWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/example/shortsky/model/RewardTaskModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTid", "getRenwuMing", "getJianjie", "getChongfuRenwu", "I", "getState", "setState", "(I)V", "getReward", "getBaoshi", "getJifen", "getActiveScore", "getProgress", "getTotal", "getFinishedCondition", "getSubTaskCount", "getTiaozhuan", "getTanchuangLeixing", "Ljava/util/Map;", "getPeiZhi", "", "Lcom/example/shortsky/model/WDReward;", "watchDramaRewardConfig", "Ljava/util/List;", "getWatchDramaRewardConfig", "()Ljava/util/List;", "setWatchDramaRewardConfig", "(Ljava/util/List;)V", "watchDramaCoinSum", "getWatchDramaCoinSum", "setWatchDramaCoinSum", "(Ljava/lang/String;)V", "watchGetPosition", "getWatchGetPosition", "setWatchGetPosition", "watchStartPosition", "getWatchStartPosition", "setWatchStartPosition", "wdRewardGet", "Lcom/example/shortsky/model/WDReward;", "getWdRewardGet", "()Lcom/example/shortsky/model/WDReward;", "setWdRewardGet", "(Lcom/example/shortsky/model/WDReward;)V", "wdRewardStart", "getWdRewardStart", "setWdRewardStart", "", "adEndTime", "J", "getAdEndTime", "()J", "setAdEndTime", "(J)V", "countTimeEnable", "Z", "getCountTimeEnable", "setCountTimeEnable", "(Z)V", "Ly3/f;", "interval", "Ly3/f;", "getInterval", "()Ly3/f;", "setInterval", "(Ly3/f;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRewardTaskModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardTaskModel.kt\ncom/example/shortsky/model/RewardTaskModel\n+ 2 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n*L\n1#1,266:1\n20#2,2:267\n*S KotlinDebug\n*F\n+ 1 RewardTaskModel.kt\ncom/example/shortsky/model/RewardTaskModel\n*L\n251#1:267,2\n*E\n"})
public final /* data */ class RewardTaskModel extends AbstractC3562a implements InterfaceC4494a {

    @InterfaceC0981b("active_score")
    private final String activeScore;
    private long adEndTime;

    @InterfaceC0981b("baoshi")
    private final String baoshi;

    @InterfaceC0981b("chongfu_renwu")
    private final String chongfuRenwu;
    private boolean countTimeEnable;

    @InterfaceC0981b("finished_condition")
    private final String finishedCondition;
    private f interval;

    @InterfaceC0981b("jianjie")
    private final String jianjie;

    @InterfaceC0981b("jifen")
    private final String jifen;

    @InterfaceC0981b("peizhi")
    private final Map<String, String> peiZhi;

    @InterfaceC0981b("wancheng_cishu")
    private final int progress;

    @InterfaceC0981b("renwu_ming")
    private final String renwuMing;

    @InterfaceC0981b("jinbi")
    private final String reward;

    @InterfaceC0981b("zhuangtai")
    private int state;

    @InterfaceC0981b("sub_task_count")
    private final int subTaskCount;

    @InterfaceC0981b("tanchuang_leixing")
    private final String tanchuangLeixing;

    @InterfaceC0981b("tiaohzuan")
    private final String tiaozhuan;

    @InterfaceC0981b("renwu_id")
    private final String tid;

    @InterfaceC0981b("zuiduo_cishu")
    private final int total;
    private String watchDramaCoinSum;
    private List<WDReward> watchDramaRewardConfig;
    private int watchGetPosition;
    private int watchStartPosition;
    private WDReward wdRewardGet;
    private WDReward wdRewardStart;

    public RewardTaskModel() {
        this(null, null, null, null, 0, null, null, null, null, 0, 0, null, 0, null, null, null, ExifInterface.COLOR_SPACE_UNCALIBRATED, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A onViewAttachedToWindow$lambda$2(RewardTaskModel this$0, f subscribe, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        this$0.notifyChange();
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A onViewAttachedToWindow$lambda$3(RewardTaskModel this$0, f finish, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        this$0.adEndTime = 0L;
        this$0.countTimeEnable = false;
        this$0.notifyChange();
        LiveEventBus.get("reward_refresh").post(0);
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object rewardStr$lambda$1(e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbsoluteSizeSpan(14, true);
    }

    public final CharSequence activeScoreStr() {
        return Z1.a.l("+", this.activeScore);
    }

    public final CharSequence baoshiStr() {
        return Z1.a.l("+", this.baoshi);
    }

    public final String btnText() {
        return this.adEndTime - System.currentTimeMillis() > 0 ? countTimeBtnText() : undone() ? isVideoTask() ? com.example.shortsky.common.language.e.a("button_watch") : com.example.shortsky.common.language.e.a("button_go") : done() ? com.example.shortsky.common.language.e.a("button_claim") : com.example.shortsky.common.language.e.a("button_finished");
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFinishedCondition() {
        return this.finishedCondition;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getSubTaskCount() {
        return this.subTaskCount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTiaozhuan() {
        return this.tiaozhuan;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTanchuangLeixing() {
        return this.tanchuangLeixing;
    }

    public final Map<String, String> component16() {
        return this.peiZhi;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRenwuMing() {
        return this.renwuMing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJianjie() {
        return this.jianjie;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChongfuRenwu() {
        return this.chongfuRenwu;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReward() {
        return this.reward;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBaoshi() {
        return this.baoshi;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getJifen() {
        return this.jifen;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActiveScore() {
        return this.activeScore;
    }

    public final RewardTaskModel copy(String tid, String renwuMing, String jianjie, String chongfuRenwu, int state, String reward, String baoshi, String jifen, String activeScore, int progress, int total, String finishedCondition, int subTaskCount, String tiaozhuan, String tanchuangLeixing, Map<String, String> peiZhi) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(renwuMing, "renwuMing");
        Intrinsics.checkNotNullParameter(jianjie, "jianjie");
        Intrinsics.checkNotNullParameter(chongfuRenwu, "chongfuRenwu");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(baoshi, "baoshi");
        Intrinsics.checkNotNullParameter(jifen, "jifen");
        Intrinsics.checkNotNullParameter(activeScore, "activeScore");
        Intrinsics.checkNotNullParameter(finishedCondition, "finishedCondition");
        Intrinsics.checkNotNullParameter(tiaozhuan, "tiaozhuan");
        Intrinsics.checkNotNullParameter(tanchuangLeixing, "tanchuangLeixing");
        return new RewardTaskModel(tid, renwuMing, jianjie, chongfuRenwu, state, reward, baoshi, jifen, activeScore, progress, total, finishedCondition, subTaskCount, tiaozhuan, tanchuangLeixing, peiZhi);
    }

    public final String countTimeBtnText() {
        if (this.adEndTime - System.currentTimeMillis() <= 0) {
            return "";
        }
        long jCurrentTimeMillis = (this.adEndTime - System.currentTimeMillis()) / ((long) 1000);
        long j = jCurrentTimeMillis / 60;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return AbstractC3879d.n(N.m("%02d", "format(...)", 1, new Object[]{Long.valueOf(j)}), ":", N.m("%02d", "format(...)", 1, new Object[]{Long.valueOf(jCurrentTimeMillis % 60)}));
    }

    public final boolean done() {
        return this.state == 1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardTaskModel)) {
            return false;
        }
        RewardTaskModel rewardTaskModel = (RewardTaskModel) other;
        return Intrinsics.areEqual(this.tid, rewardTaskModel.tid) && Intrinsics.areEqual(this.renwuMing, rewardTaskModel.renwuMing) && Intrinsics.areEqual(this.jianjie, rewardTaskModel.jianjie) && Intrinsics.areEqual(this.chongfuRenwu, rewardTaskModel.chongfuRenwu) && this.state == rewardTaskModel.state && Intrinsics.areEqual(this.reward, rewardTaskModel.reward) && Intrinsics.areEqual(this.baoshi, rewardTaskModel.baoshi) && Intrinsics.areEqual(this.jifen, rewardTaskModel.jifen) && Intrinsics.areEqual(this.activeScore, rewardTaskModel.activeScore) && this.progress == rewardTaskModel.progress && this.total == rewardTaskModel.total && Intrinsics.areEqual(this.finishedCondition, rewardTaskModel.finishedCondition) && this.subTaskCount == rewardTaskModel.subTaskCount && Intrinsics.areEqual(this.tiaozhuan, rewardTaskModel.tiaozhuan) && Intrinsics.areEqual(this.tanchuangLeixing, rewardTaskModel.tanchuangLeixing) && Intrinsics.areEqual(this.peiZhi, rewardTaskModel.peiZhi);
    }

    public final String getActiveScore() {
        return this.activeScore;
    }

    public final long getAdEndTime() {
        return this.adEndTime;
    }

    public final String getBaoshi() {
        return this.baoshi;
    }

    public final String getChongfuRenwu() {
        return this.chongfuRenwu;
    }

    public final boolean getCountTimeEnable() {
        return this.countTimeEnable;
    }

    public final String getFinishedCondition() {
        return this.finishedCondition;
    }

    public final f getInterval() {
        return this.interval;
    }

    public final String getJianjie() {
        return this.jianjie;
    }

    public final String getJifen() {
        return this.jifen;
    }

    public final Map<String, String> getPeiZhi() {
        return this.peiZhi;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getRenwuMing() {
        return this.renwuMing;
    }

    public final String getReward() {
        return this.reward;
    }

    public final int getState() {
        return this.state;
    }

    public final int getSubTaskCount() {
        return this.subTaskCount;
    }

    public final String getTanchuangLeixing() {
        return this.tanchuangLeixing;
    }

    public final String getTiaozhuan() {
        return this.tiaozhuan;
    }

    public final String getTid() {
        return this.tid;
    }

    public final int getTotal() {
        return this.total;
    }

    public final String getWatchDramaCoinSum() {
        return this.watchDramaCoinSum;
    }

    public final List<WDReward> getWatchDramaRewardConfig() {
        return this.watchDramaRewardConfig;
    }

    public final int getWatchGetPosition() {
        return this.watchGetPosition;
    }

    public final int getWatchStartPosition() {
        return this.watchStartPosition;
    }

    public final WDReward getWdRewardGet() {
        return this.wdRewardGet;
    }

    public final WDReward getWdRewardStart() {
        return this.wdRewardStart;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.subTaskCount, AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.total, com.mbridge.msdk.video.bt.component.e.a(this.progress, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.state, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.tid.hashCode() * 31, 31, this.renwuMing), 31, this.jianjie), 31, this.chongfuRenwu), 31), 31, this.reward), 31, this.baoshi), 31, this.jifen), 31, this.activeScore), 31), 31), 31, this.finishedCondition), 31), 31, this.tiaozhuan), 31, this.tanchuangLeixing);
        Map<String, String> map = this.peiZhi;
        return iF + (map == null ? 0 : map.hashCode());
    }

    public final boolean isDownloadsTask() {
        return u.g0(this.tid, "downloads", false);
    }

    public final boolean isDramaTask() {
        return u.g0(this.tid, "drama", false);
    }

    public final boolean isEmailTask() {
        return u.g0(this.tid, "email", false);
    }

    public final boolean isFireflyTask() {
        return u.g0(this.tid, "firefy", false);
    }

    public final boolean isFollowingTask() {
        return u.g0(this.tid, "following", false);
    }

    public final boolean isH5Task() {
        return u.g0(this.tid, "netbits1_h5", false);
    }

    public final boolean isHdTask() {
        return u.g0(this.tid, "interactive", false);
    }

    public final boolean isInviteCode() {
        return u.g0(this.tid, "invite_code", false);
    }

    public final boolean isInviteTask() {
        return u.g0(this.tid, "invite", false);
    }

    public final boolean isLoginTask() {
        return u.g0(this.tid, AppLovinEventTypes.USER_LOGGED_IN, false);
    }

    public final boolean isVideoTask() {
        return u.g0(this.tid, "videos", false);
    }

    @Override // u3.InterfaceC4494a
    public void onViewAttachedToWindow(r3.b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        long j = this.adEndTime;
        if (j > 0) {
            long jCurrentTimeMillis = j - System.currentTimeMillis();
            if (jCurrentTimeMillis > 0) {
                this.countTimeEnable = true;
                f fVar = new f(0L, TimeUnit.SECONDS, jCurrentTimeMillis / 1000, 16);
                final int i7 = 0;
                fVar.i(new p(this) { // from class: com.example.shortsky.model.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ RewardTaskModel f19252b;

                    {
                        this.f19252b = this;
                    }

                    @Override // W9.p
                    public final Object invoke(Object obj, Object obj2) {
                        f fVar2 = (f) obj;
                        Long l9 = (Long) obj2;
                        switch (i7) {
                            case 0:
                                return RewardTaskModel.onViewAttachedToWindow$lambda$2(this.f19252b, fVar2, l9.longValue());
                            default:
                                return RewardTaskModel.onViewAttachedToWindow$lambda$3(this.f19252b, fVar2, l9.longValue());
                        }
                    }
                });
                final int i9 = 1;
                fVar.e(new p(this) { // from class: com.example.shortsky.model.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ RewardTaskModel f19252b;

                    {
                        this.f19252b = this;
                    }

                    @Override // W9.p
                    public final Object invoke(Object obj, Object obj2) {
                        f fVar2 = (f) obj;
                        Long l9 = (Long) obj2;
                        switch (i9) {
                            case 0:
                                return RewardTaskModel.onViewAttachedToWindow$lambda$2(this.f19252b, fVar2, l9.longValue());
                            default:
                                return RewardTaskModel.onViewAttachedToWindow$lambda$3(this.f19252b, fVar2, l9.longValue());
                        }
                    }
                });
                fVar.h();
                this.interval = fVar;
            }
        }
    }

    @Override // u3.InterfaceC4494a
    public void onViewDetachedFromWindow(r3.b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f fVar = this.interval;
        if (fVar != null) {
            fVar.d();
        }
    }

    public final CharSequence rewardStr() {
        int i7 = this.total;
        if (i7 <= 0) {
            return Z1.a.l("+", this.reward);
        }
        return C8.a.u(AbstractC3879d.p(N.o(this.progress, "+", this.reward, " (", "/"), i7, ")"), AbstractC4549a.f("(", this.progress, "/", this.total, ")"), new W3.a(16));
    }

    public final void setAdEndTime(long j) {
        this.adEndTime = j;
    }

    public final void setCountTimeEnable(boolean z3) {
        this.countTimeEnable = z3;
    }

    public final void setInterval(f fVar) {
        this.interval = fVar;
    }

    public final void setState(int i7) {
        this.state = i7;
    }

    public final void setWatchDramaCoinSum(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.watchDramaCoinSum = str;
    }

    public final void setWatchDramaRewardConfig(List<WDReward> list) {
        this.watchDramaRewardConfig = list;
    }

    public final void setWatchGetPosition(int i7) {
        this.watchGetPosition = i7;
    }

    public final void setWatchStartPosition(int i7) {
        this.watchStartPosition = i7;
    }

    public final void setWdRewardGet(WDReward wDReward) {
        this.wdRewardGet = wDReward;
    }

    public final void setWdRewardStart(WDReward wDReward) {
        this.wdRewardStart = wDReward;
    }

    public final boolean showActiveScore() {
        return this.activeScore.length() > 0 && Integer.parseInt(this.activeScore) > 0;
    }

    public final boolean showBaoshi() {
        return this.baoshi.length() > 0 && Integer.parseInt(this.baoshi) > 0;
    }

    public final boolean showJifen() {
        return this.jifen.length() > 0 && Integer.parseInt(this.jifen) > 0;
    }

    public String toString() {
        String str = this.tid;
        String str2 = this.renwuMing;
        String str3 = this.jianjie;
        String str4 = this.chongfuRenwu;
        int i7 = this.state;
        String str5 = this.reward;
        String str6 = this.baoshi;
        String str7 = this.jifen;
        String str8 = this.activeScore;
        int i9 = this.progress;
        int i10 = this.total;
        String str9 = this.finishedCondition;
        int i11 = this.subTaskCount;
        String str10 = this.tiaozhuan;
        String str11 = this.tanchuangLeixing;
        Map<String, String> map = this.peiZhi;
        StringBuilder sbQ = Z1.a.q("RewardTaskModel(tid=", str, ", renwuMing=", str2, ", jianjie=");
        AbstractC3879d.w(sbQ, str3, ", chongfuRenwu=", str4, ", state=");
        AbstractC4653o.c(i7, ", reward=", str5, ", baoshi=", sbQ);
        AbstractC3879d.w(sbQ, str6, ", jifen=", str7, ", activeScore=");
        AbstractC3879d.u(i9, str8, ", progress=", ", total=", sbQ);
        AbstractC4653o.c(i10, ", finishedCondition=", str9, ", subTaskCount=", sbQ);
        AbstractC4653o.c(i11, ", tiaozhuan=", str10, ", tanchuangLeixing=", sbQ);
        sbQ.append(str11);
        sbQ.append(", peiZhi=");
        sbQ.append(map);
        sbQ.append(")");
        return sbQ.toString();
    }

    public final boolean undone() {
        return this.state == 0;
    }

    public final String watchBtnText() {
        return this.wdRewardGet != null ? com.example.shortsky.common.language.e.a("button_claim") : this.wdRewardStart == null ? com.example.shortsky.common.language.e.a("button_finished") : com.example.shortsky.common.language.e.a("watch_go");
    }

    public final int watchScrollPosition() {
        int i7;
        if (this.wdRewardGet == null || (i7 = this.watchGetPosition) < 0) {
            i7 = this.watchStartPosition;
        }
        int size = i7 - 1;
        List<WDReward> list = this.watchDramaRewardConfig;
        if (list == null) {
            return size;
        }
        if (size >= list.size()) {
            size = list.size() - 1;
        }
        if (size < 0) {
            size = 0;
        }
        return size + 3 >= list.size() ? list.size() - 1 : size;
    }

    public /* synthetic */ RewardTaskModel(String str, String str2, String str3, String str4, int i7, String str5, String str6, String str7, String str8, int i9, int i10, String str9, int i11, String str10, String str11, Map map, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? "" : str3, (i12 & 8) != 0 ? DataLoaderHelper.PRELOAD_DEFAULT_SCENE : str4, (i12 & 16) != 0 ? 0 : i7, (i12 & 32) != 0 ? "" : str5, (i12 & 64) != 0 ? "" : str6, (i12 & 128) != 0 ? "" : str7, (i12 & 256) != 0 ? "" : str8, (i12 & 512) != 0 ? 0 : i9, (i12 & 1024) != 0 ? 0 : i10, (i12 & 2048) != 0 ? DataLoaderHelper.PRELOAD_DEFAULT_SCENE : str9, (i12 & 4096) != 0 ? 0 : i11, (i12 & 8192) != 0 ? "" : str10, (i12 & 16384) != 0 ? DataLoaderHelper.PRELOAD_DEFAULT_SCENE : str11, (i12 & 32768) != 0 ? null : map);
    }

    public RewardTaskModel(String tid, String renwuMing, String jianjie, String chongfuRenwu, int i7, String reward, String baoshi, String jifen, String activeScore, int i9, int i10, String finishedCondition, int i11, String tiaozhuan, String tanchuangLeixing, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(renwuMing, "renwuMing");
        Intrinsics.checkNotNullParameter(jianjie, "jianjie");
        Intrinsics.checkNotNullParameter(chongfuRenwu, "chongfuRenwu");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(baoshi, "baoshi");
        Intrinsics.checkNotNullParameter(jifen, "jifen");
        Intrinsics.checkNotNullParameter(activeScore, "activeScore");
        Intrinsics.checkNotNullParameter(finishedCondition, "finishedCondition");
        Intrinsics.checkNotNullParameter(tiaozhuan, "tiaozhuan");
        Intrinsics.checkNotNullParameter(tanchuangLeixing, "tanchuangLeixing");
        this.tid = tid;
        this.renwuMing = renwuMing;
        this.jianjie = jianjie;
        this.chongfuRenwu = chongfuRenwu;
        this.state = i7;
        this.reward = reward;
        this.baoshi = baoshi;
        this.jifen = jifen;
        this.activeScore = activeScore;
        this.progress = i9;
        this.total = i10;
        this.finishedCondition = finishedCondition;
        this.subTaskCount = i11;
        this.tiaozhuan = tiaozhuan;
        this.tanchuangLeixing = tanchuangLeixing;
        this.peiZhi = map;
        this.watchDramaCoinSum = "";
    }
}
