package com.example.shortsky;

import E4.b0;
import E4.l0;
import K9.w;
import T3.l;
import T3.u;
import T3.v;
import T3.x;
import T3.y;
import android.content.Context;
import android.provider.Settings;
import ba.z;
import com.applovin.impl.N;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.example.shortsky.ad.data.AdConfigKvData;
import com.example.shortsky.data.ChannelInfo;
import com.example.shortsky.data.HomeDialogListData;
import com.example.shortsky.data.NewerGiftData;
import com.example.shortsky.data.RenWuCountTimeData;
import com.example.shortsky.data.SearchHistoryData;
import com.example.shortsky.data.ShareData;
import com.example.shortsky.data.UpgradeData;
import com.example.shortsky.data.UserData;
import com.example.shortsky.data.VpnEmulatorRule;
import com.example.shortsky.model.DayWatchModel;
import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.PlayingAdModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.model.VideoRewardRecordModel;
import com.hjq.language.MultiLanguages;
import com.just.agentweb.DefaultWebClient;
import com.ss.ttm.player.MediaFormat;
import f4.U;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0012J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010#R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010,\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00105\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R+\u0010=\u001a\u0002072\u0006\u00102\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00104\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R/\u0010D\u001a\u0004\u0018\u00010>2\b\u00102\u001a\u0004\u0018\u00010>8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00104\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010F\u001a\b\u0012\u0004\u0012\u00020\t0E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR/\u0010P\u001a\u0004\u0018\u00010\t2\b\u00102\u001a\u0004\u0018\u00010\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u00104\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u000fR+\u0010T\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u00104\u001a\u0004\bR\u0010\u0012\"\u0004\bS\u0010!R/\u0010[\u001a\u0004\u0018\u00010U2\b\u00102\u001a\u0004\u0018\u00010U8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u00104\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010`\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u00104\u001a\u0004\b]\u0010\u001b\"\u0004\b^\u0010_R$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR+\u0010k\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bh\u00104\u001a\u0004\bi\u0010\u0012\"\u0004\bj\u0010!R+\u0010o\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bl\u00104\u001a\u0004\bm\u0010/\"\u0004\bn\u00101R+\u0010s\u001a\u0002072\u0006\u00102\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bp\u00104\u001a\u0004\bq\u0010:\"\u0004\br\u0010<R+\u0010w\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u00104\u001a\u0004\bu\u0010\u0012\"\u0004\bv\u0010!R+\u0010{\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u00104\u001a\u0004\by\u0010\u0012\"\u0004\bz\u0010!R+\u0010\u007f\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u00104\u001a\u0004\b}\u0010\u0012\"\u0004\b~\u0010!R/\u0010\u0083\u0001\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0080\u0001\u00104\u001a\u0005\b\u0081\u0001\u0010\u001b\"\u0005\b\u0082\u0001\u0010_R'\u0010\u0084\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010:\"\u0005\b\u0087\u0001\u0010<R&\u0010\u0088\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010#\u001a\u0005\b\u0089\u0001\u0010\u0012\"\u0005\b\u008a\u0001\u0010!R/\u0010\u008e\u0001\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008b\u0001\u00104\u001a\u0005\b\u008c\u0001\u0010/\"\u0005\b\u008d\u0001\u00101R/\u0010\u0092\u0001\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008f\u0001\u00104\u001a\u0005\b\u0090\u0001\u0010/\"\u0005\b\u0091\u0001\u00101R/\u0010\u0096\u0001\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0093\u0001\u00104\u001a\u0005\b\u0094\u0001\u0010\u0012\"\u0005\b\u0095\u0001\u0010!R/\u0010\u009a\u0001\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0097\u0001\u00104\u001a\u0005\b\u0098\u0001\u0010/\"\u0005\b\u0099\u0001\u00101R/\u0010\u009e\u0001\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009b\u0001\u00104\u001a\u0005\b\u009c\u0001\u0010/\"\u0005\b\u009d\u0001\u00101R3\u0010¥\u0001\u001a\u00030\u009f\u00012\u0007\u00102\u001a\u00030\u009f\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b \u0001\u00104\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R3\u0010¬\u0001\u001a\u00030¦\u00012\u0007\u00102\u001a\u00030¦\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b§\u0001\u00104\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R7\u0010³\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\t\u00102\u001a\u0005\u0018\u00010\u00ad\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b®\u0001\u00104\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R3\u0010º\u0001\u001a\u00030´\u00012\u0007\u00102\u001a\u00030´\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bµ\u0001\u00104\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R3\u0010Á\u0001\u001a\u00030»\u00012\u0007\u00102\u001a\u00030»\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b¼\u0001\u00104\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R3\u0010È\u0001\u001a\u00030Â\u00012\u0007\u00102\u001a\u00030Â\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÃ\u0001\u00104\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R3\u0010Ï\u0001\u001a\u00030É\u00012\u0007\u00102\u001a\u00030É\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÊ\u0001\u00104\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R/\u0010Ó\u0001\u001a\u0002072\u0006\u00102\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÐ\u0001\u00104\u001a\u0005\bÑ\u0001\u0010:\"\u0005\bÒ\u0001\u0010<R,\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R*\u0010Ü\u0001\u001a\u00030Û\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R*\u0010ã\u0001\u001a\u00030â\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R&\u0010é\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bé\u0001\u0010#\u001a\u0005\bê\u0001\u0010\u0012\"\u0005\bë\u0001\u0010!R&\u0010ì\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bì\u0001\u0010-\u001a\u0005\bí\u0001\u0010/\"\u0005\bî\u0001\u00101R&\u0010ï\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bï\u0001\u0010-\u001a\u0005\bð\u0001\u0010/\"\u0005\bñ\u0001\u00101R'\u0010ò\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bò\u0001\u0010\u0085\u0001\u001a\u0005\bó\u0001\u0010:\"\u0005\bô\u0001\u0010<R/\u0010ø\u0001\u001a\u0002072\u0006\u00102\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bõ\u0001\u00104\u001a\u0005\bö\u0001\u0010:\"\u0005\b÷\u0001\u0010<R/\u0010ü\u0001\u001a\u0002072\u0006\u00102\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bù\u0001\u00104\u001a\u0005\bú\u0001\u0010:\"\u0005\bû\u0001\u0010<R,\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002\"\u0006\b\u0082\u0002\u0010\u0083\u0002R&\u0010\u0084\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0002\u0010-\u001a\u0005\b\u0084\u0002\u0010/\"\u0005\b\u0085\u0002\u00101R/\u0010\u0089\u0002\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0086\u0002\u00104\u001a\u0005\b\u0087\u0002\u0010\u001b\"\u0005\b\u0088\u0002\u0010_R/\u0010\u008d\u0002\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008a\u0002\u00104\u001a\u0005\b\u008b\u0002\u0010/\"\u0005\b\u008c\u0002\u00101R/\u0010\u0091\u0002\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008e\u0002\u00104\u001a\u0005\b\u008f\u0002\u0010/\"\u0005\b\u0090\u0002\u00101R/\u0010\u0095\u0002\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0002\u00104\u001a\u0005\b\u0093\u0002\u0010\u0012\"\u0005\b\u0094\u0002\u0010!R7\u0010\u009c\u0002\u001a\u0005\u0018\u00010\u0096\u00022\t\u00102\u001a\u0005\u0018\u00010\u0096\u00028F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0097\u0002\u00104\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002\"\u0006\b\u009a\u0002\u0010\u009b\u0002R/\u0010 \u0002\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009d\u0002\u00104\u001a\u0005\b\u009e\u0002\u0010\u001b\"\u0005\b\u009f\u0002\u0010_R/\u0010¤\u0002\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¡\u0002\u00104\u001a\u0005\b¢\u0002\u0010\u001b\"\u0005\b£\u0002\u0010_R/\u0010¨\u0002\u001a\u0002072\u0006\u00102\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¥\u0002\u00104\u001a\u0005\b¦\u0002\u0010:\"\u0005\b§\u0002\u0010<R3\u0010¯\u0002\u001a\u00030©\u00022\u0007\u00102\u001a\u00030©\u00028F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bª\u0002\u00104\u001a\u0006\b«\u0002\u0010¬\u0002\"\u0006\b\u00ad\u0002\u0010®\u0002¨\u0006°\u0002"}, d2 = {"Lcom/example/shortsky/Config;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LJ9/A;", "init", "(Landroid/content/Context;)V", "Lcom/example/shortsky/model/LanguageModel;", "data", "", "switchLanguage", "(Lcom/example/shortsky/model/LanguageModel;LN9/d;)Ljava/lang/Object;", "setContentLanguage", "(Lcom/example/shortsky/model/LanguageModel;)V", "", "getAndroidID", "()Ljava/lang/String;", "getBanbenhao", "setTestAndroidId", "recoverAndroidId", "getSystemCountry", "getSystemLanguage", "getAppLanguage", "", "getDramaId", "()J", "retryCount", "loadSetting", "(JLN9/d;)Ljava/lang/Object;", "apiDomain", "updateApiDomain", "(Ljava/lang/String;)V", "POLICY_URL", "Ljava/lang/String;", "SERVICE_URL", "Lcom/example/shortsky/data/UpgradeData;", "upgradeData", "Lcom/example/shortsky/data/UpgradeData;", "getUpgradeData", "()Lcom/example/shortsky/data/UpgradeData;", "setUpgradeData", "(Lcom/example/shortsky/data/UpgradeData;)V", "audit", "Z", "getAudit", "()Z", "setAudit", "(Z)V", "<set-?>", "isAccredit$delegate", "LT3/l;", "isAccredit", "setAccredit", "", "scoreRaceRewards$delegate", "getScoreRaceRewards", "()I", "setScoreRaceRewards", "(I)V", "scoreRaceRewards", "Lcom/example/shortsky/data/ShareData;", "shareData$delegate", "getShareData", "()Lcom/example/shortsky/data/ShareData;", "setShareData", "(Lcom/example/shortsky/data/ShareData;)V", "shareData", "", "languageList", "Ljava/util/List;", "getLanguageList", "()Ljava/util/List;", "setLanguageList", "(Ljava/util/List;)V", "language$delegate", "getLanguage", "()Lcom/example/shortsky/model/LanguageModel;", "setLanguage", MediaFormat.KEY_LANGUAGE, "authToken$delegate", "getAuthToken", "setAuthToken", "authToken", "Lcom/example/shortsky/data/UserData;", "userData$delegate", "getUserData", "()Lcom/example/shortsky/data/UserData;", "setUserData", "(Lcom/example/shortsky/data/UserData;)V", "userData", "lastUpdateVideoTime$delegate", "getLastUpdateVideoTime", "setLastUpdateVideoTime", "(J)V", "lastUpdateVideoTime", "Ljava/util/Locale;", "systemLocale", "Ljava/util/Locale;", "getSystemLocale", "()Ljava/util/Locale;", "setSystemLocale", "(Ljava/util/Locale;)V", "androidId$delegate", "getAndroidId", "setAndroidId", "androidId", "supportState$delegate", "getSupportState", "setSupportState", "supportState", "inviteId$delegate", "getInviteId", "setInviteId", "inviteId", "channelUUID$delegate", "getChannelUUID", "setChannelUUID", "channelUUID", "channelId$delegate", "getChannelId", "setChannelId", "channelId", "deliveryParam$delegate", "getDeliveryParam", "setDeliveryParam", "deliveryParam", "channelDramaId$delegate", "getChannelDramaId", "setChannelDramaId", "channelDramaId", "channelDramaIndex", "I", "getChannelDramaIndex", "setChannelDramaIndex", "tzType", "getTzType", "setTzType", "channelTzState$delegate", "getChannelTzState", "setChannelTzState", "channelTzState", "googleReferrer$delegate", "getGoogleReferrer", "setGoogleReferrer", "googleReferrer", "installationDate$delegate", "getInstallationDate", "setInstallationDate", "installationDate", "eventSecondStayState$delegate", "getEventSecondStayState", "setEventSecondStayState", "eventSecondStayState", "ssDebug$delegate", "getSsDebug", "setSsDebug", "ssDebug", "Lcom/example/shortsky/data/SearchHistoryData;", "searchHistory$delegate", "getSearchHistory", "()Lcom/example/shortsky/data/SearchHistoryData;", "setSearchHistory", "(Lcom/example/shortsky/data/SearchHistoryData;)V", "searchHistory", "Lcom/example/shortsky/data/RenWuCountTimeData;", "countMap$delegate", "getCountMap", "()Lcom/example/shortsky/data/RenWuCountTimeData;", "setCountMap", "(Lcom/example/shortsky/data/RenWuCountTimeData;)V", "countMap", "Lcom/example/shortsky/ad/data/AdConfigKvData;", "adConfigData$delegate", "getAdConfigData", "()Lcom/example/shortsky/ad/data/AdConfigKvData;", "setAdConfigData", "(Lcom/example/shortsky/ad/data/AdConfigKvData;)V", "adConfigData", "Lcom/example/shortsky/model/PlayingAdModel;", "playingAdData$delegate", "getPlayingAdData", "()Lcom/example/shortsky/model/PlayingAdModel;", "setPlayingAdData", "(Lcom/example/shortsky/model/PlayingAdModel;)V", "playingAdData", "Lcom/example/shortsky/model/DayWatchModel;", "dayWatchModel$delegate", "getDayWatchModel", "()Lcom/example/shortsky/model/DayWatchModel;", "setDayWatchModel", "(Lcom/example/shortsky/model/DayWatchModel;)V", "dayWatchModel", "Lcom/example/shortsky/data/HomeDialogListData;", "homeDialogData$delegate", "getHomeDialogData", "()Lcom/example/shortsky/data/HomeDialogListData;", "setHomeDialogData", "(Lcom/example/shortsky/data/HomeDialogListData;)V", "homeDialogData", "Lcom/example/shortsky/model/VideoRewardRecordModel;", "videoRewardRecordData$delegate", "getVideoRewardRecordData", "()Lcom/example/shortsky/model/VideoRewardRecordModel;", "setVideoRewardRecordData", "(Lcom/example/shortsky/model/VideoRewardRecordModel;)V", "videoRewardRecordData", "newcomerRewardStateData$delegate", "getNewcomerRewardStateData", "setNewcomerRewardStateData", "newcomerRewardStateData", "Lcom/example/shortsky/data/NewerGiftData;", "newerGiftData", "Lcom/example/shortsky/data/NewerGiftData;", "getNewerGiftData", "()Lcom/example/shortsky/data/NewerGiftData;", "setNewerGiftData", "(Lcom/example/shortsky/data/NewerGiftData;)V", "Lcom/example/shortsky/data/VpnEmulatorRule;", "vpnEmulatorRule", "Lcom/example/shortsky/data/VpnEmulatorRule;", "getVpnEmulatorRule", "()Lcom/example/shortsky/data/VpnEmulatorRule;", "setVpnEmulatorRule", "(Lcom/example/shortsky/data/VpnEmulatorRule;)V", "Lf4/U;", "watchHelper", "Lf4/U;", "getWatchHelper", "()Lf4/U;", "setWatchHelper", "(Lf4/U;)V", "loginRewardCoin", "getLoginRewardCoin", "setLoginRewardCoin", "showOpenScreenAd", "getShowOpenScreenAd", "setShowOpenScreenAd", "showOpenScreenAdHot", "getShowOpenScreenAdHot", "setShowOpenScreenAdHot", "hotInterval", "getHotInterval", "setHotInterval", "lastVipId$delegate", "getLastVipId", "setLastVipId", "lastVipId", "showEvaluationCount$delegate", "getShowEvaluationCount", "setShowEvaluationCount", "showEvaluationCount", "LF4/l;", "sgLink", "LF4/l;", "getSgLink", "()LF4/l;", "setSgLink", "(LF4/l;)V", "isOpenVip", "setOpenVip", "vipBuyExpirationTime$delegate", "getVipBuyExpirationTime", "setVipBuyExpirationTime", "vipBuyExpirationTime", "showedInviteExtraRewards$delegate", "getShowedInviteExtraRewards", "setShowedInviteExtraRewards", "showedInviteExtraRewards", "showedRewardBox$delegate", "getShowedRewardBox", "setShowedRewardBox", "showedRewardBox", "showUpdateDialogTime$delegate", "getShowUpdateDialogTime", "setShowUpdateDialogTime", "showUpdateDialogTime", "Lcom/example/shortsky/model/VideoModel;", "lastViewData$delegate", "getLastViewData", "()Lcom/example/shortsky/model/VideoModel;", "setLastViewData", "(Lcom/example/shortsky/model/VideoModel;)V", "lastViewData", "playTaskCount$delegate", "getPlayTaskCount", "setPlayTaskCount", "playTaskCount", "installTime$delegate", "getInstallTime", "setInstallTime", "installTime", "videoAdRevenueNum$delegate", "getVideoAdRevenueNum", "setVideoAdRevenueNum", "videoAdRevenueNum", "Lcom/example/shortsky/data/ChannelInfo;", "channelInfo$delegate", "getChannelInfo", "()Lcom/example/shortsky/data/ChannelInfo;", "setChannelInfo", "(Lcom/example/shortsky/data/ChannelInfo;)V", "channelInfo", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Config.kt\ncom/example/shortsky/Config\n+ 2 RxHttpKtx.kt\ncom/example/shortsky/common/net/ktx/RxHttpKtxKt\n+ 3 RxHttpExtension.kt\nrxhttp/wrapper/param/RxHttpExtensionKt\n+ 4 Utils.kt\nrxhttp/wrapper/utils/Utils\n+ 5 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 MmkvKtx.kt\ncom/example/shortsky/common/ktx/MmkvKtxKt\n*L\n1#1,454:1\n48#2,18:455\n66#2,2:475\n48#2,18:486\n66#2,2:506\n16#3:473\n16#3:504\n85#4:474\n85#4:505\n36#5:477\n137#5,3:478\n37#5,3:481\n1863#6,2:484\n1557#6:508\n1628#6,3:509\n91#7,8:512\n91#7,8:520\n91#7,8:528\n82#7,8:536\n82#7,8:544\n91#7,8:552\n82#7,8:560\n82#7,8:568\n82#7,8:576\n82#7,8:584\n91#7,8:592\n82#7,8:600\n*S KotlinDebug\n*F\n+ 1 Config.kt\ncom/example/shortsky/Config\n*L\n313#1:455,18\n313#1:475,2\n418#1:486,18\n418#1:506,2\n313#1:473\n418#1:504\n313#1:474\n418#1:505\n318#1:477\n318#1:478,3\n318#1:481,3\n327#1:484,2\n427#1:508\n427#1:509,3\n62#1:512,8\n66#1:520,8\n73#1:528,8\n149#1:536,8\n155#1:544,8\n160#1:552,8\n165#1:560,8\n170#1:568,8\n175#1:576,8\n180#1:584,8\n255#1:592,8\n275#1:600,8\n*E\n"})
public final class Config {
    static final /* synthetic */ z[] $$delegatedProperties = {N.c(Config.class, "isAccredit", "isAccredit()Z", 0), N.c(Config.class, "scoreRaceRewards", "getScoreRaceRewards()I", 0), N.c(Config.class, "shareData", "getShareData()Lcom/example/shortsky/data/ShareData;", 0), N.c(Config.class, MediaFormat.KEY_LANGUAGE, "getLanguage()Lcom/example/shortsky/model/LanguageModel;", 0), N.c(Config.class, "authToken", "getAuthToken()Ljava/lang/String;", 0), N.c(Config.class, "userData", "getUserData()Lcom/example/shortsky/data/UserData;", 0), N.c(Config.class, "lastUpdateVideoTime", "getLastUpdateVideoTime()J", 0), N.c(Config.class, "androidId", "getAndroidId()Ljava/lang/String;", 0), N.c(Config.class, "supportState", "getSupportState()Z", 0), N.c(Config.class, "inviteId", "getInviteId()I", 0), N.c(Config.class, "channelUUID", "getChannelUUID()Ljava/lang/String;", 0), N.c(Config.class, "channelId", "getChannelId()Ljava/lang/String;", 0), N.c(Config.class, "deliveryParam", "getDeliveryParam()Ljava/lang/String;", 0), N.c(Config.class, "channelDramaId", "getChannelDramaId()J", 0), N.c(Config.class, "channelTzState", "getChannelTzState()Z", 0), N.c(Config.class, "googleReferrer", "getGoogleReferrer()Z", 0), N.c(Config.class, "installationDate", "getInstallationDate()Ljava/lang/String;", 0), N.c(Config.class, "eventSecondStayState", "getEventSecondStayState()Z", 0), N.c(Config.class, "ssDebug", "getSsDebug()Z", 0), N.c(Config.class, "searchHistory", "getSearchHistory()Lcom/example/shortsky/data/SearchHistoryData;", 0), N.c(Config.class, "countMap", "getCountMap()Lcom/example/shortsky/data/RenWuCountTimeData;", 0), N.c(Config.class, "adConfigData", "getAdConfigData()Lcom/example/shortsky/ad/data/AdConfigKvData;", 0), N.c(Config.class, "playingAdData", "getPlayingAdData()Lcom/example/shortsky/model/PlayingAdModel;", 0), N.c(Config.class, "dayWatchModel", "getDayWatchModel()Lcom/example/shortsky/model/DayWatchModel;", 0), N.c(Config.class, "homeDialogData", "getHomeDialogData()Lcom/example/shortsky/data/HomeDialogListData;", 0), N.c(Config.class, "videoRewardRecordData", "getVideoRewardRecordData()Lcom/example/shortsky/model/VideoRewardRecordModel;", 0), N.c(Config.class, "newcomerRewardStateData", "getNewcomerRewardStateData()I", 0), N.c(Config.class, "lastVipId", "getLastVipId()I", 0), N.c(Config.class, "showEvaluationCount", "getShowEvaluationCount()I", 0), N.c(Config.class, "vipBuyExpirationTime", "getVipBuyExpirationTime()J", 0), N.c(Config.class, "showedInviteExtraRewards", "getShowedInviteExtraRewards()Z", 0), N.c(Config.class, "showedRewardBox", "getShowedRewardBox()Z", 0), N.c(Config.class, "showUpdateDialogTime", "getShowUpdateDialogTime()Ljava/lang/String;", 0), N.c(Config.class, "lastViewData", "getLastViewData()Lcom/example/shortsky/model/VideoModel;", 0), N.c(Config.class, "playTaskCount", "getPlayTaskCount()J", 0), N.c(Config.class, "installTime", "getInstallTime()J", 0), N.c(Config.class, "videoAdRevenueNum", "getVideoAdRevenueNum()I", 0), N.c(Config.class, "channelInfo", "getChannelInfo()Lcom/example/shortsky/data/ChannelInfo;", 0)};
    public static final Config INSTANCE;
    public static final String POLICY_URL = "https://www.shortsky.me/privacy.html";
    public static final String SERVICE_URL = "https://www.shortsky.me/terms.html";

