package com.example.shortsky.data;

import E4.C0404b;
import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.C;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\bF\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010(J\r\u0010*\u001a\u00020\f¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010+J\u001d\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0002¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0002¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u00104J\u0010\u00106\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b6\u0010(J\u0010\u00107\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b7\u0010(J\u0010\u00108\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b8\u0010(J\u0010\u00109\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b9\u0010(J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u00104J\u0010\u0010;\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b;\u0010(J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u00104J\u0010\u0010=\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b=\u0010+J\u0010\u0010>\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b>\u0010(J\u0010\u0010?\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b?\u0010(J\u0010\u0010@\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b@\u0010(J\u0010\u0010A\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bA\u00104J\u0010\u0010B\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bB\u00104J\u0010\u0010C\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bC\u0010(J\u0010\u0010D\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bD\u00104J\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u00104J\u0010\u0010F\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bF\u0010(J\u0010\u0010G\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bG\u0010+J\u0010\u0010H\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bH\u0010+J\u0010\u0010I\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bI\u0010(J\u0012\u0010J\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bP\u00104J\u0010\u0010Q\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bQ\u00104J\u0010\u0010R\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bR\u00104J\u0010\u0010S\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bS\u00104J\u0010\u0010T\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bT\u00104J¶\u0002\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bW\u0010(J\u0010\u0010X\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bX\u00104J\u001a\u0010[\u001a\u00020\f2\b\u0010Z\u001a\u0004\u0018\u00010YHÖ\u0003¢\u0006\u0004\b[\u0010\\R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010]\u001a\u0004\b^\u00104\"\u0004\b_\u0010`R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010a\u001a\u0004\bb\u0010(\"\u0004\bc\u0010dR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010a\u001a\u0004\be\u0010(\"\u0004\bf\u0010dR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010a\u001a\u0004\bg\u0010(\"\u0004\bh\u0010dR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010a\u001a\u0004\bi\u0010(\"\u0004\bj\u0010dR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010]\u001a\u0004\bk\u00104\"\u0004\bl\u0010`R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010a\u001a\u0004\bm\u0010(\"\u0004\bn\u0010dR\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010]\u001a\u0004\b\u000b\u00104\"\u0004\bo\u0010`R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010p\u001a\u0004\b\r\u0010+\"\u0004\bq\u0010rR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010a\u001a\u0004\bs\u0010(\"\u0004\bt\u0010dR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010a\u001a\u0004\bu\u0010(\"\u0004\bv\u0010dR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010a\u001a\u0004\bw\u0010(\"\u0004\bx\u0010dR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010]\u001a\u0004\by\u00104\"\u0004\bz\u0010`R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010]\u001a\u0004\b{\u00104\"\u0004\b|\u0010`R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010a\u001a\u0004\b}\u0010(\"\u0004\b~\u0010dR#\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\u0014\u0010]\u001a\u0004\b\u007f\u00104\"\u0005\b\u0080\u0001\u0010`R$\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010]\u001a\u0005\b\u0081\u0001\u00104\"\u0005\b\u0082\u0001\u0010`R$\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010a\u001a\u0005\b\u0083\u0001\u0010(\"\u0005\b\u0084\u0001\u0010dR$\u0010\u0017\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0017\u0010p\u001a\u0005\b\u0085\u0001\u0010+\"\u0005\b\u0086\u0001\u0010rR$\u0010\u0018\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010p\u001a\u0005\b\u0087\u0001\u0010+\"\u0005\b\u0088\u0001\u0010rR$\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010a\u001a\u0005\b\u0089\u0001\u0010(\"\u0005\b\u008a\u0001\u0010dR(\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010K\"\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010M\"\u0006\b\u0091\u0001\u0010\u0092\u0001R(\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010O\"\u0006\b\u0095\u0001\u0010\u0096\u0001R$\u0010 \u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b \u0010]\u001a\u0005\b\u0097\u0001\u00104\"\u0005\b\u0098\u0001\u0010`R#\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b!\u0010]\u001a\u0004\b!\u00104\"\u0005\b\u0099\u0001\u0010`R#\u0010\"\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\"\u0010]\u001a\u0004\b\"\u00104\"\u0005\b\u009a\u0001\u0010`R$\u0010#\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b#\u0010]\u001a\u0005\b\u009b\u0001\u00104\"\u0005\b\u009c\u0001\u0010`R$\u0010$\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b$\u0010]\u001a\u0005\b\u009d\u0001\u00104\"\u0005\b\u009e\u0001\u0010`¨\u0006\u009f\u0001"}, d2 = {"Lcom/example/shortsky/data/UserData;", "Landroid/os/Parcelable;", "", "channelId", "", "client", "country", "createDate", "createTime", "id", "img", "isGuest", "", "isNew", "lang", "loginType", "name", "parentId", NotificationCompat.CATEGORY_STATUS, "tz", "inviteQuality", "tzoffset", "createLocalDate", "facebookState", "googleState", "email", "Lcom/example/shortsky/data/Yue;", "yue", "Lcom/example/shortsky/data/VipData;", RightFloatData.TYPE_VIP, "Lcom/example/shortsky/data/UserSignData;", "signData", "reReg", "isWhite", "isKol", "channelBindType", "showTx", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;ZZLjava/lang/String;Lcom/example/shortsky/data/Yue;Lcom/example/shortsky/data/VipData;Lcom/example/shortsky/data/UserSignData;IIIII)V", "getAvatar", "()Ljava/lang/String;", "getIdStr", "isGuestState", "()Z", "isDayOfRegister", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "()Lcom/example/shortsky/data/Yue;", "component23", "()Lcom/example/shortsky/data/VipData;", "component24", "()Lcom/example/shortsky/data/UserSignData;", "component25", "component26", "component27", "component28", "component29", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;ZZLjava/lang/String;Lcom/example/shortsky/data/Yue;Lcom/example/shortsky/data/VipData;Lcom/example/shortsky/data/UserSignData;IIIII)Lcom/example/shortsky/data/UserData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getChannelId", "setChannelId", "(I)V", "Ljava/lang/String;", "getClient", "setClient", "(Ljava/lang/String;)V", "getCountry", "setCountry", "getCreateDate", "setCreateDate", "getCreateTime", "setCreateTime", "getId", "setId", "getImg", "setImg", "setGuest", "Z", "setNew", "(Z)V", "getLang", "setLang", "getLoginType", "setLoginType", "getName", "setName", "getParentId", "setParentId", "getStatus", "setStatus", "getTz", "setTz", "getInviteQuality", "setInviteQuality", "getTzoffset", "setTzoffset", "getCreateLocalDate", "setCreateLocalDate", "getFacebookState", "setFacebookState", "getGoogleState", "setGoogleState", "getEmail", "setEmail", "Lcom/example/shortsky/data/Yue;", "getYue", "setYue", "(Lcom/example/shortsky/data/Yue;)V", "Lcom/example/shortsky/data/VipData;", "getVip", "setVip", "(Lcom/example/shortsky/data/VipData;)V", "Lcom/example/shortsky/data/UserSignData;", "getSignData", "setSignData", "(Lcom/example/shortsky/data/UserSignData;)V", "getReReg", "setReReg", "setWhite", "setKol", "getChannelBindType", "setChannelBindType", "getShowTx", "setShowTx", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserData implements Parcelable {
    public static final Parcelable.Creator<UserData> CREATOR = new Creator();

    @InterfaceC0981b("channel_bind_type")
    private int channelBindType;

    @InterfaceC0981b("channel_id")
    private int channelId;

    @InterfaceC0981b("client")
    private String client;

    @InterfaceC0981b("country")
    private String country;

    @InterfaceC0981b("create_date")
    private String createDate;

    @InterfaceC0981b("create_local_date")
    private String createLocalDate;

    @InterfaceC0981b("create_time")
    private String createTime;
    private String email;
    private boolean facebookState;
    private boolean googleState;

    @InterfaceC0981b("id")
    private int id;

    @InterfaceC0981b("img")
    private String img;

    @InterfaceC0981b("invite_quality")
    private int inviteQuality;

    @InterfaceC0981b("is_guest")
    private int isGuest;

    @InterfaceC0981b("kol")
    private int isKol;

    @InterfaceC0981b("is_new")
    private boolean isNew;

    @InterfaceC0981b("is_white")
    private int isWhite;

    @InterfaceC0981b("lang")
    private String lang;

    @InterfaceC0981b("login_type")
    private String loginType;

    @InterfaceC0981b("name")
    private String name;

    @InterfaceC0981b("parent_id")
    private int parentId;

    @InterfaceC0981b("re_reg")
    private int reReg;
    private int showTx;
    private UserSignData signData;

    @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
    private int status;

    @InterfaceC0981b("tz")
    private String tz;

    @InterfaceC0981b("tzoffset")
    private int tzoffset;

    @InterfaceC0981b(RightFloatData.TYPE_VIP)
    private VipData vip;
    private Yue yue;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : Yue.CREATOR.createFromParcel(parcel), VipData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? UserSignData.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserData[] newArray(int i7) {
            return new UserData[i7];
        }
    }

    public UserData() {
        this(0, null, null, null, null, 0, null, 0, false, null, null, null, 0, 0, null, 0, 0, null, false, false, null, null, null, null, 0, 0, 0, 0, 0, 536870911, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLoginType() {
        return this.loginType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTz() {
        return this.tz;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getInviteQuality() {
        return this.inviteQuality;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getTzoffset() {
        return this.tzoffset;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCreateLocalDate() {
        return this.createLocalDate;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getFacebookState() {
        return this.facebookState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getGoogleState() {
        return this.googleState;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Yue getYue() {
        return this.yue;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final VipData getVip() {
        return this.vip;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final UserSignData getSignData() {
        return this.signData;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getReReg() {
        return this.reReg;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getIsWhite() {
        return this.isWhite;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getIsKol() {
        return this.isKol;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getChannelBindType() {
        return this.channelBindType;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getShowTx() {
        return this.showTx;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreateDate() {
        return this.createDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIsGuest() {
        return this.isGuest;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final UserData copy(int channelId, String client, String country, String createDate, String createTime, int id, String img, int isGuest, boolean isNew, String lang, String loginType, String name, int parentId, int status, String tz, int inviteQuality, int tzoffset, String createLocalDate, boolean facebookState, boolean googleState, String email, Yue yue, VipData vip, UserSignData signData, int reReg, int isWhite, int isKol, int channelBindType, int showTx) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(createDate, "createDate");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tz, "tz");
        Intrinsics.checkNotNullParameter(createLocalDate, "createLocalDate");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(vip, "vip");
        return new UserData(channelId, client, country, createDate, createTime, id, img, isGuest, isNew, lang, loginType, name, parentId, status, tz, inviteQuality, tzoffset, createLocalDate, facebookState, googleState, email, yue, vip, signData, reReg, isWhite, isKol, channelBindType, showTx);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData) other;
        return this.channelId == userData.channelId && Intrinsics.areEqual(this.client, userData.client) && Intrinsics.areEqual(this.country, userData.country) && Intrinsics.areEqual(this.createDate, userData.createDate) && Intrinsics.areEqual(this.createTime, userData.createTime) && this.id == userData.id && Intrinsics.areEqual(this.img, userData.img) && this.isGuest == userData.isGuest && this.isNew == userData.isNew && Intrinsics.areEqual(this.lang, userData.lang) && Intrinsics.areEqual(this.loginType, userData.loginType) && Intrinsics.areEqual(this.name, userData.name) && this.parentId == userData.parentId && this.status == userData.status && Intrinsics.areEqual(this.tz, userData.tz) && this.inviteQuality == userData.inviteQuality && this.tzoffset == userData.tzoffset && Intrinsics.areEqual(this.createLocalDate, userData.createLocalDate) && this.facebookState == userData.facebookState && this.googleState == userData.googleState && Intrinsics.areEqual(this.email, userData.email) && Intrinsics.areEqual(this.yue, userData.yue) && Intrinsics.areEqual(this.vip, userData.vip) && Intrinsics.areEqual(this.signData, userData.signData) && this.reReg == userData.reReg && this.isWhite == userData.isWhite && this.isKol == userData.isKol && this.channelBindType == userData.channelBindType && this.showTx == userData.showTx;
    }

    public final String getAvatar() {
        return this.img;
    }

    public final int getChannelBindType() {
        return this.channelBindType;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final String getClient() {
        return this.client;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getCreateDate() {
        return this.createDate;
    }

    public final String getCreateLocalDate() {
        return this.createLocalDate;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getEmail() {
        return this.email;
    }

    public final boolean getFacebookState() {
        return this.facebookState;
    }

    public final boolean getGoogleState() {
        return this.googleState;
    }

    public final int getId() {
        return this.id;
    }

    public final String getIdStr() {
        return AbstractC3879d.k(this.id, "ID：");
    }

    public final String getImg() {
        return this.img;
    }

    public final int getInviteQuality() {
        return this.inviteQuality;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final String getName() {
        return this.name;
    }

    public final int getParentId() {
        return this.parentId;
    }

    public final int getReReg() {
        return this.reReg;
    }

    public final int getShowTx() {
        return this.showTx;
    }

    public final UserSignData getSignData() {
        return this.signData;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTz() {
        return this.tz;
    }

    public final int getTzoffset() {
        return this.tzoffset;
    }

    public final VipData getVip() {
        return this.vip;
    }

    public final Yue getYue() {
        return this.yue;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(e.b(e.b(AbstractC3879d.f(e.a(this.tzoffset, e.a(this.inviteQuality, AbstractC3879d.f(e.a(this.status, e.a(this.parentId, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(e.b(e.a(this.isGuest, AbstractC3879d.f(e.a(this.id, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.channelId) * 31, 31, this.client), 31, this.country), 31, this.createDate), 31, this.createTime), 31), 31, this.img), 31), 31, this.isNew), 31, this.lang), 31, this.loginType), 31, this.name), 31), 31), 31, this.tz), 31), 31), 31, this.createLocalDate), 31, this.facebookState), 31, this.googleState), 31, this.email);
        Yue yue = this.yue;
        int iHashCode = (this.vip.hashCode() + ((iF + (yue == null ? 0 : yue.hashCode())) * 31)) * 31;
        UserSignData userSignData = this.signData;
        return Integer.hashCode(this.showTx) + e.a(this.channelBindType, e.a(this.isKol, e.a(this.isWhite, e.a(this.reReg, (iHashCode + (userSignData != null ? userSignData.hashCode() : 0)) * 31, 31), 31), 31), 31);
    }

    public final boolean isDayOfRegister() {
        return Intrinsics.areEqual(this.createLocalDate, C0404b.e(null, 3));
    }

    public final int isGuest() {
        return this.isGuest;
    }

    public final boolean isGuestState() {
        return this.isGuest == 1;
    }

    public final int isKol() {
        return this.isKol;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final int isWhite() {
        return this.isWhite;
    }

    public final void setChannelBindType(int i7) {
        this.channelBindType = i7;
    }

    public final void setChannelId(int i7) {
        this.channelId = i7;
    }

    public final void setClient(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.client = str;
    }

    public final void setCountry(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.country = str;
    }

    public final void setCreateDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createDate = str;
    }

    public final void setCreateLocalDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createLocalDate = str;
    }

    public final void setCreateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTime = str;
    }

    public final void setEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setFacebookState(boolean z3) {
        this.facebookState = z3;
    }

    public final void setGoogleState(boolean z3) {
        this.googleState = z3;
    }

    public final void setGuest(int i7) {
        this.isGuest = i7;
    }

    public final void setId(int i7) {
        this.id = i7;
    }

    public final void setImg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.img = str;
    }

    public final void setInviteQuality(int i7) {
        this.inviteQuality = i7;
    }

    public final void setKol(int i7) {
        this.isKol = i7;
    }

    public final void setLang(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lang = str;
    }

    public final void setLoginType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loginType = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNew(boolean z3) {
        this.isNew = z3;
    }

    public final void setParentId(int i7) {
        this.parentId = i7;
    }

    public final void setReReg(int i7) {
        this.reReg = i7;
    }

    public final void setShowTx(int i7) {
        this.showTx = i7;
    }

    public final void setSignData(UserSignData userSignData) {
        this.signData = userSignData;
    }

    public final void setStatus(int i7) {
        this.status = i7;
    }

    public final void setTz(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tz = str;
    }

    public final void setTzoffset(int i7) {
        this.tzoffset = i7;
    }

    public final void setVip(VipData vipData) {
        Intrinsics.checkNotNullParameter(vipData, "<set-?>");
        this.vip = vipData;
    }

    public final void setWhite(int i7) {
        this.isWhite = i7;
    }

    public final void setYue(Yue yue) {
        this.yue = yue;
    }

    public String toString() {
        int i7 = this.channelId;
        String str = this.client;
        String str2 = this.country;
        String str3 = this.createDate;
        String str4 = this.createTime;
        int i9 = this.id;
        String str5 = this.img;
        int i10 = this.isGuest;
        boolean z3 = this.isNew;
        String str6 = this.lang;
        String str7 = this.loginType;
        String str8 = this.name;
        int i11 = this.parentId;
        int i12 = this.status;
        String str9 = this.tz;
        int i13 = this.inviteQuality;
        int i14 = this.tzoffset;
        String str10 = this.createLocalDate;
        boolean z7 = this.facebookState;
        boolean z10 = this.googleState;
        String str11 = this.email;
        Yue yue = this.yue;
        VipData vipData = this.vip;
        UserSignData userSignData = this.signData;
        int i15 = this.reReg;
        int i16 = this.isWhite;
        int i17 = this.isKol;
        int i18 = this.channelBindType;
        int i19 = this.showTx;
        StringBuilder sbP = a.p(i7, "UserData(channelId=", ", client=", str, ", country=");
        AbstractC3879d.w(sbP, str2, ", createDate=", str3, ", createTime=");
        AbstractC3879d.u(i9, str4, ", id=", ", img=", sbP);
        AbstractC3879d.u(i10, str5, ", isGuest=", ", isNew=", sbP);
        sbP.append(z3);
        sbP.append(", lang=");
        sbP.append(str6);
        sbP.append(", loginType=");
        AbstractC3879d.w(sbP, str7, ", name=", str8, ", parentId=");
        e.v(sbP, i11, ", status=", i12, ", tz=");
        AbstractC3879d.u(i13, str9, ", inviteQuality=", ", tzoffset=", sbP);
        AbstractC4653o.c(i14, ", createLocalDate=", str10, ", facebookState=", sbP);
        sbP.append(z7);
        sbP.append(", googleState=");
        sbP.append(z10);
        sbP.append(", email=");
        sbP.append(str11);
        sbP.append(", yue=");
        sbP.append(yue);
        sbP.append(", vip=");
        sbP.append(vipData);
        sbP.append(", signData=");
        sbP.append(userSignData);
        sbP.append(", reReg=");
        e.v(sbP, i15, ", isWhite=", i16, ", isKol=");
        e.v(sbP, i17, ", channelBindType=", i18, ", showTx=");
        return AbstractC3879d.p(sbP, i19, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.channelId);
        dest.writeString(this.client);
        dest.writeString(this.country);
        dest.writeString(this.createDate);
        dest.writeString(this.createTime);
        dest.writeInt(this.id);
        dest.writeString(this.img);
        dest.writeInt(this.isGuest);
        dest.writeInt(this.isNew ? 1 : 0);
        dest.writeString(this.lang);
        dest.writeString(this.loginType);
        dest.writeString(this.name);
        dest.writeInt(this.parentId);
        dest.writeInt(this.status);
        dest.writeString(this.tz);
        dest.writeInt(this.inviteQuality);
        dest.writeInt(this.tzoffset);
        dest.writeString(this.createLocalDate);
        dest.writeInt(this.facebookState ? 1 : 0);
        dest.writeInt(this.googleState ? 1 : 0);
        dest.writeString(this.email);
        Yue yue = this.yue;
        if (yue == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            yue.writeToParcel(dest, flags);
        }
        this.vip.writeToParcel(dest, flags);
        UserSignData userSignData = this.signData;
        if (userSignData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            userSignData.writeToParcel(dest, flags);
        }
        dest.writeInt(this.reReg);
        dest.writeInt(this.isWhite);
        dest.writeInt(this.isKol);
        dest.writeInt(this.channelBindType);
        dest.writeInt(this.showTx);
    }

    public UserData(int i7, String client, String country, String createDate, String createTime, int i9, String img, int i10, boolean z3, String lang, String loginType, String name, int i11, int i12, String tz, int i13, int i14, String createLocalDate, boolean z7, boolean z10, String email, Yue yue, VipData vip, UserSignData userSignData, int i15, int i16, int i17, int i18, int i19) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(createDate, "createDate");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tz, "tz");
        Intrinsics.checkNotNullParameter(createLocalDate, "createLocalDate");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(vip, "vip");
        this.channelId = i7;
        this.client = client;
        this.country = country;
        this.createDate = createDate;
        this.createTime = createTime;
        this.id = i9;
        this.img = img;
        this.isGuest = i10;
        this.isNew = z3;
        this.lang = lang;
        this.loginType = loginType;
        this.name = name;
        this.parentId = i11;
        this.status = i12;
        this.tz = tz;
        this.inviteQuality = i13;
        this.tzoffset = i14;
        this.createLocalDate = createLocalDate;
        this.facebookState = z7;
        this.googleState = z10;
        this.email = email;
        this.yue = yue;
        this.vip = vip;
        this.signData = userSignData;
        this.reReg = i15;
        this.isWhite = i16;
        this.isKol = i17;
        this.channelBindType = i18;
        this.showTx = i19;
    }

    public /* synthetic */ UserData(int i7, String str, String str2, String str3, String str4, int i9, String str5, int i10, boolean z3, String str6, String str7, String str8, int i11, int i12, String str9, int i13, int i14, String str10, boolean z7, boolean z10, String str11, Yue yue, VipData vipData, UserSignData userSignData, int i15, int i16, int i17, int i18, int i19, int i20, DefaultConstructorMarker defaultConstructorMarker) {
        this((i20 & 1) != 0 ? 0 : i7, (i20 & 2) != 0 ? "" : str, (i20 & 4) != 0 ? "" : str2, (i20 & 8) != 0 ? "" : str3, (i20 & 16) != 0 ? "" : str4, (i20 & 32) != 0 ? 0 : i9, (i20 & 64) != 0 ? "" : str5, (i20 & 128) != 0 ? 0 : i10, (i20 & 256) != 0 ? false : z3, (i20 & 512) != 0 ? "" : str6, (i20 & 1024) != 0 ? "" : str7, (i20 & 2048) != 0 ? "" : str8, (i20 & 4096) != 0 ? 0 : i11, (i20 & 8192) != 0 ? 0 : i12, (i20 & 16384) != 0 ? "" : str9, (i20 & 32768) != 0 ? 0 : i13, (i20 & 65536) != 0 ? 0 : i14, (i20 & 131072) != 0 ? "" : str10, (i20 & 262144) != 0 ? false : z7, (i20 & 524288) != 0 ? false : z10, (i20 & 1048576) != 0 ? "" : str11, (i20 & 2097152) != 0 ? null : yue, (i20 & 4194304) != 0 ? new VipData(0, 0, 0L, null, 15, null) : vipData, (i20 & 8388608) == 0 ? userSignData : null, (i20 & 16777216) != 0 ? 0 : i15, (i20 & 33554432) != 0 ? 0 : i16, (i20 & 67108864) != 0 ? 0 : i17, (i20 & 134217728) != 0 ? 0 : i18, (i20 & C.ENCODING_PCM_MU_LAW) != 0 ? 0 : i19);
    }
}
