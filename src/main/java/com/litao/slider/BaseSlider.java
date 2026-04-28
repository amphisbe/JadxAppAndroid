package com.litao.slider;

import C.h;
import E5.b;
import M4.l;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.t;
import com.litao.slider.anim.ThumbValueAnimation;
import com.litao.slider.anim.TipViewAnimator;
import com.litao.slider.thumb.DefaultThumbDrawable;
import com.litao.slider.widget.TipViewContainer;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 à\u00022\u00020\u0001:\u0004à\u0002á\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u001f\u0010\u0016J/\u0010!\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b#\u0010$J/\u0010%\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b%\u0010\"J/\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b&\u0010$J'\u0010'\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b'\u0010\u001eJ/\u0010+\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0006H&¢\u0006\u0004\b+\u0010,J/\u0010-\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0006H&¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b/\u0010\u0016J'\u00102\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013H&¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013H&¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\n2\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0014¢\u0006\u0004\b8\u00109J/\u0010>\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0014¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\nH\u0014¢\u0006\u0004\b@\u0010\fJ\r\u0010A\u001a\u00020\u0006¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010BJ\r\u0010D\u001a\u00020\u0019¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\nH\u0014¢\u0006\u0004\bL\u0010\fJ\u000f\u0010M\u001a\u00020\nH\u0014¢\u0006\u0004\bM\u0010\fJ\u0017\u0010O\u001a\u00020\u00132\b\b\u0002\u0010N\u001a\u00020\u0013¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\n¢\u0006\u0004\bQ\u0010\fJ\r\u0010R\u001a\u00020\u0019¢\u0006\u0004\bR\u0010EJ\u001d\u0010S\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0006¢\u0006\u0004\bS\u00109J\u001f\u0010U\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010T\u001a\u00020\u0019¢\u0006\u0004\bU\u0010\u001cJ\u0015\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u0013¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\u0019¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\u0006¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\n2\b\b\u0002\u0010\\\u001a\u00020\u0006¢\u0006\u0004\b_\u0010^J\u0017\u0010a\u001a\u00020\n2\b\b\u0001\u0010`\u001a\u00020\u0006¢\u0006\u0004\ba\u0010^J\u0015\u0010d\u001a\u00020\n2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020\n2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bf\u0010eJ\u0015\u0010g\u001a\u00020\n2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bg\u0010eJ\u0015\u0010h\u001a\u00020\n2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bh\u0010eJ\u0015\u0010i\u001a\u00020\n2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bi\u0010eJ\u0017\u0010k\u001a\u00020\n2\b\b\u0001\u0010j\u001a\u00020\u0013¢\u0006\u0004\bk\u0010XJ\u0017\u0010n\u001a\u00020\n2\b\u0010m\u001a\u0004\u0018\u00010l¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020\n2\b\u0010p\u001a\u0004\u0018\u00010H¢\u0006\u0004\bq\u0010KJ\u0015\u0010s\u001a\u00020\n2\u0006\u0010r\u001a\u00020\u0006¢\u0006\u0004\bs\u0010^J\u0015\u0010t\u001a\u00020\n2\u0006\u0010c\u001a\u00020\u0006¢\u0006\u0004\bt\u0010^J'\u0010w\u001a\u00020\n2\u0006\u0010u\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\u00062\b\b\u0002\u0010`\u001a\u00020\u0006¢\u0006\u0004\bw\u0010xJ\u0015\u0010z\u001a\u00020\n2\u0006\u0010y\u001a\u00020\u0006¢\u0006\u0004\bz\u0010^J\u0015\u0010|\u001a\u00020\n2\u0006\u0010{\u001a\u00020\u0019¢\u0006\u0004\b|\u0010[J\u0015\u0010~\u001a\u00020\n2\u0006\u0010}\u001a\u00020b¢\u0006\u0004\b~\u0010eJ\u0017\u0010\u007f\u001a\u00020\n2\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\b\u007f\u0010eJ\u0017\u0010\u0080\u0001\u001a\u00020\n2\u0006\u0010r\u001a\u00020\u0013¢\u0006\u0005\b\u0080\u0001\u0010XJ\u0018\u0010\u0082\u0001\u001a\u00020\n2\u0007\u0010\u0081\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u0082\u0001\u0010[J\u001a\u0010\u0084\u0001\u001a\u00020\n2\t\b\u0001\u0010\u0083\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0084\u0001\u0010^J\u0017\u0010\u0084\u0001\u001a\u00020\n2\u0006\u0010I\u001a\u00020H¢\u0006\u0005\b\u0084\u0001\u0010KJ\u0018\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010\u0085\u0001\u001a\u00020b¢\u0006\u0005\b\u0086\u0001\u0010eJ\u0019\u0010\u0087\u0001\u001a\u00020\n2\b\b\u0001\u0010`\u001a\u00020\u0006¢\u0006\u0005\b\u0087\u0001\u0010^J\u0018\u0010\u0089\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u0089\u0001\u0010XJ\u001a\u0010\u008b\u0001\u001a\u00020\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010b¢\u0006\u0005\b\u008b\u0001\u0010eJ\u0018\u0010\u008d\u0001\u001a\u00020\n2\u0007\u0010\u008c\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u008d\u0001\u0010XJ\u001a\u0010\u008f\u0001\u001a\u00020\n2\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u008f\u0001\u0010^J\u0017\u0010\u0090\u0001\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\u0019¢\u0006\u0005\b\u0090\u0001\u0010[J\u0018\u0010\u0092\u0001\u001a\u00020\n2\u0007\u0010\u0091\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u0092\u0001\u0010[J\u0017\u0010\u0093\u0001\u001a\u00020\n2\u0006\u0010y\u001a\u00020\u0006¢\u0006\u0005\b\u0093\u0001\u0010^J\u0019\u0010\u0094\u0001\u001a\u00020\n2\b\b\u0001\u0010c\u001a\u00020\u0006¢\u0006\u0005\b\u0094\u0001\u0010^J\u0019\u0010\u0095\u0001\u001a\u00020\n2\b\b\u0001\u0010c\u001a\u00020\u0006¢\u0006\u0005\b\u0095\u0001\u0010^J\u0018\u0010\u0097\u0001\u001a\u00020\n2\u0007\u0010\u0096\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u0097\u0001\u0010[J\u0017\u0010\u0098\u0001\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\u0019¢\u0006\u0005\b\u0098\u0001\u0010[J\u0018\u0010\u009a\u0001\u001a\u00020\n2\u0007\u0010\u0099\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u009a\u0001\u0010^J\u0019\u0010\u009c\u0001\u001a\u00020\n2\u0007\u0010\u009b\u0001\u001a\u00020\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001a\u0010 \u0001\u001a\u00020\n2\b\u0010\u009f\u0001\u001a\u00030\u009e\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001J\u000f\u0010¢\u0001\u001a\u00020\u0019¢\u0006\u0005\b¢\u0001\u0010EJ\u000f\u0010£\u0001\u001a\u00020\u0019¢\u0006\u0005\b£\u0001\u0010EJ\u001b\u0010¥\u0001\u001a\u00020\u00062\u0007\u0010¤\u0001\u001a\u00020bH\u0007¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0010\u0010§\u0001\u001a\u00020\u0013¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0010\u0010©\u0001\u001a\u00020\u0013¢\u0006\u0006\b©\u0001\u0010¨\u0001J&\u0010¬\u0001\u001a\u00020\n2\b\b\u0002\u0010T\u001a\u00020\u00192\n\b\u0002\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J&\u0010®\u0001\u001a\u00020\n2\b\b\u0002\u0010T\u001a\u00020\u00192\n\b\u0002\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b®\u0001\u0010\u00ad\u0001J\u0019\u0010¯\u0001\u001a\u00020\n2\b\b\u0002\u0010T\u001a\u00020\u0019¢\u0006\u0005\b¯\u0001\u0010[J\u0011\u0010°\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b°\u0001\u0010\fJ\u001c\u0010³\u0001\u001a\u00020\u00192\b\u0010²\u0001\u001a\u00030±\u0001H\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J\u000f\u0010µ\u0001\u001a\u00020\u0019¢\u0006\u0005\bµ\u0001\u0010EJ\u0015\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001H\u0014¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001e\u0010º\u0001\u001a\u00020\n2\n\u0010¹\u0001\u001a\u0005\u0018\u00010¶\u0001H\u0014¢\u0006\u0006\bº\u0001\u0010»\u0001J-\u0010¼\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0005\b¼\u0001\u0010\tJ#\u0010¾\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0007\u0010½\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\"\u0010À\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÀ\u0001\u0010¿\u0001J\"\u0010Á\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÁ\u0001\u0010¿\u0001J\"\u0010Â\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÂ\u0001\u0010¿\u0001J\"\u0010Ã\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÃ\u0001\u0010¿\u0001J\"\u0010Ä\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÄ\u0001\u0010¿\u0001J\"\u0010Å\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÅ\u0001\u0010¿\u0001J\u001b\u0010Ç\u0001\u001a\u00020\n2\u0007\u0010Æ\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J#\u0010Ê\u0001\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010É\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0011\u0010Ì\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\bÌ\u0001\u0010\fJ\u0011\u0010Í\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\bÍ\u0001\u0010\fJ\u0011\u0010Î\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\bÎ\u0001\u0010\fJ\u0011\u0010Ï\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\bÏ\u0001\u0010\fJ#\u0010Ð\u0001\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010T\u001a\u00020\u0019H\u0002¢\u0006\u0005\bÐ\u0001\u0010\u001cJ\u001a\u0010Ò\u0001\u001a\u00020\u00132\u0007\u0010Ñ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÒ\u0001\u0010PJ\u001a\u0010Ó\u0001\u001a\u00020\u00132\u0007\u0010Ñ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÓ\u0001\u0010PJ\u001a\u0010Õ\u0001\u001a\u00020\u00132\u0007\u0010Ô\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÕ\u0001\u0010PJ\u001a\u0010×\u0001\u001a\u00020\u00132\u0007\u0010Ö\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b×\u0001\u0010PJ\u0019\u0010Ø\u0001\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0005\bØ\u0001\u0010PJ\u0019\u0010Ù\u0001\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÙ\u0001\u0010PJ$\u0010Ü\u0001\u001a\u00020\u00132\u0007\u0010Ú\u0001\u001a\u00020\u00132\u0007\u0010Û\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u0011\u0010Þ\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\bÞ\u0001\u0010EJ\u001d\u0010à\u0001\u001a\u0004\u0018\u00010H2\u0007\u0010ß\u0001\u001a\u00020HH\u0002¢\u0006\u0006\bà\u0001\u0010á\u0001J#\u0010ä\u0001\u001a\u00020\n2\u0007\u0010â\u0001\u001a\u00020\u00062\u0007\u0010ã\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bä\u0001\u00109J0\u0010å\u0001\u001a\u00020\n2\u0006\u0010I\u001a\u00020H2\t\b\u0002\u0010â\u0001\u001a\u00020\u00062\t\b\u0002\u0010ã\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001c\u0010ç\u0001\u001a\u00020\n2\b\u0010²\u0001\u001a\u00030±\u0001H\u0002¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001c\u0010é\u0001\u001a\u00020\n2\b\u0010²\u0001\u001a\u00030±\u0001H\u0002¢\u0006\u0006\bé\u0001\u0010è\u0001J8\u0010ë\u0001\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\t\b\u0002\u0010Ô\u0001\u001a\u00020\u00132\t\b\u0002\u0010ê\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0011\u0010í\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\bí\u0001\u0010\fJ\u001c\u0010î\u0001\u001a\u00020\n2\b\u0010²\u0001\u001a\u00030±\u0001H\u0002¢\u0006\u0006\bî\u0001\u0010è\u0001J\u0011\u0010ï\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\bï\u0001\u0010EJ&\u0010ò\u0001\u001a\u00020\u00192\b\u0010ð\u0001\u001a\u00030±\u00012\b\u0010ñ\u0001\u001a\u00030±\u0001H\u0002¢\u0006\u0006\bò\u0001\u0010ó\u0001J#\u0010õ\u0001\u001a\u00020\n2\u0007\u0010I\u001a\u00030ô\u00012\u0006\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0006\bõ\u0001\u0010ö\u0001R\u0019\u0010÷\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001a\u0010ú\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001a\u0010ü\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010û\u0001R\u001a\u0010ý\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010û\u0001R\u001a\u0010þ\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010û\u0001R\u001a\u0010ÿ\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010û\u0001R\u001a\u0010\u0080\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010û\u0001R\u001a\u0010\u0081\u0002\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010û\u0001R\u0019\u0010\u0082\u0002\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0019\u0010\u0084\u0002\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0083\u0002R\u0019\u0010\u0085\u0002\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0083\u0002R\u0019\u0010\u0086\u0002\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0083\u0002R\u0019\u0010\u0087\u0002\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0083\u0002R\u0019\u0010\u0088\u0002\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0083\u0002R\u0019\u0010\u0085\u0001\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0002R\u0018\u0010\u008a\u0002\u001a\u00030\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001b\u0010\u008c\u0002\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0017\u0010u\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bu\u0010ø\u0001R\u0017\u0010v\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bv\u0010ø\u0001R\u0019\u0010\u008e\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010ø\u0001R\u0019\u0010\u008f\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u0019\u0010\u0091\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0018\u0010\u0094\u0002\u001a\u00030\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0019\u0010\u0096\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0092\u0002R\u001c\u0010\u0097\u0002\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0019\u0010\u0099\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010ø\u0001R\u0017\u0010j\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010\u0090\u0002R\u0017\u0010\u009a\u0002\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0017\u0010\u009c\u0002\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009b\u0002R\u0017\u0010\u009d\u0002\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009b\u0002R\u0019\u0010\u009e\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010ø\u0001R\u0019\u0010\u009f\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010ø\u0001R\u0019\u0010 \u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010\u0092\u0002R\u0019\u0010¡\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010ø\u0001R\u0019\u0010¢\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010ø\u0001R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R\u0019\u0010¥\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010ø\u0001R\u0019\u0010¦\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010\u0090\u0002R\u0019\u0010§\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010\u0090\u0002R\u0019\u0010¨\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010\u0090\u0002R\u0019\u0010©\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010\u0092\u0002R\u0019\u0010ª\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010\u0092\u0002R\u001a\u0010¬\u0002\u001a\u00030«\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R\u0019\u0010®\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0002\u0010\u0092\u0002R\u0019\u0010¯\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010\u0092\u0002R'\u0010°\u0002\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b°\u0002\u0010\u0092\u0002\u001a\u0005\b±\u0002\u0010E\"\u0005\b²\u0002\u0010[R'\u0010³\u0002\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b³\u0002\u0010\u0092\u0002\u001a\u0005\b´\u0002\u0010E\"\u0005\bµ\u0002\u0010[R'\u0010¶\u0002\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¶\u0002\u0010\u0092\u0002\u001a\u0005\b·\u0002\u0010E\"\u0005\b¸\u0002\u0010[R'\u0010¹\u0002\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¹\u0002\u0010\u0092\u0002\u001a\u0005\b¹\u0002\u0010E\"\u0005\bº\u0002\u0010[R0\u0010»\u0002\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b»\u0002\u0010\u0090\u0002\u001a\u0006\b¼\u0002\u0010¨\u0001\"\u0005\b½\u0002\u0010XR0\u0010¾\u0002\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b¾\u0002\u0010\u0090\u0002\u001a\u0006\b¿\u0002\u0010¨\u0001\"\u0005\bÀ\u0002\u0010XR(\u0010\u0018\u001a\u00020\u00132\u0007\u0010Á\u0002\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u0018\u0010\u0090\u0002\u001a\u0006\bÂ\u0002\u0010¨\u0001R(\u0010V\u001a\u00020\u00132\u0007\u0010Á\u0002\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bV\u0010\u0090\u0002\u001a\u0006\bÃ\u0002\u0010¨\u0001R0\u0010Ä\u0002\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÄ\u0002\u0010\u0090\u0002\u001a\u0006\bÅ\u0002\u0010¨\u0001\"\u0005\bÆ\u0002\u0010XR'\u0010Ç\u0002\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÇ\u0002\u0010\u0092\u0002\u001a\u0005\bÈ\u0002\u0010E\"\u0005\bÉ\u0002\u0010[R\u0019\u0010Ê\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010ø\u0001R\u0019\u0010Ë\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010ø\u0001R\u0019\u0010Ì\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0002\u0010ø\u0001R\u0019\u0010Í\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010ø\u0001R1\u0010Î\u0002\u001a\u00020\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\bÎ\u0002\u0010ø\u0001\u001a\u0005\bÏ\u0002\u0010B\"\u0005\bÐ\u0002\u0010^R'\u0010Ñ\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÑ\u0002\u0010ø\u0001\u001a\u0005\bÒ\u0002\u0010B\"\u0005\bÓ\u0002\u0010^R'\u0010Ô\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÔ\u0002\u0010ø\u0001\u001a\u0005\bÕ\u0002\u0010B\"\u0005\bÖ\u0002\u0010^R\u001a\u0010Ø\u0002\u001a\u00030×\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010Ù\u0002R\u0019\u0010Ú\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010ø\u0001R\u0017\u0010Û\u0002\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R1\u0010Ý\u0002\u001a\u00020\u00062\b\b\u0001\u0010`\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\bÝ\u0002\u0010ø\u0001\u001a\u0005\bÞ\u0002\u0010B\"\u0005\bß\u0002\u0010^¨\u0006â\u0002"}, d2 = {"Lcom/litao/slider/BaseSlider;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LJ9/A;", "updateDirtyData", "()V", "onStartTacking", "onStopTacking", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "trackRect", "", "trackCenter", "onDrawBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "onDrawAfter", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "fromUser", "onValueChanged", "(FZ)V", "dispatchDrawInactiveTrackBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)Z", "drawInactiveTrackAfter", "inactiveTrackRect", "dispatchDrawTrackBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)Z", "drawTrackAfter", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)V", "dispatchDrawSecondaryTrackBefore", "drawSecondaryTrackAfter", "dispatchDrawIndicatorsBefore", "Landroid/graphics/PointF;", "indicatorPoint", TextureRenderKeys.KEY_IS_INDEX, "dispatchDrawIndicatorBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)Z", "drawIndicatorAfter", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)V", "drawIndicatorsAfter", "cx", "cy", "dispatchDrawThumbBefore", "(Landroid/graphics/Canvas;FF)Z", "drawThumbAfter", "(Landroid/graphics/Canvas;FF)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", SRStrategy.MEDIAINFO_KEY_WIDTH, "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "drawableStateChanged", "paddingVDiff", "()I", "paddingHDiff", "isVertical", "()Z", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "onAttachedToWindow", "onDetachedFromWindow", t.f21486c, "percentValue", "(F)F", "updateViewLayout", "viewHeightChanged", "updateTrackSize", "animated", "setValue", "secondaryValue", "setSecondaryValue", "(F)V", "enable", "setEnableAutoHPadding", "(Z)V", "padding", "setTrackInnerVPadding", "(I)V", "setTrackInnerHPadding", "radius", "setTrackCornersRadius", "Landroid/content/res/ColorStateList;", TtmlNode.ATTR_TTS_COLOR, "setTrackTintList", "(Landroid/content/res/ColorStateList;)V", "setTrackSecondaryTintList", "setTrackInactiveTintList", "setTicksTintList", "setTicksInactiveTintList", "tickRadius", "setTickRadius", "", MimeTypes.BASE_TYPE_TEXT, "setThumbText", "(Ljava/lang/String;)V", RewardPlus.ICON, "setThumbIcon", "size", "setThumbIconSize", "setThumbIconTintColor", "thumbWidth", "thumbHeight", "setThumbWidthAndHeight", "(III)V", "offset", "setThumbVOffset", "isInBounds", "setThumbWithinTrackBounds", "thumbColor", "setThumbTintList", "setThumbTextTintList", "setThumbTextSize", "isBold", "setThumbTextBold", "drawableResId", "setThumbCustomDrawable", "haloColor", "setHaloTintList", "setHaloRadius", "elevation", "setThumbElevation", "thumbStrokeColor", "setThumbStrokeColor", "thumbStrokeWidth", "setThumbStrokeWidth", "shadowColor", "setThumbShadowColor", "setEnableDrawHalo", "visibility", "setTipViewVisibility", "setTipVerticalOffset", "setTipBackground", "setTipTextColor", "isAutoChange", "setTipTextAutoChange", "setTipViewClippingEnabled", "mode", "setTouchMode", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "addCustomTipView", "(Landroid/view/View;)V", "Lcom/litao/slider/anim/TipViewAnimator;", "animator", "createTipAnimation", "(Lcom/litao/slider/anim/TipViewAnimator;)V", "enableStepMode", "shouldDrawCompatHalo", "colorStateList", "getColorForState", "(Landroid/content/res/ColorStateList;)I", "getThumbCenterX", "()F", "getThumbCenterY", "", "delayMillis", "showThumb", "(ZJ)V", "hideThumb", "toggleThumbVisibility", "onProgressAnimEnd", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "isRtl", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "processAttributes", "yCenter", "drawDebugArea", "(Landroid/graphics/Canvas;F)V", "drawTrack", "drawSecondaryTrack", "drawInactiveTrack", "drawThumb", "drawCompatHaloIfNeed", "drawTicks", "rectF", "trackCompatRtl", "(Landroid/graphics/RectF;)V", NotificationCompat.CATEGORY_PROGRESS, "updateTrackRect", "(FF)V", "validateDirtyData", "validateValueFrom", "validateValueTo", "validateValue", "updateValue", "pos", "snapStepPos", "getValueByTouchPos", "touchX", "getTouchPosByX", "touchY", "getTouchPosByY", "getCoordinateXByValue", "getCoordinateYByValue", TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y, "getTouchValue", "(FF)F", "isInVerticalScrollingContainer", "originalDrawable", "initializeCustomThumbDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "width", "height", "adjustThumbDrawableBounds", "adjustCustomThumbDrawableBounds", "(Landroid/graphics/drawable/Drawable;II)V", "startTacking", "(Landroid/view/MotionEvent;)V", "stopTacking", "touchRawX", "valueChanged", "(FZFF)V", "updateHaloHotspot", "trackTouchEvent", "enableTouch", "startEvent", "endEvent", "isClickTouch", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z", "Landroid/graphics/drawable/RippleDrawable;", "hookRippleRadius", "(Landroid/graphics/drawable/RippleDrawable;I)V", "mOrientation", "I", "Landroid/graphics/Paint;", "trackPaint", "Landroid/graphics/Paint;", "trackSecondaryPaint", "ticksPaint", "inactiveTicksPaint", "inactiveTrackPaint", "haloPaint", "debugPaint", "trackColor", "Landroid/content/res/ColorStateList;", "trackSecondaryColor", "trackColorInactive", "ticksColor", "ticksColorInactive", "thumbTextColor", "Lcom/litao/slider/thumb/DefaultThumbDrawable;", "defaultThumbDrawable", "Lcom/litao/slider/thumb/DefaultThumbDrawable;", "customThumbDrawable", "Landroid/graphics/drawable/Drawable;", "thumbVOffset", "thumbElevation", "F", "isThumbWithinTrackBounds", "Z", "Lcom/litao/slider/anim/ThumbValueAnimation;", "thumbAnimation", "Lcom/litao/slider/anim/ThumbValueAnimation;", "enableDrawHalo", "haloDrawable", "Landroid/graphics/drawable/RippleDrawable;", "haloRadius", "trackRectF", "Landroid/graphics/RectF;", "inactiveTrackRectF", "viewRectF", "thumbOffset", "trackInnerHPadding", "enableAutoHPadding", "trackInnerVPadding", "trackCornerRadius", "lastTouchEvent", "Landroid/view/MotionEvent;", "scaledTouchSlop", "touchDownX", "touchDownY", "touchDownDiff", "isDragging", "isTackingStart", "Lcom/litao/slider/widget/TipViewContainer;", "tipView", "Lcom/litao/slider/widget/TipViewContainer;", "isShowTipView", "hasDirtyData", "enableHapticFeedback", "getEnableHapticFeedback", "setEnableHapticFeedback", "ignoreGlobalHapticFeedbackSetting", "getIgnoreGlobalHapticFeedbackSetting", "setIgnoreGlobalHapticFeedbackSetting", "enableProgressAnim", "getEnableProgressAnim", "setEnableProgressAnim", "isConsecutiveProgress", "setConsecutiveProgress", "valueFrom", "getValueFrom", "setValueFrom", "valueTo", "getValueTo", "setValueTo", "<set-?>", "getValue", "getSecondaryValue", "stepSize", "getStepSize", "setStepSize", "tickVisible", "getTickVisible", "setTickVisible", "sourceViewHeight", "sourceViewWidth", "viewHeight", "viewWidth", "trackThickness", "getTrackThickness", "setTrackThickness", "trackHeight", "getTrackHeight", "setTrackHeight", "trackWidth", "getTrackWidth", "setTrackWidth", "Landroid/animation/ValueAnimator;", "progressAnimator", "Landroid/animation/ValueAnimator;", "sliderTouchMode", "tickPoint", "Landroid/graphics/PointF;", "thumbRadius", "getThumbRadius", "setThumbRadius", "Companion", "SavedState", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class BaseSlider extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean DEBUG_MODE = false;
    private static final int HALO_ALPHA = 63;
    private static final int HIGH_QUALITY_FLAGS = 5;
    public static final int HORIZONTAL = 0;
    private static final int MODE_DISABLE_CLICK_TOUCH = 2;
    private static final int MODE_DISABLE_TOUCH = 1;
    private static final int MODE_NORMAL = 0;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    private Drawable customThumbDrawable;
    private Paint debugPaint;
    private final DefaultThumbDrawable defaultThumbDrawable;
    private boolean enableAutoHPadding;
    private boolean enableDrawHalo;
    private boolean enableHapticFeedback;
    private boolean enableProgressAnim;
    private ColorStateList haloColor;
    private RippleDrawable haloDrawable;
    private Paint haloPaint;
    private int haloRadius;
    private boolean hasDirtyData;
    private boolean ignoreGlobalHapticFeedbackSetting;
    private Paint inactiveTicksPaint;
    private Paint inactiveTrackPaint;
    private final RectF inactiveTrackRectF;
    private boolean isConsecutiveProgress;
    private boolean isDragging;
    private boolean isShowTipView;
    private boolean isTackingStart;
    private boolean isThumbWithinTrackBounds;
    private MotionEvent lastTouchEvent;
    private int mOrientation;
    private ValueAnimator progressAnimator;
    private int scaledTouchSlop;
    private float secondaryValue;
    private int sliderTouchMode;
    private int sourceViewHeight;
    private int sourceViewWidth;
    private float stepSize;
    private final ThumbValueAnimation thumbAnimation;
    private float thumbElevation;
    private int thumbHeight;
    private int thumbOffset;
    private int thumbRadius;
    private ColorStateList thumbTextColor;
    private int thumbVOffset;
    private int thumbWidth;
    private final PointF tickPoint;
    private float tickRadius;
    private boolean tickVisible;
    private ColorStateList ticksColor;
    private ColorStateList ticksColorInactive;
    private Paint ticksPaint;
    private TipViewContainer tipView;
    private float touchDownDiff;
    private float touchDownX;
    private float touchDownY;
    private ColorStateList trackColor;
    private ColorStateList trackColorInactive;
    private int trackCornerRadius;
    private int trackHeight;
    private int trackInnerHPadding;
    private int trackInnerVPadding;
    private Paint trackPaint;
    private final RectF trackRectF;
    private ColorStateList trackSecondaryColor;
    private Paint trackSecondaryPaint;
    private int trackThickness;
    private int trackWidth;
    private float value;
    private float valueFrom;
    private float valueTo;
    private int viewHeight;
    private final RectF viewRectF;
    private int viewWidth;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/litao/slider/BaseSlider$Companion;", "", "()V", "DEBUG_MODE", "", "getDEBUG_MODE", "()Z", "setDEBUG_MODE", "(Z)V", "HALO_ALPHA", "", "HIGH_QUALITY_FLAGS", "HORIZONTAL", "MODE_DISABLE_CLICK_TOUCH", "MODE_DISABLE_TOUCH", "MODE_NORMAL", "UNSET", "VERTICAL", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getDEBUG_MODE() {
            return BaseSlider.DEBUG_MODE;
        }

        public final void setDEBUG_MODE(boolean z3) {
            BaseSlider.DEBUG_MODE = z3;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/litao/slider/BaseSlider$SavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "superState", "<init>", "(Landroid/os/Parcelable;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "F", "getValue", "()F", "setValue", "(F)V", "secondaryValue", "getSecondaryValue", "setSecondaryValue", "CREATOR", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SavedState extends View.BaseSavedState {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private float secondaryValue;
        private float value;

        /* JADX INFO: renamed from: com.litao.slider.BaseSlider$SavedState$CREATOR, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/litao/slider/BaseSlider$SavedState$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/litao/slider/BaseSlider$SavedState;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/litao/slider/BaseSlider$SavedState;", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion implements Parcelable.Creator<SavedState> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public final float getSecondaryValue() {
            return this.secondaryValue;
        }

        public final float getValue() {
            return this.value;
        }

        public final void setSecondaryValue(float f5) {
            this.secondaryValue = f5;
        }

        public final void setValue(float f5) {
            this.value = f5;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            super.writeToParcel(parcel, flags);
            parcel.writeFloat(this.value);
            parcel.writeFloat(this.secondaryValue);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel parcel) {
            super(parcel);
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.value = parcel.readFloat();
            this.secondaryValue = parcel.readFloat();
        }
    }

    public /* synthetic */ BaseSlider(Context context, AttributeSet attributeSet, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7);
    }

    private final void adjustCustomThumbDrawableBounds(Drawable drawable, int width, int height) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, width, height);
        } else {
            float fMax = Math.max(width, height) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public static /* synthetic */ void adjustCustomThumbDrawableBounds$default(BaseSlider baseSlider, Drawable drawable, int i7, int i9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustCustomThumbDrawableBounds");
        }
        if ((i10 & 2) != 0) {
            i7 = baseSlider.thumbWidth;
        }
        if ((i10 & 4) != 0) {
            i9 = baseSlider.thumbHeight;
        }
        baseSlider.adjustCustomThumbDrawableBounds(drawable, i7, i9);
    }

    private final void adjustThumbDrawableBounds(int width, int height) {
        this.defaultThumbDrawable.setBounds(0, 0, width, height);
        Drawable drawable = this.customThumbDrawable;
        if (drawable != null) {
            adjustCustomThumbDrawableBounds(drawable, width, height);
        }
    }

    private final void drawCompatHaloIfNeed(Canvas canvas, float trackCenter) {
        float fPercentValue;
        if (shouldDrawCompatHalo() && this.enableDrawHalo) {
            if (isVertical()) {
                fPercentValue = trackCenter;
            } else {
                fPercentValue = (percentValue(this.value) * (this.trackWidth - (this.thumbOffset * 2))) + getPaddingStart() + this.trackInnerHPadding + this.thumbOffset;
            }
            if (isVertical()) {
                trackCenter = getPaddingTop() + this.trackInnerVPadding + this.thumbOffset + ((1 - percentValue(this.value)) * (this.trackHeight - (this.thumbOffset * 2)));
            }
            if (getParent() instanceof ViewGroup) {
                ViewParent parent = getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).setClipChildren(false);
            }
            canvas.drawCircle(fPercentValue, trackCenter, this.haloRadius, this.haloPaint);
        }
    }

    private final void drawDebugArea(Canvas canvas, float yCenter) {
        if (DEBUG_MODE) {
            this.debugPaint.setColor(-65536);
            float f5 = 1;
            float f10 = f5 + 0.0f;
            canvas.drawRect(f10, f10, canvas.getWidth() - f5, canvas.getHeight() - f5, this.debugPaint);
            this.debugPaint.setColor(-16776961);
            canvas.drawLine(0.0f, canvas.getHeight() / 2.0f, canvas.getWidth(), canvas.getHeight() / 2.0f, this.debugPaint);
            canvas.drawLine(canvas.getWidth() / 2.0f, 0.0f, canvas.getWidth() / 2.0f, canvas.getHeight(), this.debugPaint);
            this.debugPaint.setColor(-16711936);
            float f11 = this.viewRectF.left;
            canvas.drawLine(f11, 0.0f, f11, canvas.getHeight(), this.debugPaint);
            float f12 = this.viewRectF.right;
            canvas.drawLine(f12, 0.0f, f12, canvas.getHeight(), this.debugPaint);
            canvas.drawLine(0.0f, this.viewRectF.top, canvas.getWidth(), this.viewRectF.top, this.debugPaint);
            canvas.drawLine(0.0f, this.viewRectF.bottom, canvas.getWidth(), this.viewRectF.bottom, this.debugPaint);
        }
    }

    private final void drawInactiveTrack(Canvas canvas, float trackCenter) {
        RectF rectF = this.inactiveTrackRectF;
        if (isVertical()) {
            rectF.set(trackCenter - (this.trackThickness / 2.0f), getPaddingTop() + 0.0f + this.trackInnerVPadding, (this.trackThickness / 2.0f) + trackCenter, (getMeasuredHeight() - getPaddingBottom()) - this.trackInnerVPadding);
        } else {
            rectF.set(getPaddingStart() + 0.0f + this.trackInnerHPadding, trackCenter - (this.trackThickness / 2.0f), (getMeasuredWidth() - getPaddingEnd()) - this.trackInnerHPadding, (this.trackThickness / 2.0f) + trackCenter);
        }
        updateTrackRect(trackCenter, (!isRtl() || isVertical()) ? 1.0f : 0.0f);
        if (!dispatchDrawInactiveTrackBefore(canvas, this.trackRectF, trackCenter)) {
            int i7 = this.trackCornerRadius;
            float f5 = i7 == -1 ? this.trackThickness / 2.0f : i7;
            canvas.drawRoundRect(this.trackRectF, f5, f5, this.inactiveTrackPaint);
        }
        drawInactiveTrackAfter(canvas, this.trackRectF, trackCenter);
    }

    private final void drawSecondaryTrack(Canvas canvas, float trackCenter) {
        updateTrackRect(trackCenter, percentValue(this.secondaryValue));
        if (!dispatchDrawSecondaryTrackBefore(canvas, this.trackRectF, this.inactiveTrackRectF, trackCenter)) {
            int i7 = this.trackCornerRadius;
            float f5 = i7 == -1 ? this.trackThickness / 2.0f : i7;
            if (this.secondaryValue > this.valueFrom) {
                canvas.drawRoundRect(this.trackRectF, f5, f5, this.trackSecondaryPaint);
            }
        }
        drawSecondaryTrackAfter(canvas, this.trackRectF, this.inactiveTrackRectF, trackCenter);
    }

    private final void drawThumb(Canvas canvas, float trackCenter) {
        if (this.thumbAnimation.isThumbHidden()) {
            return;
        }
        Drawable drawable = this.customThumbDrawable;
        if (drawable == null) {
            drawable = this.defaultThumbDrawable;
        }
        float fWidth = isVertical() ? trackCenter - (drawable.getBounds().width() / 2.0f) : getPaddingStart() + this.trackInnerHPadding + this.thumbOffset + (percentValue(this.value) * (this.trackWidth - (this.thumbOffset * 2)));
        float fPercentValue = isVertical() ? ((1 - percentValue(this.value)) * (this.trackHeight - (this.thumbOffset * 2))) + getPaddingTop() + this.trackInnerVPadding + this.thumbOffset : this.thumbVOffset + (trackCenter - (drawable.getBounds().height() / 2.0f));
        float fWidth2 = isVertical() ? fWidth : fWidth - (drawable.getBounds().width() / 2.0f);
        if (isVertical()) {
            fPercentValue -= drawable.getBounds().height() / 2.0f;
        }
        if (!dispatchDrawThumbBefore(canvas, fWidth, trackCenter)) {
            int iSave = canvas.save();
            canvas.translate(fWidth2, fPercentValue);
            try {
                drawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        drawThumbAfter(canvas, fWidth, trackCenter);
    }

    private final void drawTicks(Canvas canvas, float trackCenter) {
        float fPercentValue;
        int i7;
        float paddingStart;
        float f5;
        if (enableStepMode() && this.tickVisible) {
            float f10 = ((isVertical() ? this.trackHeight : this.trackWidth) - (this.thumbOffset * 2)) - (this.tickRadius * 2);
            float f11 = 1;
            int i9 = (int) (((this.valueTo - this.valueFrom) / this.stepSize) + f11);
            float f12 = f10 / (i9 - 1);
            if (isVertical()) {
                fPercentValue = ((f11 - percentValue(this.value)) * getHeight()) + getPaddingTop() + this.trackInnerVPadding;
                i7 = this.thumbOffset;
            } else {
                fPercentValue = (percentValue(this.value) * this.trackWidth) + getPaddingStart() + this.trackInnerHPadding;
                i7 = this.thumbOffset;
            }
            float f13 = fPercentValue + i7;
            if (!dispatchDrawIndicatorsBefore(canvas, this.trackRectF, trackCenter)) {
                for (int i10 = 0; i10 < i9; i10++) {
                    if (isVertical()) {
                        paddingStart = getPaddingTop() + this.trackInnerVPadding + this.thumbOffset;
                        f5 = this.tickRadius;
                    } else {
                        paddingStart = getPaddingStart() + this.trackInnerHPadding + this.thumbOffset;
                        f5 = this.tickRadius;
                    }
                    float f14 = (i10 * f12) + paddingStart + f5;
                    Paint paint = f14 <= f13 ? isVertical() ? this.inactiveTicksPaint : this.ticksPaint : isVertical() ? this.ticksPaint : this.inactiveTicksPaint;
                    PointF pointF = this.tickPoint;
                    if (isVertical()) {
                        pointF.x = trackCenter;
                        pointF.y = f14;
                    } else {
                        pointF.x = f14;
                        pointF.y = trackCenter;
                    }
                    if (!dispatchDrawIndicatorBefore(canvas, this.trackRectF, this.tickPoint, i10)) {
                        PointF pointF2 = this.tickPoint;
                        canvas.drawCircle(pointF2.x, pointF2.y, this.tickRadius, paint);
                    }
                    drawIndicatorAfter(canvas, this.trackRectF, this.tickPoint, i10);
                }
            }
            drawIndicatorsAfter(canvas, this.trackRectF, trackCenter);
        }
    }

    private final void drawTrack(Canvas canvas, float trackCenter) {
        updateTrackRect(trackCenter, percentValue(this.value));
        if (!dispatchDrawTrackBefore(canvas, this.trackRectF, this.inactiveTrackRectF, trackCenter)) {
            int i7 = this.trackCornerRadius;
            float f5 = i7 == -1 ? this.trackThickness / 2.0f : i7;
            if (this.value > this.valueFrom) {
                canvas.drawRoundRect(this.trackRectF, f5, f5, this.trackPaint);
            }
        }
        drawTrackAfter(canvas, this.trackRectF, this.inactiveTrackRectF, trackCenter);
    }

    private final boolean enableTouch() {
        return isEnabled() && this.sliderTouchMode != 1;
    }

    private final float getCoordinateXByValue(float value) {
        float paddingStart = getPaddingStart() + this.trackInnerHPadding;
        float f5 = this.trackWidth;
        float f10 = this.valueFrom;
        return (((value - f10) / (this.valueTo - f10)) * f5) + paddingStart;
    }

    private final float getCoordinateYByValue(float value) {
        float paddingTop = getPaddingTop() + this.trackInnerVPadding;
        float f5 = this.trackHeight;
        float f10 = this.valueFrom;
        return ((1.0f - ((value - f10) / (this.valueTo - f10))) * f5) + paddingTop;
    }

    private final float getTouchPosByX(float touchX) {
        float fI = a.i(((touchX - getPaddingStart()) - this.trackInnerHPadding) / this.trackWidth, 0.0f, 1.0f);
        return isRtl() ? 1 - fI : fI;
    }

    private final float getTouchPosByY(float touchY) {
        return 1 - a.i(((touchY - getPaddingTop()) - this.trackInnerVPadding) / this.trackHeight, 0.0f, 1.0f);
    }

    private final float getTouchValue(float x3, float y10) {
        return getValueByTouchPos(isVertical() ? getTouchPosByY(y10) : getTouchPosByX(x3));
    }

    private final float getValueByTouchPos(float pos) {
        float fSnapStepPos = snapStepPos(pos);
        float f5 = this.valueTo;
        float f10 = this.valueFrom;
        return AbstractC3879d.e(f5, f10, fSnapStepPos, f10);
    }

    public static /* synthetic */ void hideThumb$default(BaseSlider baseSlider, boolean z3, long j, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideThumb");
        }
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        if ((i7 & 2) != 0) {
            j = 0;
        }
        baseSlider.hideThumb(z3, j);
    }

    private final void hookRippleRadius(RippleDrawable drawable, int radius) {
        drawable.setRadius(radius);
    }

    private final Drawable initializeCustomThumbDrawable(Drawable originalDrawable) {
        Drawable drawableMutate = originalDrawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "originalDrawable.mutate()");
        adjustCustomThumbDrawableBounds$default(this, drawableMutate, 0, 0, 6, null);
        return drawableMutate;
    }

    private final boolean isClickTouch(MotionEvent startEvent, MotionEvent endEvent) {
        float fAbs = Math.abs(startEvent.getX() - endEvent.getX());
        float fAbs2 = Math.abs(startEvent.getY() - endEvent.getY());
        int i7 = this.scaledTouchSlop;
        return fAbs <= ((float) i7) && fAbs2 <= ((float) i7);
    }

    private final boolean isInVerticalScrollingContainer() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$11$lambda$9(BaseSlider this$0, ValueAnimator this_apply, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(it, "it");
        float f5 = Float.parseFloat(it.getAnimatedValue().toString());
        this$0.value = f5;
        this_apply.setInterpolator(new C4480a(2));
        valueChanged$default(this$0, f5, this$0.isDragging, 0.0f, 0.0f, 12, null);
        this$0.updateHaloHotspot();
        this$0.postInvalidate();
        this$0.hasDirtyData = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$8$lambda$7(ThumbValueAnimation this_apply, BaseSlider this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedValueAbsolute = this_apply.getAnimatedValueAbsolute();
        this$0.adjustThumbDrawableBounds((int) (this$0.thumbWidth * animatedValueAbsolute), (int) (animatedValueAbsolute * this$0.thumbHeight));
        this$0.postInvalidate();
    }

    public static /* synthetic */ float percentValue$default(BaseSlider baseSlider, float f5, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: percentValue");
        }
        if ((i7 & 1) != 0) {
            f5 = baseSlider.value;
        }
        return baseSlider.percentValue(f5);
    }

    private final void processAttributes(Context context, AttributeSet attrs, int defStyleAttr) {
        int[] NiftySlider = R.styleable.NiftySlider;
        Intrinsics.checkNotNullExpressionValue(NiftySlider, "NiftySlider");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, NiftySlider, defStyleAttr, R.style.Widget_NiftySlider);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
        this.mOrientation = typedArrayObtainStyledAttributes.getInt(R.styleable.NiftySlider_android_orientation, 0);
        setValueFrom(typedArrayObtainStyledAttributes.getFloat(R.styleable.NiftySlider_android_valueFrom, 0.0f));
        setValueTo(typedArrayObtainStyledAttributes.getFloat(R.styleable.NiftySlider_android_valueTo, 1.0f));
        this.value = typedArrayObtainStyledAttributes.getFloat(R.styleable.NiftySlider_android_value, 0.0f);
        setStepSize(typedArrayObtainStyledAttributes.getFloat(R.styleable.NiftySlider_android_stepSize, 0.0f));
        this.tickVisible = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_ticksVisible, false);
        this.enableHapticFeedback = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_android_hapticFeedbackEnabled, false);
        this.ignoreGlobalHapticFeedbackSetting = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_ignoreGlobalHapticFeedbackSetting, false);
        this.sourceViewHeight = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.NiftySlider_android_layout_height, 0);
        this.sourceViewWidth = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.NiftySlider_android_layout_width, 0);
        setTrackThickness(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_trackThickness, 0));
        if (this.trackThickness <= 0) {
            setTrackThickness(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_trackHeight, 0));
        }
        this.enableProgressAnim = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_enableProgressAnim, false);
        this.isConsecutiveProgress = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_isConsecutiveProgress, false);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_trackColor);
        if (colorStateList == null) {
            colorStateList = h.getColorStateList(context, R.color.default_track_color);
        }
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(R.styl…k_color\n                )");
        setTrackTintList(colorStateList);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_trackSecondaryColor);
        if (colorStateList2 == null) {
            colorStateList2 = h.getColorStateList(context, R.color.default_track_color);
        }
        Intrinsics.checkNotNullExpressionValue(colorStateList2, "getColorStateList(R.styl…k_color\n                )");
        setTrackSecondaryTintList(colorStateList2);
        ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_trackColorInactive);
        if (colorStateList3 == null) {
            colorStateList3 = h.getColorStateList(context, R.color.default_track_inactive_color);
        }
        Intrinsics.checkNotNullExpressionValue(colorStateList3, "getColorStateList(R.styl…e_color\n                )");
        setTrackInactiveTintList(colorStateList3);
        ColorStateList colorStateList4 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_ticksColor);
        if (colorStateList4 == null) {
            colorStateList4 = h.getColorStateList(context, R.color.default_ticks_color);
        }
        Intrinsics.checkNotNullExpressionValue(colorStateList4, "getColorStateList(R.styl…s_color\n                )");
        setTicksTintList(colorStateList4);
        ColorStateList colorStateList5 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_ticksColorInactive);
        if (colorStateList5 == null) {
            colorStateList5 = h.getColorStateList(context, R.color.default_ticks_inactive_color);
        }
        Intrinsics.checkNotNullExpressionValue(colorStateList5, "getColorStateList(R.styl…e_color\n                )");
        setTicksInactiveTintList(colorStateList5);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_thumbWidth, -1);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_thumbHeight, -1);
        int i7 = R.styleable.NiftySlider_thumbColor;
        if (!typedArrayObtainStyledAttributes.hasValue(i7)) {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
        ColorStateList colorStateList6 = typedArrayObtainStyledAttributes.getColorStateList(i7);
        if (colorStateList6 == null) {
            throw new IllegalStateException("Attribute value was not a color or color state list.");
        }
        setThumbTintList(colorStateList6);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_thumbRadius, 0));
        setThumbWidthAndHeight$default(this, dimensionPixelOffset, dimensionPixelOffset2, 0, 4, null);
        setThumbVOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_thumbVOffset, 0));
        setThumbWithinTrackBounds(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_thumbWithinTrackBounds, false));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(R.styleable.NiftySlider_thumbElevation, 0.0f));
        setThumbShadowColor(typedArrayObtainStyledAttributes.getColor(R.styleable.NiftySlider_thumbShadowColor, -7829368));
        setThumbStrokeColor(typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_thumbStrokeColor));
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.NiftySlider_thumbStrokeWidth, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.NiftySlider_thumbText);
        if (string == null) {
            string = "";
        }
        setThumbText(string);
        setThumbIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.NiftySlider_thumbIcon));
        setThumbIconSize(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_thumbIconSize, -1));
        setThumbIconTintColor(typedArrayObtainStyledAttributes.getColor(R.styleable.NiftySlider_thumbIconTintColor, -1));
        ColorStateList colorStateList7 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.NiftySlider_thumbTextColor);
        if (colorStateList7 == null) {
            colorStateList7 = ColorStateList.valueOf(-1);
        }
        setThumbTextTintList(colorStateList7);
        setThumbTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.NiftySlider_thumbTextSize, 10.0f));
        setThumbTextBold(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_thumbTextBold, false));
        setEnableAutoHPadding(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_enableAutoHPadding, true));
        setTrackInnerHPadding(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_trackInnerHPadding, -1));
        setTrackInnerVPadding(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_trackInnerVPadding, -1));
        setTrackCornersRadius(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_trackCornersRadius, -1));
        setEnableDrawHalo(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_enableDrawHalo, true));
        int i9 = R.styleable.NiftySlider_haloColor;
        if (!typedArrayObtainStyledAttributes.hasValue(i9)) {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
        ColorStateList colorStateList8 = typedArrayObtainStyledAttributes.getColorStateList(i9);
        if (colorStateList8 == null) {
            throw new IllegalStateException("Attribute value was not a color or color state list.");
        }
        setHaloTintList(colorStateList8);
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_haloRadius, 0));
        setTickRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.NiftySlider_tickRadius, 0.0f));
        setTipViewVisibility(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_tipViewVisible, false));
        setTipVerticalOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.NiftySlider_tipViewVerticalOffset, 0));
        setTipBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.NiftySlider_tipViewBackground, -1));
        setTipTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.NiftySlider_tipViewTextColor, -16777216));
        setTipTextAutoChange(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_tipTextAutoChange, true));
        setTipViewClippingEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.NiftySlider_isTipViewClippingEnabled, false));
        setTouchMode(typedArrayObtainStyledAttributes.getInt(R.styleable.NiftySlider_sliderTouchMode, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void processAttributes$default(BaseSlider baseSlider, Context context, AttributeSet attributeSet, int i7, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processAttributes");
        }
        if ((i9 & 2) != 0) {
            attributeSet = null;
        }
        baseSlider.processAttributes(context, attributeSet, i7);
    }

    public static /* synthetic */ void setThumbWidthAndHeight$default(BaseSlider baseSlider, int i7, int i9, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setThumbWidthAndHeight");
        }
        if ((i11 & 4) != 0) {
            i10 = baseSlider.thumbRadius;
        }
        baseSlider.setThumbWidthAndHeight(i7, i9, i10);
    }

    public static /* synthetic */ void setTrackInnerHPadding$default(BaseSlider baseSlider, int i7, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTrackInnerHPadding");
        }
        if ((i9 & 1) != 0) {
            i7 = -1;
        }
        baseSlider.setTrackInnerHPadding(i7);
    }

    public static /* synthetic */ void setValue$default(BaseSlider baseSlider, float f5, boolean z3, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setValue");
        }
        if ((i7 & 2) != 0) {
            z3 = baseSlider.enableProgressAnim;
        }
        baseSlider.setValue(f5, z3);
    }

    public static /* synthetic */ void showThumb$default(BaseSlider baseSlider, boolean z3, long j, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showThumb");
        }
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        if ((i7 & 2) != 0) {
            j = 0;
        }
        baseSlider.showThumb(z3, j);
    }

    private final float snapStepPos(float pos) {
        if (!enableStepMode()) {
            return pos;
        }
        return l.B(pos * r0) / ((int) ((this.valueTo - this.valueFrom) / this.stepSize));
    }

    private final void startTacking(MotionEvent event) {
        this.isTackingStart = true;
        onStartTacking();
        this.tipView.show();
    }

    private final void stopTacking(MotionEvent event) {
        if (this.isTackingStart) {
            onStopTacking();
        }
        this.isTackingStart = false;
        this.tipView.hide();
        invalidate();
    }

    public static /* synthetic */ void toggleThumbVisibility$default(BaseSlider baseSlider, boolean z3, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggleThumbVisibility");
        }
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        baseSlider.toggleThumbVisibility(z3);
    }

    private final void trackCompatRtl(RectF rectF) {
        if (isRtl()) {
            rectF.left = rectF.right;
            rectF.right = (getWidth() - getPaddingEnd()) - this.trackInnerHPadding;
        }
    }

    private final void trackTouchEvent(MotionEvent event) {
        float touchValue = this.isConsecutiveProgress ? getTouchValue(event.getX() - this.touchDownDiff, event.getY() - this.touchDownDiff) : getTouchValue(event.getX(), event.getY());
        if (this.value == touchValue) {
            return;
        }
        updateValue(touchValue, event.getAction() != 2 && this.enableProgressAnim);
    }

    private final void updateHaloHotspot() {
        if (!this.enableDrawHalo || shouldDrawCompatHalo() || getMeasuredWidth() <= 0 || !(getBackground() instanceof RippleDrawable)) {
            return;
        }
        int iPaddingHDiff = isVertical() ? (paddingHDiff() / 2) + (this.viewWidth / 2) : ((int) (percentValue(this.value) * (this.trackWidth - (this.thumbOffset * 2)))) + getPaddingStart() + this.trackInnerHPadding + this.thumbOffset;
        int paddingTop = isVertical() ? getPaddingTop() + this.trackInnerVPadding + this.thumbOffset + ((int) ((1 - percentValue(this.value)) * (this.trackHeight - (this.thumbOffset * 2)))) : (this.viewHeight / 2) + (paddingVDiff() / 2);
        Drawable background = getBackground();
        int i7 = this.haloRadius;
        F.a.f(background, iPaddingHDiff - i7, paddingTop - i7, iPaddingHDiff + i7, paddingTop + i7);
    }

    private final void updateTrackRect(float trackCenter, float progress) {
        int i7 = isRtl() ? 0 : this.thumbOffset * 2;
        RectF rectF = this.trackRectF;
        if (isVertical()) {
            rectF.set(trackCenter - (this.trackThickness / 2.0f), ((1 - progress) * (this.trackHeight - (this.thumbOffset * 2))) + getPaddingTop() + this.trackInnerVPadding, (this.trackThickness / 2.0f) + trackCenter, (this.trackHeight - (this.thumbOffset * 2.0f)) + getPaddingTop() + this.trackInnerVPadding + i7);
        } else {
            rectF.set(getPaddingStart() + 0.0f + this.trackInnerHPadding, trackCenter - (this.trackThickness / 2.0f), ((this.trackWidth - (this.thumbOffset * 2)) * progress) + getPaddingStart() + this.trackInnerHPadding + i7, (this.trackThickness / 2.0f) + trackCenter);
        }
        if (!isRtl() || isVertical()) {
            return;
        }
        RectF rectF2 = this.trackRectF;
        rectF2.left = rectF2.right;
        rectF2.right = (getWidth() - getPaddingEnd()) - this.trackInnerHPadding;
    }

    private final void updateValue(float value, boolean animated) {
        this.hasDirtyData = true;
        float f5 = this.value;
        if (!animated) {
            this.value = value;
            valueChanged$default(this, value, this.isDragging, 0.0f, 0.0f, 12, null);
            updateHaloHotspot();
            postInvalidate();
            return;
        }
        float fAbs = Math.abs(value - f5) / (this.valueTo - this.valueFrom);
        Number numberValueOf = ((double) fAbs) < 0.35d ? Float.valueOf(Math.max(fAbs * 500.0f, 0.0f)) : 300;
        ValueAnimator valueAnimator = this.progressAnimator;
        valueAnimator.cancel();
        valueAnimator.setDuration(numberValueOf.longValue());
        valueAnimator.setFloatValues(f5, value);
        valueAnimator.start();
    }

    public static /* synthetic */ void updateValue$default(BaseSlider baseSlider, float f5, boolean z3, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateValue");
        }
        if ((i7 & 2) != 0) {
            z3 = false;
        }
        baseSlider.updateValue(f5, z3);
    }

    private final void validateDirtyData() {
        if (this.hasDirtyData) {
            validateValueFrom();
            validateValueTo();
            validateValue();
            updateDirtyData();
            this.hasDirtyData = false;
        }
    }

    private final void validateValue() {
        this.value = a.i(this.value, this.valueFrom, this.valueTo);
        this.secondaryValue = a.i(this.secondaryValue, this.valueFrom, this.valueTo);
    }

    private final void validateValueFrom() {
        if (this.valueFrom <= this.valueTo) {
            return;
        }
        throw new IllegalStateException("valueFrom(" + this.valueFrom + ") must be smaller than valueTo(" + this.valueTo + ')');
    }

    private final void validateValueTo() {
        if (this.valueTo > this.valueFrom) {
            return;
        }
        throw new IllegalStateException("valueTo(" + this.valueTo + ") must be greater than valueFrom(" + this.valueFrom + ')');
    }

    private final void valueChanged(float value, boolean fromUser, float touchX, float touchRawX) {
        onValueChanged(value, fromUser);
        this.tipView.onLocationChanged(getThumbCenterX(), getThumbCenterY(), value);
    }

    public static /* synthetic */ void valueChanged$default(BaseSlider baseSlider, float f5, boolean z3, float f10, float f11, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: valueChanged");
        }
        if ((i7 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i7 & 8) != 0) {
            f11 = 0.0f;
        }
        baseSlider.valueChanged(f5, z3, f10, f11);
    }

    public final void addCustomTipView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.tipView.setCustomTipView(view);
    }

    public final void createTipAnimation(TipViewAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.tipView.setAnimator(animator);
    }

    public abstract boolean dispatchDrawInactiveTrackBefore(Canvas canvas, RectF trackRect, float trackCenter);

    public abstract boolean dispatchDrawIndicatorBefore(Canvas canvas, RectF trackRect, PointF indicatorPoint, int index);

    public abstract boolean dispatchDrawIndicatorsBefore(Canvas canvas, RectF trackRect, float trackCenter);

    public abstract boolean dispatchDrawSecondaryTrackBefore(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    public abstract boolean dispatchDrawThumbBefore(Canvas canvas, float cx, float cy);

    public abstract boolean dispatchDrawTrackBefore(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    public abstract void drawInactiveTrackAfter(Canvas canvas, RectF trackRect, float trackCenter);

    public abstract void drawIndicatorAfter(Canvas canvas, RectF trackRect, PointF indicatorPoint, int index);

    public abstract void drawIndicatorsAfter(Canvas canvas, RectF trackRect, float trackCenter);

    public abstract void drawSecondaryTrackAfter(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    public abstract void drawThumbAfter(Canvas canvas, float cx, float cy);

    public abstract void drawTrackAfter(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Paint paint = this.trackPaint;
        ColorStateList colorStateList = this.trackColor;
        ColorStateList colorStateList2 = null;
        if (colorStateList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackColor");
            colorStateList = null;
        }
        paint.setColor(getColorForState(colorStateList));
        Paint paint2 = this.trackSecondaryPaint;
        ColorStateList colorStateList3 = this.trackSecondaryColor;
        if (colorStateList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSecondaryColor");
            colorStateList3 = null;
        }
        paint2.setColor(getColorForState(colorStateList3));
        Paint paint3 = this.ticksPaint;
        ColorStateList colorStateList4 = this.ticksColor;
        if (colorStateList4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticksColor");
            colorStateList4 = null;
        }
        paint3.setColor(getColorForState(colorStateList4));
        Paint paint4 = this.inactiveTicksPaint;
        ColorStateList colorStateList5 = this.ticksColorInactive;
        if (colorStateList5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticksColorInactive");
            colorStateList5 = null;
        }
        paint4.setColor(getColorForState(colorStateList5));
        Paint paint5 = this.inactiveTrackPaint;
        ColorStateList colorStateList6 = this.trackColorInactive;
        if (colorStateList6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackColorInactive");
            colorStateList6 = null;
        }
        paint5.setColor(getColorForState(colorStateList6));
        if (this.defaultThumbDrawable.isStateful()) {
            this.defaultThumbDrawable.setState(getDrawableState());
        }
        DefaultThumbDrawable defaultThumbDrawable = this.defaultThumbDrawable;
        ColorStateList colorStateList7 = this.thumbTextColor;
        if (colorStateList7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbTextColor");
            colorStateList7 = null;
        }
        defaultThumbDrawable.setThumbTextColor(getColorForState(colorStateList7));
        Paint paint6 = this.haloPaint;
        ColorStateList colorStateList8 = this.haloColor;
        if (colorStateList8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("haloColor");
        } else {
            colorStateList2 = colorStateList8;
        }
        paint6.setColor(getColorForState(colorStateList2));
        this.haloPaint.setAlpha(63);
    }

    public final boolean enableStepMode() {
        return this.stepSize > 0.0f;
    }

    public final int getColorForState(ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean getEnableHapticFeedback() {
        return this.enableHapticFeedback;
    }

    public final boolean getEnableProgressAnim() {
        return this.enableProgressAnim;
    }

    public final boolean getIgnoreGlobalHapticFeedbackSetting() {
        return this.ignoreGlobalHapticFeedbackSetting;
    }

    public final float getSecondaryValue() {
        return this.secondaryValue;
    }

    public final float getStepSize() {
        return this.stepSize;
    }

    public final float getThumbCenterX() {
        if (isVertical()) {
            return (paddingHDiff() / 2.0f) + (getMeasuredWidth() / 2.0f);
        }
        return (percentValue(this.value) * (this.trackWidth - (this.thumbOffset * 2))) + getPaddingStart() + this.trackInnerHPadding + this.thumbOffset;
    }

    public final float getThumbCenterY() {
        if (isVertical()) {
            return ((1 - percentValue(this.value)) * (this.trackHeight - (this.thumbOffset * 2))) + getPaddingTop() + this.trackInnerVPadding + this.thumbOffset;
        }
        return (paddingVDiff() / 2.0f) + (getMeasuredHeight() / 2.0f) + this.thumbVOffset;
    }

    public final int getThumbRadius() {
        return this.thumbRadius;
    }

    public final boolean getTickVisible() {
        return this.tickVisible;
    }

    public final int getTrackHeight() {
        return this.trackHeight;
    }

    public final int getTrackThickness() {
        return this.trackThickness;
    }

    public final int getTrackWidth() {
        return this.trackWidth;
    }

    public final float getValue() {
        return this.value;
    }

    public final float getValueFrom() {
        return this.valueFrom;
    }

    public final float getValueTo() {
        return this.valueTo;
    }

    public final void hideThumb(boolean animated, long delayMillis) {
        this.thumbAnimation.hide(animated, delayMillis);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        super.invalidateDrawable(drawable);
        invalidate();
    }

    /* JADX INFO: renamed from: isConsecutiveProgress, reason: from getter */
    public final boolean getIsConsecutiveProgress() {
        return this.isConsecutiveProgress;
    }

    public final boolean isRtl() {
        return getLayoutDirection() == 1;
    }

    public final boolean isVertical() {
        return this.mOrientation == 1;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        if (this.isShowTipView) {
            this.tipView.attachTipView(this);
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (Utils.INSTANCE.isActivityAlive(getContext())) {
            this.tipView.detachTipView(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.hasDirtyData) {
            validateDirtyData();
        }
        float fPaddingVDiff = (paddingVDiff() / 2.0f) + (getMeasuredHeight() / 2.0f);
        float fPaddingHDiff = (paddingHDiff() / 2.0f) + (getMeasuredWidth() / 2.0f);
        if (isVertical()) {
            fPaddingVDiff = fPaddingHDiff;
        }
        int measuredWidth = getMeasuredWidth();
        RectF rectF = this.viewRectF;
        if (isVertical()) {
            rectF.set(fPaddingVDiff - (this.trackThickness / 2.0f), getPaddingTop() + 0.0f + this.trackInnerVPadding, (this.trackThickness / 2.0f) + fPaddingVDiff, (getHeight() - getPaddingBottom()) - this.trackInnerVPadding);
        } else {
            rectF.set(getPaddingStart() + 0.0f + this.trackInnerHPadding, fPaddingVDiff - (this.trackThickness / 2.0f), (measuredWidth - getPaddingEnd()) - this.trackInnerHPadding, (this.trackThickness / 2.0f) + fPaddingVDiff);
        }
        onDrawBefore(canvas, this.viewRectF, fPaddingVDiff);
        drawDebugArea(canvas, fPaddingVDiff);
        drawInactiveTrack(canvas, fPaddingVDiff);
        drawSecondaryTrack(canvas, fPaddingVDiff);
        drawTrack(canvas, fPaddingVDiff);
        drawTicks(canvas, fPaddingVDiff);
        if ((this.isDragging || isFocused()) && isEnabled()) {
            drawCompatHaloIfNeed(canvas, fPaddingVDiff);
        }
        drawThumb(canvas, fPaddingVDiff);
        onDrawAfter(canvas, this.viewRectF, fPaddingVDiff);
    }

    public abstract void onDrawAfter(Canvas canvas, RectF trackRect, float trackCenter);

    public abstract void onDrawBefore(Canvas canvas, RectF trackRect, float trackCenter);

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (isVertical()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.viewWidth, 1073741824), heightMeasureSpec);
        } else {
            super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.viewHeight, 1073741824));
        }
    }

    public void onProgressAnimEnd() {
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.litao.slider.BaseSlider.SavedState");
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.value = savedState.getValue();
        this.secondaryValue = savedState.getSecondaryValue();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.setValue(this.value);
        savedState.setSecondaryValue(this.secondaryValue);
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int w9, int h9, int oldw, int oldh) {
        super.onSizeChanged(w9, h9, oldw, oldh);
        updateTrackSize(w9, h9);
        updateHaloHotspot();
    }

    public abstract void onStartTacking();

    public abstract void onStopTacking();

    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.litao.slider.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public abstract void onValueChanged(float value, boolean fromUser);

    public final int paddingHDiff() {
        return getPaddingStart() - getPaddingEnd();
    }

    public final int paddingVDiff() {
        return getPaddingTop() - getPaddingBottom();
    }

    public final float percentValue(float v10) {
        float f5 = this.valueFrom;
        float f10 = (v10 - f5) / (this.valueTo - f5);
        return isRtl() ? 1 - f10 : f10;
    }

    public final void setConsecutiveProgress(boolean z3) {
        this.isConsecutiveProgress = z3;
    }

    public final void setEnableAutoHPadding(boolean enable) {
        this.enableAutoHPadding = enable;
    }

    public final void setEnableDrawHalo(boolean enable) {
        this.enableDrawHalo = enable;
        if (this.haloDrawable == null && enable) {
            setBackground(h.getDrawable(getContext(), R.drawable.halo_background));
            Drawable background = getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
            this.haloDrawable = (RippleDrawable) background;
        }
    }

    public final void setEnableHapticFeedback(boolean z3) {
        this.enableHapticFeedback = z3;
    }

    public final void setEnableProgressAnim(boolean z3) {
        this.enableProgressAnim = z3;
    }

    public final void setHaloRadius(int radius) {
        if (this.haloRadius == radius) {
            return;
        }
        this.haloRadius = radius;
        if (shouldDrawCompatHalo() || !this.enableDrawHalo || !(getBackground() instanceof RippleDrawable)) {
            postInvalidate();
            return;
        }
        Drawable background = getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        hookRippleRadius((RippleDrawable) background, this.haloRadius);
    }

    public final void setHaloTintList(ColorStateList haloColor) {
        Intrinsics.checkNotNullParameter(haloColor, "haloColor");
        ColorStateList colorStateList = this.haloColor;
        if (colorStateList != null) {
            if (colorStateList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("haloColor");
                colorStateList = null;
            }
            if (Intrinsics.areEqual(colorStateList, haloColor)) {
                return;
            }
        }
        this.haloColor = haloColor;
        if (!shouldDrawCompatHalo() && (getBackground() instanceof RippleDrawable)) {
            Drawable background = getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
            ((RippleDrawable) background).setColor(haloColor);
        } else {
            Paint paint = this.haloPaint;
            paint.setColor(getColorForState(haloColor));
            paint.setAlpha(63);
            invalidate();
        }
    }

    public final void setIgnoreGlobalHapticFeedbackSetting(boolean z3) {
        this.ignoreGlobalHapticFeedbackSetting = z3;
    }

    public final void setSecondaryValue(float secondaryValue) {
        if (this.secondaryValue == secondaryValue) {
            return;
        }
        this.secondaryValue = secondaryValue;
        this.hasDirtyData = true;
        postInvalidate();
    }

    public final void setStepSize(float f5) {
        if (this.stepSize != f5 && f5 > 0.0f) {
            this.stepSize = f5;
            this.hasDirtyData = true;
            postInvalidate();
        }
    }

    public final void setThumbCustomDrawable(int drawableResId) {
        Drawable drawable = h.getDrawable(getContext(), drawableResId);
        if (drawable != null) {
            setThumbCustomDrawable(drawable);
        }
    }

    public final void setThumbElevation(float elevation) {
        if (elevation > 0.0f) {
            setLayerType(1, null);
        }
        this.defaultThumbDrawable.setElevation(elevation);
        this.thumbElevation = elevation;
        postInvalidate();
    }

    public final void setThumbIcon(Drawable icon) {
        if (Intrinsics.areEqual(this.defaultThumbDrawable.getThumbIcon(), icon)) {
            return;
        }
        this.defaultThumbDrawable.setThumbIcon(icon);
        postInvalidate();
    }

    public final void setThumbIconSize(int size) {
        if (this.defaultThumbDrawable.getThumbIconSize() != size) {
            this.defaultThumbDrawable.setThumbIconSize(size);
            postInvalidate();
        }
    }

    public final void setThumbIconTintColor(int color) {
        if (this.defaultThumbDrawable.getThumbIconTintColor() != color) {
            this.defaultThumbDrawable.setThumbIconTintColor(color);
            postInvalidate();
        }
    }

    public final void setThumbRadius(int i7) {
        if (this.thumbRadius == i7) {
            return;
        }
        this.thumbRadius = i7;
        int i9 = i7 * 2;
        this.thumbWidth = i9;
        this.thumbHeight = i9;
        this.defaultThumbDrawable.setCornerSize(i7);
        adjustThumbDrawableBounds(this.thumbWidth, this.thumbHeight);
        updateViewLayout();
    }

    public final void setThumbShadowColor(int shadowColor) {
        this.defaultThumbDrawable.setShadowColor(shadowColor);
    }

    public final void setThumbStrokeColor(ColorStateList thumbStrokeColor) {
        this.defaultThumbDrawable.setStrokeColor(thumbStrokeColor);
        postInvalidate();
    }

    public final void setThumbStrokeWidth(float thumbStrokeWidth) {
        this.defaultThumbDrawable.setStrokeWidth(thumbStrokeWidth);
        postInvalidate();
    }

    public final void setThumbText(String text) {
        if (Intrinsics.areEqual(this.defaultThumbDrawable.getThumbText(), text)) {
            return;
        }
        this.defaultThumbDrawable.setThumbText(text);
        postInvalidate();
    }

    public final void setThumbTextBold(boolean isBold) {
        if (this.defaultThumbDrawable.getIsThumbTextBold() != isBold) {
            this.defaultThumbDrawable.setThumbTextBold(isBold);
            invalidate();
        }
    }

    public final void setThumbTextSize(float size) {
        if (this.defaultThumbDrawable.getThumbTextSize() == size) {
            return;
        }
        this.defaultThumbDrawable.setThumbTextSize(size);
        invalidate();
    }

    public final void setThumbTextTintList(ColorStateList color) {
        if (color != null) {
            ColorStateList colorStateList = this.thumbTextColor;
            if (colorStateList != null) {
                if (colorStateList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbTextColor");
                    colorStateList = null;
                }
                if (Intrinsics.areEqual(colorStateList, color)) {
                    return;
                }
            }
            this.thumbTextColor = color;
            this.defaultThumbDrawable.setThumbTextColor(getColorForState(color));
            invalidate();
        }
    }

    public final void setThumbTintList(ColorStateList thumbColor) {
        Intrinsics.checkNotNullParameter(thumbColor, "thumbColor");
        if (Intrinsics.areEqual(thumbColor, this.defaultThumbDrawable.getFillColor())) {
            return;
        }
        this.defaultThumbDrawable.setFillColor(thumbColor);
        invalidate();
    }

    public final void setThumbVOffset(int offset) {
        if (offset == this.thumbVOffset) {
            return;
        }
        this.thumbVOffset = offset;
        postInvalidate();
    }

    public final void setThumbWidthAndHeight(int thumbWidth, int thumbHeight, int radius) {
        if (this.thumbWidth == thumbWidth && this.thumbHeight == thumbHeight) {
            return;
        }
        if (thumbHeight >= 0 || thumbWidth > 0) {
            if (thumbWidth >= 0) {
                this.thumbWidth = thumbWidth;
            } else {
                this.thumbWidth = this.thumbRadius * 2;
            }
            if (thumbHeight >= 0) {
                this.thumbHeight = thumbHeight;
            } else {
                this.thumbHeight = this.thumbRadius * 2;
            }
            if (radius != this.thumbRadius) {
                this.defaultThumbDrawable.setCornerSize(radius);
            }
            this.defaultThumbDrawable.setBounds(0, 0, this.thumbWidth, this.thumbHeight);
            updateViewLayout();
        }
    }

    public final void setThumbWithinTrackBounds(boolean isInBounds) {
        int i7;
        this.isThumbWithinTrackBounds = isInBounds;
        if (!isInBounds) {
            i7 = 0;
        } else if (isVertical()) {
            int i9 = this.thumbHeight;
            i7 = i9 != -1 ? i9 / 2 : this.thumbRadius;
        } else {
            int i10 = this.thumbWidth;
            i7 = i10 != -1 ? i10 / 2 : this.thumbRadius;
        }
        if (this.thumbOffset == i7) {
            return;
        }
        this.thumbOffset = i7;
        setTrackInnerHPadding$default(this, 0, 1, null);
        updateViewLayout();
    }

    public final void setTickRadius(float tickRadius) {
        if (this.tickRadius == tickRadius) {
            return;
        }
        this.tickRadius = tickRadius;
        postInvalidate();
    }

    public final void setTickVisible(boolean z3) {
        this.tickVisible = z3;
    }

    public final void setTicksInactiveTintList(ColorStateList color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ColorStateList colorStateList = this.ticksColorInactive;
        if (colorStateList != null) {
            if (colorStateList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ticksColorInactive");
                colorStateList = null;
            }
            if (Intrinsics.areEqual(color, colorStateList)) {
                return;
            }
        }
        this.ticksColorInactive = color;
        Paint paint = this.inactiveTicksPaint;
        if (color == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticksColorInactive");
            color = null;
        }
        paint.setColor(getColorForState(color));
        invalidate();
    }

    public final void setTicksTintList(ColorStateList color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ColorStateList colorStateList = this.ticksColor;
        if (colorStateList != null) {
            if (colorStateList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ticksColor");
                colorStateList = null;
            }
            if (Intrinsics.areEqual(color, colorStateList)) {
                return;
            }
        }
        this.ticksColor = color;
        Paint paint = this.ticksPaint;
        if (color == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticksColor");
            color = null;
        }
        paint.setColor(getColorForState(color));
        invalidate();
    }

    public final void setTipBackground(int color) {
        this.tipView.setTipBackground(color);
    }

    public final void setTipTextAutoChange(boolean isAutoChange) {
        this.tipView.setTipTextAutoChange(isAutoChange);
    }

    public final void setTipTextColor(int color) {
        this.tipView.setTipTextColor(color);
    }

    public final void setTipVerticalOffset(int offset) {
        if (offset != 0) {
            this.tipView.setVerticalOffset(offset);
        }
    }

    public final void setTipViewClippingEnabled(boolean enable) {
        this.tipView.setClippingEnabled(enable);
    }

    public final void setTipViewVisibility(boolean visibility) {
        if (this.isShowTipView == visibility) {
            return;
        }
        this.isShowTipView = visibility;
        if (visibility) {
            this.tipView.attachTipView(this);
        }
    }

    public final void setTouchMode(int mode) {
        this.sliderTouchMode = mode;
    }

    public final void setTrackCornersRadius(int radius) {
        if (radius == this.trackCornerRadius) {
            return;
        }
        this.trackCornerRadius = radius;
        postInvalidate();
    }

    public final void setTrackHeight(int i7) {
        this.trackHeight = i7;
    }

    public final void setTrackInactiveTintList(ColorStateList color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ColorStateList colorStateList = this.trackColorInactive;
        if (colorStateList != null) {
            if (colorStateList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackColorInactive");
                colorStateList = null;
            }
            if (Intrinsics.areEqual(color, colorStateList)) {
                return;
            }
        }
        this.trackColorInactive = color;
        Paint paint = this.inactiveTrackPaint;
        if (color == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackColorInactive");
            color = null;
        }
        paint.setColor(getColorForState(color));
        invalidate();
    }

    public final void setTrackInnerHPadding(int padding) {
        if (padding == -1) {
            padding = this.enableAutoHPadding ? this.isThumbWithinTrackBounds ? (int) Math.ceil(this.thumbElevation) : this.thumbRadius + ((int) Math.ceil(this.thumbElevation)) : 0;
        }
        if (padding == this.trackInnerHPadding) {
            return;
        }
        this.trackInnerHPadding = padding;
        updateViewLayout();
    }

    public final void setTrackInnerVPadding(int padding) {
        if (padding == -1) {
            padding = (int) Math.ceil(this.thumbElevation);
        }
        if (padding == this.trackInnerVPadding) {
            return;
        }
        this.trackInnerVPadding = padding;
        updateViewLayout();
    }

    public final void setTrackSecondaryTintList(ColorStateList color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ColorStateList colorStateList = this.trackSecondaryColor;
        if (colorStateList != null) {
            if (colorStateList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackSecondaryColor");
                colorStateList = null;
            }
            if (Intrinsics.areEqual(color, colorStateList)) {
                return;
            }
        }
        this.trackSecondaryColor = color;
        Paint paint = this.trackSecondaryPaint;
        if (color == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSecondaryColor");
            color = null;
        }
        paint.setColor(getColorForState(color));
        invalidate();
    }

    public final void setTrackThickness(int i7) {
        if (i7 != this.trackThickness) {
            this.trackThickness = i7;
            updateViewLayout();
        }
    }

    public final void setTrackTintList(ColorStateList color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ColorStateList colorStateList = this.trackColor;
        if (colorStateList != null) {
            if (colorStateList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackColor");
                colorStateList = null;
            }
            if (Intrinsics.areEqual(color, colorStateList)) {
                return;
            }
        }
        this.trackColor = color;
        Paint paint = this.trackPaint;
        if (color == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackColor");
            color = null;
        }
        paint.setColor(getColorForState(color));
        invalidate();
    }

    public final void setTrackWidth(int i7) {
        this.trackWidth = i7;
    }

    public final void setValue(float value, boolean animated) {
        if (this.value == value || this.isDragging) {
            return;
        }
        updateValue(value, animated);
    }

    public final void setValueFrom(float f5) {
        if (this.valueFrom == f5) {
            return;
        }
        this.valueFrom = f5;
        this.hasDirtyData = true;
        postInvalidate();
    }

    public final void setValueTo(float f5) {
        if (this.valueTo == f5) {
            return;
        }
        this.valueTo = f5;
        this.hasDirtyData = true;
        postInvalidate();
    }

    public final boolean shouldDrawCompatHalo() {
        return !(getBackground() instanceof RippleDrawable);
    }

    public final void showThumb(boolean animated, long delayMillis) {
        this.thumbAnimation.show(animated, delayMillis);
    }

    public final void toggleThumbVisibility(boolean animated) {
        this.thumbAnimation.toggle(animated);
    }

    public abstract void updateDirtyData();

    public final void updateTrackSize(int w9, int h9) {
        if (isVertical()) {
            this.trackWidth = this.trackThickness;
            this.trackHeight = Math.max(((h9 - getPaddingTop()) - getPaddingBottom()) - (this.trackInnerVPadding * 2), 0);
        } else {
            this.trackWidth = Math.max(((w9 - getPaddingStart()) - getPaddingEnd()) - (this.trackInnerHPadding * 2), 0);
            this.trackHeight = this.trackThickness;
        }
    }

    public final void updateViewLayout() {
        updateTrackSize(getWidth(), getHeight());
        if (viewHeightChanged()) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final boolean viewHeightChanged() {
        Rect bounds;
        boolean z3;
        Rect bounds2;
        int paddingEnd = getPaddingEnd() + getPaddingStart();
        int i7 = this.trackThickness + paddingEnd;
        Drawable drawable = this.customThumbDrawable;
        if (drawable == null || (bounds = drawable.getBounds()) == null) {
            bounds = this.defaultThumbDrawable.getBounds();
        }
        int iMax = Math.max(i7, (this.trackInnerHPadding * 2) + paddingEnd + bounds.width());
        if (iMax != this.viewWidth) {
            this.viewWidth = Math.max(iMax, this.sourceViewWidth);
            z3 = true;
        } else {
            z3 = false;
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i9 = this.trackThickness + paddingBottom;
        Drawable drawable2 = this.customThumbDrawable;
        if (drawable2 == null || (bounds2 = drawable2.getBounds()) == null) {
            bounds2 = this.defaultThumbDrawable.getBounds();
        }
        int iMax2 = Math.max(i9, (this.trackInnerVPadding * 2) + paddingBottom + bounds2.height());
        if (iMax2 == this.viewHeight) {
            return z3;
        }
        this.viewHeight = Math.max(iMax2, this.sourceViewHeight);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSlider(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultThumbDrawable = new DefaultThumbDrawable();
        this.thumbWidth = -1;
        this.thumbHeight = -1;
        ThumbValueAnimation thumbValueAnimation = new ThumbValueAnimation();
        this.thumbAnimation = thumbValueAnimation;
        this.enableDrawHalo = true;
        this.trackRectF = new RectF();
        this.inactiveTrackRectF = new RectF();
        this.viewRectF = new RectF();
        this.enableAutoHPadding = true;
        this.trackCornerRadius = -1;
        this.tipView = new TipViewContainer(context, null, 0, 6, null);
        this.progressAnimator = new ValueAnimator();
        Paint paint = new Paint(5);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.inactiveTrackPaint = paint;
        Paint paint2 = new Paint(5);
        paint2.setStyle(style);
        this.trackPaint = paint2;
        Paint paint3 = new Paint(5);
        paint3.setStyle(style);
        this.trackSecondaryPaint = paint3;
        Paint paint4 = new Paint(5);
        paint4.setStyle(style);
        this.ticksPaint = paint4;
        Paint paint5 = new Paint(5);
        paint5.setStyle(style);
        this.inactiveTicksPaint = paint5;
        Paint paint6 = new Paint(5);
        paint6.setStyle(style);
        this.haloPaint = paint6;
        Paint paint7 = new Paint();
        paint7.setStyle(Paint.Style.STROKE);
        paint7.setStrokeWidth(1.0f);
        this.debugPaint = paint7;
        this.scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        processAttributes(context, attributeSet, i7);
        thumbValueAnimation.addUpdateListener(new b(2, thumbValueAnimation, this));
        ValueAnimator valueAnimator = this.progressAnimator;
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new b(3, this, valueAnimator));
        valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.litao.slider.BaseSlider$_init_$lambda$11$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.this$0.onProgressAnimEnd();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }
        });
        this.tickPoint = new PointF();
    }

    public final void setThumbCustomDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.customThumbDrawable = initializeCustomThumbDrawable(drawable);
        postInvalidate();
    }
}