    /* JADX INFO: renamed from: adConfigData$delegate, reason: from kotlin metadata */
    private static final l adConfigData;

    /* JADX INFO: renamed from: androidId$delegate, reason: from kotlin metadata */
    private static final l androidId;
    private static boolean audit;

    /* JADX INFO: renamed from: authToken$delegate, reason: from kotlin metadata */
    private static final l authToken;

    /* JADX INFO: renamed from: channelDramaId$delegate, reason: from kotlin metadata */
    private static final l channelDramaId;
    private static int channelDramaIndex;

    /* JADX INFO: renamed from: channelId$delegate, reason: from kotlin metadata */
    private static final l channelId;

    /* JADX INFO: renamed from: channelInfo$delegate, reason: from kotlin metadata */
    private static final l channelInfo;

    /* JADX INFO: renamed from: channelTzState$delegate, reason: from kotlin metadata */
    private static final l channelTzState;

    /* JADX INFO: renamed from: channelUUID$delegate, reason: from kotlin metadata */
    private static final l channelUUID;

    /* JADX INFO: renamed from: countMap$delegate, reason: from kotlin metadata */
    private static final l countMap;

    /* JADX INFO: renamed from: dayWatchModel$delegate, reason: from kotlin metadata */
    private static final l dayWatchModel;

    /* JADX INFO: renamed from: deliveryParam$delegate, reason: from kotlin metadata */
    private static final l deliveryParam;

    /* JADX INFO: renamed from: eventSecondStayState$delegate, reason: from kotlin metadata */
    private static final l eventSecondStayState;

    /* JADX INFO: renamed from: googleReferrer$delegate, reason: from kotlin metadata */
    private static final l googleReferrer;

    /* JADX INFO: renamed from: homeDialogData$delegate, reason: from kotlin metadata */
    private static final l homeDialogData;
    private static int hotInterval;

    /* JADX INFO: renamed from: installTime$delegate, reason: from kotlin metadata */
    private static final l installTime;

    /* JADX INFO: renamed from: installationDate$delegate, reason: from kotlin metadata */
    private static final l installationDate;

    /* JADX INFO: renamed from: inviteId$delegate, reason: from kotlin metadata */
    private static final l inviteId;

    /* JADX INFO: renamed from: isAccredit$delegate, reason: from kotlin metadata */
    private static final l isAccredit;
    private static boolean isOpenVip;

    /* JADX INFO: renamed from: language$delegate, reason: from kotlin metadata */
    private static final l language;
    private static List<LanguageModel> languageList;

    /* JADX INFO: renamed from: lastUpdateVideoTime$delegate, reason: from kotlin metadata */
    private static final l lastUpdateVideoTime;

    /* JADX INFO: renamed from: lastViewData$delegate, reason: from kotlin metadata */
    private static final l lastViewData;

    /* JADX INFO: renamed from: lastVipId$delegate, reason: from kotlin metadata */
    private static final l lastVipId;
    private static String loginRewardCoin;

    /* JADX INFO: renamed from: newcomerRewardStateData$delegate, reason: from kotlin metadata */
    private static final l newcomerRewardStateData;
    private static NewerGiftData newerGiftData;

    /* JADX INFO: renamed from: playTaskCount$delegate, reason: from kotlin metadata */
    private static final l playTaskCount;

    /* JADX INFO: renamed from: playingAdData$delegate, reason: from kotlin metadata */
    private static final l playingAdData;

    /* JADX INFO: renamed from: scoreRaceRewards$delegate, reason: from kotlin metadata */
    private static final l scoreRaceRewards;

    /* JADX INFO: renamed from: searchHistory$delegate, reason: from kotlin metadata */
    private static final l searchHistory;
    private static F4.l sgLink;

    /* JADX INFO: renamed from: shareData$delegate, reason: from kotlin metadata */
    private static final l shareData;

    /* JADX INFO: renamed from: showEvaluationCount$delegate, reason: from kotlin metadata */
    private static final l showEvaluationCount;
    private static boolean showOpenScreenAd;
    private static boolean showOpenScreenAdHot;

    /* JADX INFO: renamed from: showUpdateDialogTime$delegate, reason: from kotlin metadata */
    private static final l showUpdateDialogTime;

    /* JADX INFO: renamed from: showedInviteExtraRewards$delegate, reason: from kotlin metadata */
    private static final l showedInviteExtraRewards;

    /* JADX INFO: renamed from: showedRewardBox$delegate, reason: from kotlin metadata */
    private static final l showedRewardBox;

    /* JADX INFO: renamed from: ssDebug$delegate, reason: from kotlin metadata */
    private static final l ssDebug;

    /* JADX INFO: renamed from: supportState$delegate, reason: from kotlin metadata */
    private static final l supportState;
    private static Locale systemLocale;
    private static String tzType;
    private static UpgradeData upgradeData;

    /* JADX INFO: renamed from: userData$delegate, reason: from kotlin metadata */
    private static final l userData;

    /* JADX INFO: renamed from: videoAdRevenueNum$delegate, reason: from kotlin metadata */
    private static final l videoAdRevenueNum;

    /* JADX INFO: renamed from: videoRewardRecordData$delegate, reason: from kotlin metadata */
    private static final l videoRewardRecordData;

    /* JADX INFO: renamed from: vipBuyExpirationTime$delegate, reason: from kotlin metadata */
    private static final l vipBuyExpirationTime;
    private static VpnEmulatorRule vpnEmulatorRule;
    private static U watchHelper;

    static {
        Config config = new Config();
        INSTANCE = config;
        isAccredit = y.a();
        scoreRaceRewards = y.b();
        shareData = new l(f.f19238c, e.j);
        w wVar = w.f4882a;
        languageList = wVar;
        language = new l(f.f19240e, e.k);
        authToken = y.d("");
        userData = new l(f.f19241f, e.f19234l);
        lastUpdateVideoTime = new l(new x(0L), new v(3));
        androidId = y.d("");
        supportState = y.a();
        inviteId = y.b();
        channelUUID = y.d("");
        channelId = y.d("");
        deliveryParam = y.d("");
        channelDramaId = y.c();
        channelDramaIndex = 1;
        tzType = "";
        channelTzState = y.a();
        googleReferrer = y.a();
        installationDate = y.d("");
        eventSecondStayState = y.a();
        ssDebug = new l(new u(false), new v(0));
        searchHistory = new l(new g(new SearchHistoryData(new ArrayList()), 5), e.f19235m);
        countMap = new l(new g(new RenWuCountTimeData(new LinkedHashMap()), 6), e.f19226b);
        adConfigData = new l(f.f19237b, e.f19227c);
        playingAdData = new l(new g(new PlayingAdModel(null, 0, 0, 0, 0, false, 0L, 0L, 0L, 511, null), 0), e.f19228d);
        dayWatchModel = new l(new g(new DayWatchModel(null, 0, 0, 7, null), 1), e.f19229e);
        homeDialogData = new l(new g(new HomeDialogListData(wVar), 2), e.f19230f);
        videoRewardRecordData = new l(new g(new VideoRewardRecordModel(null, 0.0f, null, 7, null), 3), e.f19231g);
        newcomerRewardStateData = y.b();
        vpnEmulatorRule = new VpnEmulatorRule(false, false, 3, null);
        watchHelper = new U(config.getPlayingAdData());
        loginRewardCoin = "";
        lastVipId = y.b();
        showEvaluationCount = y.b();
        vipBuyExpirationTime = y.c();
        showedInviteExtraRewards = y.a();
        showedRewardBox = y.a();
        showUpdateDialogTime = y.d("");
        lastViewData = new l(f.f19239d, e.f19232h);
        playTaskCount = y.c();
        installTime = y.c();
        videoAdRevenueNum = y.b();
        channelInfo = new l(new g(new ChannelInfo(0, 0, false, 7, null), 4), e.f19233i);
    }

    private Config() {
    }

    public static /* synthetic */ Object loadSetting$default(Config config, long j, N9.d dVar, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j = 0;
        }
        return config.loadSetting(j, dVar);
    }

    private final void updateApiDomain(String apiDomain) {
        if (apiDomain.length() == 0 || Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName())) {
            return;
        }
        if (!mb.u.g0(apiDomain, "http", false)) {
            apiDomain = DefaultWebClient.HTTPS_SCHEME.concat(apiDomain);
        }
        P4.f.f6349a = apiDomain;
    }

    public final AdConfigKvData getAdConfigData() {
        return (AdConfigKvData) adConfigData.a(this, $$delegatedProperties[21]);
    }

    public final String getAndroidID() {
        if (getAndroidId().length() > 0) {
            return getAndroidId();
        }
        String string = Settings.Secure.getString(AbstractC4667b.d().getContentResolver(), "android_id");
        String str = "";
        if (!"9774d56d682e549c".equals(string)) {
            if (string == null) {
                string = "";
            }
            str = string;
        }
        setAndroidId(str);
        y2.g.a(Z1.a.l("getAndroidID: ", getAndroidId()));
        return getAndroidId();
    }

    public final String getAndroidId() {
        return (String) androidId.a(this, $$delegatedProperties[7]);
    }

    public final String getAppLanguage() {
        b0 b0Var = b0.f2232a;
        String lang = b0.f2233b.getLang();
        return lang.length() == 0 ? INSTANCE.getSystemLanguage() : lang;
    }

    public final boolean getAudit() {
        return audit;
    }

    public final String getAuthToken() {
        return (String) authToken.a(this, $$delegatedProperties[4]);
    }

    public final String getBanbenhao() {
        String strE = AbstractC4667b.e();
        Intrinsics.checkNotNullExpressionValue(strE, "getAppVersionName(...)");
        return AbstractC3879d.m(mb.u.a0(strE, ".", ""), "0");
    }

    public final long getChannelDramaId() {
        return ((Number) channelDramaId.a(this, $$delegatedProperties[13])).longValue();
    }

    public final int getChannelDramaIndex() {
        return channelDramaIndex;
    }

    public final String getChannelId() {
        return (String) channelId.a(this, $$delegatedProperties[11]);
    }

    public final ChannelInfo getChannelInfo() {
        return (ChannelInfo) channelInfo.a(this, $$delegatedProperties[37]);
    }

    public final boolean getChannelTzState() {
        return ((Boolean) channelTzState.a(this, $$delegatedProperties[14])).booleanValue();
    }

    public final String getChannelUUID() {
        return (String) channelUUID.a(this, $$delegatedProperties[10]);
    }

    public final RenWuCountTimeData getCountMap() {
        return (RenWuCountTimeData) countMap.a(this, $$delegatedProperties[20]);
    }

    public final DayWatchModel getDayWatchModel() {
        return (DayWatchModel) dayWatchModel.a(this, $$delegatedProperties[23]);
    }

    public final String getDeliveryParam() {
        return (String) deliveryParam.a(this, $$delegatedProperties[12]);
    }

    public final long getDramaId() {
        long channelDramaId2 = getChannelDramaId();
        if (channelDramaId2 <= 0) {
            return 0L;
        }
        setChannelDramaId(0L);
        return channelDramaId2;
    }

    public final boolean getEventSecondStayState() {
        return ((Boolean) eventSecondStayState.a(this, $$delegatedProperties[17])).booleanValue();
    }

    public final boolean getGoogleReferrer() {
        return ((Boolean) googleReferrer.a(this, $$delegatedProperties[15])).booleanValue();
    }

    public final HomeDialogListData getHomeDialogData() {
        return (HomeDialogListData) homeDialogData.a(this, $$delegatedProperties[24]);
    }

    public final int getHotInterval() {
        return hotInterval;
    }

    public final long getInstallTime() {
        return ((Number) installTime.a(this, $$delegatedProperties[35])).longValue();
    }

    public final String getInstallationDate() {
        return (String) installationDate.a(this, $$delegatedProperties[16]);
    }

    public final int getInviteId() {
        return ((Number) inviteId.a(this, $$delegatedProperties[9])).intValue();
    }

    public final LanguageModel getLanguage() {
        return (LanguageModel) language.a(this, $$delegatedProperties[3]);
    }

    public final List<LanguageModel> getLanguageList() {
        return languageList;
    }

    public final long getLastUpdateVideoTime() {
        return ((Number) lastUpdateVideoTime.a(this, $$delegatedProperties[6])).longValue();
    }

    public final VideoModel getLastViewData() {
        return (VideoModel) lastViewData.a(this, $$delegatedProperties[33]);
    }

    public final int getLastVipId() {
        return ((Number) lastVipId.a(this, $$delegatedProperties[27])).intValue();
    }

    public final String getLoginRewardCoin() {
        return loginRewardCoin;
    }

    public final int getNewcomerRewardStateData() {
        return ((Number) newcomerRewardStateData.a(this, $$delegatedProperties[26])).intValue();
    }

    public final NewerGiftData getNewerGiftData() {
        return newerGiftData;
    }

    public final long getPlayTaskCount() {
        return ((Number) playTaskCount.a(this, $$delegatedProperties[34])).longValue();
    }

    public final PlayingAdModel getPlayingAdData() {
        return (PlayingAdModel) playingAdData.a(this, $$delegatedProperties[22]);
    }

    public final int getScoreRaceRewards() {
        return ((Number) scoreRaceRewards.a(this, $$delegatedProperties[1])).intValue();
    }

    public final SearchHistoryData getSearchHistory() {
        return (SearchHistoryData) searchHistory.a(this, $$delegatedProperties[19]);
    }

    public final F4.l getSgLink() {
        return sgLink;
    }

    public final ShareData getShareData() {
        return (ShareData) shareData.a(this, $$delegatedProperties[2]);
    }

    public final int getShowEvaluationCount() {
        return ((Number) showEvaluationCount.a(this, $$delegatedProperties[28])).intValue();
    }

    public final boolean getShowOpenScreenAd() {
        return showOpenScreenAd;
    }

    public final boolean getShowOpenScreenAdHot() {
        return showOpenScreenAdHot;
    }

    public final String getShowUpdateDialogTime() {
        return (String) showUpdateDialogTime.a(this, $$delegatedProperties[32]);
    }

    public final boolean getShowedInviteExtraRewards() {
        return ((Boolean) showedInviteExtraRewards.a(this, $$delegatedProperties[30])).booleanValue();
    }

    public final boolean getShowedRewardBox() {
        return ((Boolean) showedRewardBox.a(this, $$delegatedProperties[31])).booleanValue();
    }

    public final boolean getSsDebug() {
        return ((Boolean) ssDebug.a(this, $$delegatedProperties[18])).booleanValue();
    }

    public final boolean getSupportState() {
        return ((Boolean) supportState.a(this, $$delegatedProperties[8])).booleanValue();
    }

    public final String getSystemCountry() {
        String country;
        Locale locale = systemLocale;
        if (locale == null || (country = locale.getCountry()) == null) {
            country = "";
        }
        return Intrinsics.areEqual(country, "ID") ? "IDN" : country;
    }

    public final String getSystemLanguage() {
        Locale locale = systemLocale;
        String language2 = locale != null ? locale.getLanguage() : null;
        Locale locale2 = systemLocale;
        String lowerCase = AbstractC3879d.n(language2, "_", locale2 != null ? locale2.getCountry() : null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final Locale getSystemLocale() {
        return systemLocale;
    }

    public final String getTzType() {
        return tzType;
    }

    public final UpgradeData getUpgradeData() {
        return upgradeData;
    }

    public final UserData getUserData() {
        return (UserData) userData.a(this, $$delegatedProperties[5]);
    }

    public final int getVideoAdRevenueNum() {
        return ((Number) videoAdRevenueNum.a(this, $$delegatedProperties[36])).intValue();
    }

    public final VideoRewardRecordModel getVideoRewardRecordData() {
        return (VideoRewardRecordModel) videoRewardRecordData.a(this, $$delegatedProperties[25]);
    }

    public final long getVipBuyExpirationTime() {
        return ((Number) vipBuyExpirationTime.a(this, $$delegatedProperties[29])).longValue();
    }

    public final VpnEmulatorRule getVpnEmulatorRule() {
        return vpnEmulatorRule;
    }

    public final U getWatchHelper() {
        return watchHelper;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        systemLocale = MultiLanguages.getSystemLanguage(context);
        if (getLanguage() == null) {
            setLanguage(LanguageModel.INSTANCE.m23default());
        }
        MultiLanguages.setOnLanguageListener(new c());
        if (getInstallTime() == 0) {
            setInstallTime(System.currentTimeMillis());
        }
    }

    public final boolean isAccredit() {
        return ((Boolean) isAccredit.a(this, $$delegatedProperties[0])).booleanValue();
    }

    public final boolean isOpenVip() {
        return isOpenVip;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadSetting(long r10, N9.d r12) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.Config.loadSetting(long, N9.d):java.lang.Object");
    }

    public final void recoverAndroidId() {
        String string = Settings.Secure.getString(AbstractC4667b.d().getContentResolver(), "android_id");
        String str = "";
        if (!"9774d56d682e549c".equals(string)) {
            if (string == null) {
                string = "";
            }
            str = string;
        }
        setAndroidId(str);
    }

    public final void setAccredit(boolean z3) {
        isAccredit.b(this, $$delegatedProperties[0], Boolean.valueOf(z3));
    }

    public final void setAdConfigData(AdConfigKvData adConfigKvData) {
        adConfigData.b(this, $$delegatedProperties[21], adConfigKvData);
    }

    public final void setAndroidId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        androidId.b(this, $$delegatedProperties[7], str);
    }

    public final void setAudit(boolean z3) {
        audit = z3;
    }

    public final void setAuthToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        authToken.b(this, $$delegatedProperties[4], str);
    }

    public final void setChannelDramaId(long j) {
        channelDramaId.b(this, $$delegatedProperties[13], Long.valueOf(j));
    }

    public final void setChannelDramaIndex(int i7) {
        channelDramaIndex = i7;
    }

    public final void setChannelId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        channelId.b(this, $$delegatedProperties[11], str);
    }

    public final void setChannelInfo(ChannelInfo channelInfo2) {
        Intrinsics.checkNotNullParameter(channelInfo2, "<set-?>");
        channelInfo.b(this, $$delegatedProperties[37], channelInfo2);
    }

    public final void setChannelTzState(boolean z3) {
        channelTzState.b(this, $$delegatedProperties[14], Boolean.valueOf(z3));
    }

    public final void setChannelUUID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        channelUUID.b(this, $$delegatedProperties[10], str);
    }

    public final void setContentLanguage(LanguageModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setLanguage(data);
        for (LanguageModel languageModel : languageList) {
            languageModel.setChecked(Intrinsics.areEqual(data.getName(), languageModel.getName()));
        }
        l0 l0Var = l0.f2293a;
        String name = data.getSdkName();
        Intrinsics.checkNotNullParameter(name, "name");
        PSSDK.setContentLanguage(name);
    }

    public final void setCountMap(RenWuCountTimeData renWuCountTimeData) {
        Intrinsics.checkNotNullParameter(renWuCountTimeData, "<set-?>");
        countMap.b(this, $$delegatedProperties[20], renWuCountTimeData);
    }

    public final void setDayWatchModel(DayWatchModel dayWatchModel2) {
        Intrinsics.checkNotNullParameter(dayWatchModel2, "<set-?>");
        dayWatchModel.b(this, $$delegatedProperties[23], dayWatchModel2);
    }

    public final void setDeliveryParam(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        deliveryParam.b(this, $$delegatedProperties[12], str);
    }

    public final void setEventSecondStayState(boolean z3) {
        eventSecondStayState.b(this, $$delegatedProperties[17], Boolean.valueOf(z3));
    }

    public final void setGoogleReferrer(boolean z3) {
        googleReferrer.b(this, $$delegatedProperties[15], Boolean.valueOf(z3));
    }

    public final void setHomeDialogData(HomeDialogListData homeDialogListData) {
        Intrinsics.checkNotNullParameter(homeDialogListData, "<set-?>");
        homeDialogData.b(this, $$delegatedProperties[24], homeDialogListData);
    }

    public final void setHotInterval(int i7) {
        hotInterval = i7;
    }

    public final void setInstallTime(long j) {
        installTime.b(this, $$delegatedProperties[35], Long.valueOf(j));
    }

    public final void setInstallationDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        installationDate.b(this, $$delegatedProperties[16], str);
    }

    public final void setInviteId(int i7) {
        inviteId.b(this, $$delegatedProperties[9], Integer.valueOf(i7));
    }

    public final void setLanguage(LanguageModel languageModel) {
        language.b(this, $$delegatedProperties[3], languageModel);
    }

    public final void setLanguageList(List<LanguageModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        languageList = list;
    }

    public final void setLastUpdateVideoTime(long j) {
        lastUpdateVideoTime.b(this, $$delegatedProperties[6], Long.valueOf(j));
    }

    public final void setLastViewData(VideoModel videoModel) {
        lastViewData.b(this, $$delegatedProperties[33], videoModel);
    }

    public final void setLastVipId(int i7) {
        lastVipId.b(this, $$delegatedProperties[27], Integer.valueOf(i7));
    }

    public final void setLoginRewardCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        loginRewardCoin = str;
    }

    public final void setNewcomerRewardStateData(int i7) {
        newcomerRewardStateData.b(this, $$delegatedProperties[26], Integer.valueOf(i7));
    }

    public final void setNewerGiftData(NewerGiftData newerGiftData2) {
        newerGiftData = newerGiftData2;
    }

    public final void setOpenVip(boolean z3) {
        isOpenVip = z3;
    }

    public final void setPlayTaskCount(long j) {
        playTaskCount.b(this, $$delegatedProperties[34], Long.valueOf(j));
    }

    public final void setPlayingAdData(PlayingAdModel playingAdModel) {
        Intrinsics.checkNotNullParameter(playingAdModel, "<set-?>");
        playingAdData.b(this, $$delegatedProperties[22], playingAdModel);
    }

    public final void setScoreRaceRewards(int i7) {
        scoreRaceRewards.b(this, $$delegatedProperties[1], Integer.valueOf(i7));
    }

    public final void setSearchHistory(SearchHistoryData searchHistoryData) {
        Intrinsics.checkNotNullParameter(searchHistoryData, "<set-?>");
        searchHistory.b(this, $$delegatedProperties[19], searchHistoryData);
    }

    public final void setSgLink(F4.l lVar) {
        sgLink = lVar;
    }

    public final void setShareData(ShareData shareData2) {
        shareData.b(this, $$delegatedProperties[2], shareData2);
    }

    public final void setShowEvaluationCount(int i7) {
        showEvaluationCount.b(this, $$delegatedProperties[28], Integer.valueOf(i7));
    }

    public final void setShowOpenScreenAd(boolean z3) {
        showOpenScreenAd = z3;
    }

    public final void setShowOpenScreenAdHot(boolean z3) {
        showOpenScreenAdHot = z3;
    }

    public final void setShowUpdateDialogTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        showUpdateDialogTime.b(this, $$delegatedProperties[32], str);
    }

    public final void setShowedInviteExtraRewards(boolean z3) {
        showedInviteExtraRewards.b(this, $$delegatedProperties[30], Boolean.valueOf(z3));
    }

    public final void setShowedRewardBox(boolean z3) {
        showedRewardBox.b(this, $$delegatedProperties[31], Boolean.valueOf(z3));
    }

    public final void setSsDebug(boolean z3) {
        ssDebug.b(this, $$delegatedProperties[18], Boolean.valueOf(z3));
    }

    public final void setSupportState(boolean z3) {
        supportState.b(this, $$delegatedProperties[8], Boolean.valueOf(z3));
    }

    public final void setSystemLocale(Locale locale) {
        systemLocale = locale;
    }

    public final void setTestAndroidId() {
        setAndroidId("SSTESTDEVICE");
    }

    public final void setTzType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        tzType = str;
    }

    public final void setUpgradeData(UpgradeData upgradeData2) {
        upgradeData = upgradeData2;
    }

    public final void setUserData(UserData userData2) {
        userData.b(this, $$delegatedProperties[5], userData2);
    }

    public final void setVideoAdRevenueNum(int i7) {
        videoAdRevenueNum.b(this, $$delegatedProperties[36], Integer.valueOf(i7));
    }

    public final void setVideoRewardRecordData(VideoRewardRecordModel videoRewardRecordModel) {
        Intrinsics.checkNotNullParameter(videoRewardRecordModel, "<set-?>");
        videoRewardRecordData.b(this, $$delegatedProperties[25], videoRewardRecordModel);
    }

    public final void setVipBuyExpirationTime(long j) {
        vipBuyExpirationTime.b(this, $$delegatedProperties[29], Long.valueOf(j));
    }

    public final void setVpnEmulatorRule(VpnEmulatorRule vpnEmulatorRule2) {
        Intrinsics.checkNotNullParameter(vpnEmulatorRule2, "<set-?>");
        vpnEmulatorRule = vpnEmulatorRule2;
    }

    public final void setWatchHelper(U u10) {
        Intrinsics.checkNotNullParameter(u10, "<set-?>");
        watchHelper = u10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object switchLanguage(com.example.shortsky.model.LanguageModel r39, N9.d r40) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.Config.switchLanguage(com.example.shortsky.model.LanguageModel, N9.d):java.lang.Object");
    }
}
