package com.chuckerteam.chucker.internal.data.entity;

import Gb.y;
import K9.t;
import Pb.D;
import Pb.E;
import Pb.F;
import a5.AbstractC0702b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.v4.media.session.a;
import android.text.SpannableStringBuilder;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.n;
import com.google.gson.w;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.C;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import d3.C3300a;
import d3.EnumC3301b;
import f7.C3471a;
import i4.C3670a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb.u;
import o3.h;
import o3.l;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b_\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0002¢\u0001B³\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010 \u001a\u00020\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u0015\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b%\u0010&B\t\b\u0017¢\u0006\u0004\b%\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u001b\u0010+\u001a\u00020*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b+\u0010/J\u0015\u00100\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b0\u0010,J\u0015\u00101\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-¢\u0006\u0004\b3\u00102J\u0015\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0015¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b7\u0010,J\u001b\u00107\u001a\u00020*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b7\u0010/J\u0015\u00108\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0015¢\u0006\u0004\b8\u00106J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010>\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0007¢\u0006\u0004\b@\u0010:J\u0017\u0010A\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\bA\u0010?J\u0015\u0010D\u001a\u00020\u00002\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0015¢\u0006\u0004\bG\u00106J\u0015\u0010H\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0015¢\u0006\u0004\bH\u00106J\r\u0010I\u001a\u00020\u0002¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0002¢\u0006\u0004\bK\u0010JJ\r\u0010L\u001a\u00020\u0002¢\u0006\u0004\bL\u0010JJ\u0017\u0010N\u001a\u00020\u00152\b\u0010M\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\bN\u0010OJ\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bP\u0010QJ!\u0010T\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bT\u0010UJ+\u0010V\u001a\u00020=2\u0006\u0010R\u001a\u00020=2\b\u0010S\u001a\u0004\u0018\u00010\u00072\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u0002H\u0002¢\u0006\u0004\bY\u0010ZR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010[\u001a\u0004\b\\\u0010J\"\u0004\b]\u0010^R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010_\u001a\u0004\bd\u0010a\"\u0004\be\u0010cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010_\u001a\u0004\bf\u0010a\"\u0004\bg\u0010cR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010h\u001a\u0004\bi\u0010:\"\u0004\bj\u0010kR$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010h\u001a\u0004\bl\u0010:\"\u0004\bm\u0010kR$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010h\u001a\u0004\bn\u0010:\"\u0004\bo\u0010kR$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010h\u001a\u0004\bp\u0010:\"\u0004\bq\u0010kR$\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010h\u001a\u0004\br\u0010:\"\u0004\bs\u0010kR$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010h\u001a\u0004\bt\u0010:\"\u0004\bu\u0010kR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010h\u001a\u0004\bv\u0010:\"\u0004\bw\u0010kR$\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010h\u001a\u0004\bx\u0010:\"\u0004\by\u0010kR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010_\u001a\u0004\bz\u0010a\"\u0004\b{\u0010cR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010h\u001a\u0004\b|\u0010:\"\u0004\b}\u0010kR$\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010h\u001a\u0004\b~\u0010:\"\u0004\b+\u0010kR%\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\u0013\u0010_\u001a\u0004\b\u007f\u0010a\"\u0005\b\u0080\u0001\u0010cR&\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0014\u0010h\u001a\u0005\b\u0081\u0001\u0010:\"\u0005\b\u0082\u0001\u0010kR&\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0016\u0010\u0083\u0001\u001a\u0005\b\u0016\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R)\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b\u0018\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010h\u001a\u0005\b\u008c\u0001\u0010:\"\u0005\b\u008d\u0001\u0010kR&\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010h\u001a\u0005\b\u008e\u0001\u0010:\"\u0005\b\u008f\u0001\u0010kR&\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010_\u001a\u0005\b\u0090\u0001\u0010a\"\u0005\b\u0091\u0001\u0010cR&\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010h\u001a\u0005\b\u0092\u0001\u0010:\"\u0005\b\u0093\u0001\u0010kR%\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\u001d\u0010h\u001a\u0005\b\u0094\u0001\u0010:\"\u0004\b7\u0010kR&\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001e\u0010_\u001a\u0005\b\u0095\u0001\u0010a\"\u0005\b\u0096\u0001\u0010cR&\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010h\u001a\u0005\b\u0097\u0001\u0010:\"\u0005\b\u0098\u0001\u0010kR&\u0010 \u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b \u0010\u0083\u0001\u001a\u0005\b \u0010\u0084\u0001\"\u0006\b\u0099\u0001\u0010\u0086\u0001R)\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b\"\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R'\u0010#\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b#\u0010\u0083\u0001\u001a\u0006\b\u009f\u0001\u0010\u0084\u0001\"\u0006\b \u0001\u0010\u0086\u0001R%\u0010$\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b$\u0010h\u001a\u0005\b¡\u0001\u0010:\"\u0004\b0\u0010kR\u0015\u0010¥\u0001\u001a\u00030¢\u00018F¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0015\u0010§\u0001\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010:R\u0015\u0010©\u0001\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010:R\u0015\u0010«\u0001\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0007\u001a\u0005\bª\u0001\u0010:R\u0013\u0010\u00ad\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010:R\u0015\u0010¯\u0001\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0007\u001a\u0005\b®\u0001\u0010:R\u0013\u0010±\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\b°\u0001\u0010:R\u0015\u0010³\u0001\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0007\u001a\u0005\b²\u0001\u0010:R\u0013\u0010µ\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\b´\u0001\u0010:R\u0014\u0010¶\u0001\u001a\u00020\u00158F¢\u0006\b\u001a\u0006\b¶\u0001\u0010\u0084\u0001R\u0017\u0010º\u0001\u001a\u0005\u0018\u00010·\u00018F¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001¨\u0006»\u0001"}, d2 = {"Lcom/chuckerteam/chucker/internal/data/entity/HttpTransaction;", "", "", "id", "requestDate", "responseDate", "tookMs", "", "protocol", "method", "url", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "scheme", "responseTlsVersion", "responseCipherSuite", "requestPayloadSize", "requestContentType", "requestHeaders", "requestHeadersSize", "requestBody", "", "isRequestBodyEncoded", "", "responseCode", "responseMessage", "error", "responsePayloadSize", "responseContentType", "responseHeaders", "responseHeadersSize", "responseBody", "isResponseBodyEncoded", "", "responseImageData", "graphQlDetected", "graphQlOperationName", "<init>", "(JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Z[BZLjava/lang/String;)V", "()V", "LPb/D;", IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, "LJ9/A;", "setRequestHeaders", "(LPb/D;)V", "", "Ld3/a;", "(Ljava/util/List;)V", "setGraphQlOperationName", "getParsedRequestHeaders", "()Ljava/util/List;", "getParsedResponseHeaders", "withMarkup", "getRequestHeadersString", "(Z)Ljava/lang/String;", "setResponseHeaders", "getResponseHeadersString", "getFormattedRequestBody", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "", "getSpannedRequestBody", "(Landroid/content/Context;)Ljava/lang/CharSequence;", "getFormattedResponseBody", "getSpannedResponseBody", "LPb/F;", "httpUrl", "populateUrl", "(LPb/F;)Lcom/chuckerteam/chucker/internal/data/entity/HttpTransaction;", "encode", "getFormattedUrl", "getFormattedPath", "getRequestTotalSize", "()J", "getResponseTotalSize", "getHarResponseBodySize", "other", "hasTheSameContent", "(Lcom/chuckerteam/chucker/internal/data/entity/HttpTransaction;)Z", "toHttpHeaderList", "(LPb/D;)Ljava/util/List;", TtmlNode.TAG_BODY, "contentType", "formatBody", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "spanBody", "(Ljava/lang/CharSequence;Ljava/lang/String;Landroid/content/Context;)Ljava/lang/CharSequence;", "bytes", "formatBytes", "(J)Ljava/lang/String;", "J", "getId", "setId", "(J)V", "Ljava/lang/Long;", "getRequestDate", "()Ljava/lang/Long;", "setRequestDate", "(Ljava/lang/Long;)V", "getResponseDate", "setResponseDate", "getTookMs", "setTookMs", "Ljava/lang/String;", "getProtocol", "setProtocol", "(Ljava/lang/String;)V", "getMethod", "setMethod", "getUrl", "setUrl", "getHost", "setHost", "getPath", "setPath", "getScheme", "setScheme", "getResponseTlsVersion", "setResponseTlsVersion", "getResponseCipherSuite", "setResponseCipherSuite", "getRequestPayloadSize", "setRequestPayloadSize", "getRequestContentType", "setRequestContentType", "getRequestHeaders", "getRequestHeadersSize", "setRequestHeadersSize", "getRequestBody", "setRequestBody", "Z", "()Z", "setRequestBodyEncoded", "(Z)V", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "getResponseMessage", "setResponseMessage", "getError", "setError", "getResponsePayloadSize", "setResponsePayloadSize", "getResponseContentType", "setResponseContentType", "getResponseHeaders", "getResponseHeadersSize", "setResponseHeadersSize", "getResponseBody", "setResponseBody", "setResponseBodyEncoded", "[B", "getResponseImageData", "()[B", "setResponseImageData", "([B)V", "getGraphQlDetected", "setGraphQlDetected", "getGraphQlOperationName", "Ld3/b;", "getStatus", "()Ld3/b;", NotificationCompat.CATEGORY_STATUS, "getRequestDateString", "requestDateString", "getResponseDateString", "responseDateString", "getDurationString", "durationString", "getRequestSizeString", "requestSizeString", "getResponseSizeString", "responseSizeString", "getTotalSizeString", "totalSizeString", "getResponseSummaryText", "responseSummaryText", "getNotificationText", "notificationText", "isSsl", "Landroid/graphics/Bitmap;", "getResponseImageBitmap", "()Landroid/graphics/Bitmap;", "responseImageBitmap", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpTransaction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpTransaction.kt\ncom/chuckerteam/chucker/internal/data/entity/HttpTransaction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
public final class HttpTransaction {
    private String error;
    private boolean graphQlDetected;
    private String graphQlOperationName;
    private String host;
    private long id;
    private boolean isRequestBodyEncoded;
    private boolean isResponseBodyEncoded;
    private String method;
    private String path;
    private String protocol;
    private String requestBody;
    private String requestContentType;
    private Long requestDate;
    private String requestHeaders;
    private Long requestHeadersSize;
    private Long requestPayloadSize;
    private String responseBody;
    private String responseCipherSuite;
    private Integer responseCode;
    private String responseContentType;
    private Long responseDate;
    private String responseHeaders;
    private Long responseHeadersSize;
    private byte[] responseImageData;
    private String responseMessage;
    private Long responsePayloadSize;
    private String responseTlsVersion;
    private String scheme;
    private Long tookMs;
    private String url;

    public HttpTransaction(long j, Long l9, Long l10, Long l11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l12, String str9, String str10, Long l13, String str11, boolean z3, Integer num, String str12, String str13, Long l14, String str14, String str15, Long l15, String str16, boolean z7, byte[] bArr, boolean z10, String str17) {
        this.id = j;
        this.requestDate = l9;
        this.responseDate = l10;
        this.tookMs = l11;
        this.protocol = str;
        this.method = str2;
        this.url = str3;
        this.host = str4;
        this.path = str5;
        this.scheme = str6;
        this.responseTlsVersion = str7;
        this.responseCipherSuite = str8;
        this.requestPayloadSize = l12;
        this.requestContentType = str9;
        this.requestHeaders = str10;
        this.requestHeadersSize = l13;
        this.requestBody = str11;
        this.isRequestBodyEncoded = z3;
        this.responseCode = num;
        this.responseMessage = str12;
        this.error = str13;
        this.responsePayloadSize = l14;
        this.responseContentType = str14;
        this.responseHeaders = str15;
        this.responseHeadersSize = l15;
        this.responseBody = str16;
        this.isResponseBodyEncoded = z7;
        this.responseImageData = bArr;
        this.graphQlDetected = z10;
        this.graphQlOperationName = str17;
    }

    private final String formatBody(String body, String contentType) throws TransformerException, ParserConfigurationException, SAXException, IOException {
        if (contentType == null || u.R(contentType)) {
            return body;
        }
        if (u.F(contentType, "json", true)) {
            Intrinsics.checkNotNullParameter(body, "json");
            try {
                return l.a().g(n.w(body));
            } catch (w | UnsupportedEncodingException | IOException | IllegalArgumentException | TransformerException | SAXParseException unused) {
                return body;
            }
        }
        if (!u.F(contentType, "xml", true)) {
            if (!u.F(contentType, "x-www-form-urlencoded", true)) {
                return body;
            }
            Intrinsics.checkNotNullParameter(body, "form");
            return u.R(body) ? body : t.J0(u.d0(body, new String[]{"&"}, 0, 6), "\n", null, null, new C3670a(18), 30);
        }
        Intrinsics.checkNotNullParameter(body, "xml");
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        Intrinsics.checkNotNullExpressionValue(documentBuilderFactoryNewInstance, "newInstance(...)");
        documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
        Intrinsics.checkNotNullExpressionValue(documentBuilderNewDocumentBuilder, "newDocumentBuilder(...)");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        byte[] bytes = body.getBytes(charsetDefaultCharset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Document document = documentBuilderNewDocumentBuilder.parse(new InputSource(new ByteArrayInputStream(bytes)));
        Intrinsics.checkNotNullExpressionValue(document, "parse(...)");
        DOMSource dOMSource = new DOMSource(document);
        StringWriter stringWriter = new StringWriter();
        StreamResult streamResult = new StreamResult(stringWriter);
        TransformerFactory transformerFactoryNewInstance = TransformerFactory.newInstance();
        transformerFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        Transformer transformerNewTransformer = transformerFactoryNewInstance.newTransformer();
        transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        transformerNewTransformer.setOutputProperty("indent", "yes");
        transformerNewTransformer.transform(dOMSource, streamResult);
        return stringWriter.toString();
    }

    private final String formatBytes(long bytes) {
        return AbstractC0702b.o(bytes);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.CharSequence spanBody(java.lang.CharSequence r17, java.lang.String r18, android.content.Context r19) {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chuckerteam.chucker.internal.data.entity.HttpTransaction.spanBody(java.lang.CharSequence, java.lang.String, android.content.Context):java.lang.CharSequence");
    }

    private final List<C3300a> toHttpHeaderList(D headers) {
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new C3300a(headers.g(i7), headers.j(i7)));
        }
        return arrayList;
    }

    public final String getDurationString() {
        Long l9 = this.tookMs;
        if (l9 == null) {
            return null;
        }
        return l9.longValue() + " ms";
    }

    public final String getError() {
        return this.error;
    }

    public final String getFormattedPath(boolean encode) {
        String str = this.url;
        if (str == null) {
            return "";
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        E e2 = new E();
        e2.d(str, null);
        return a.s(e2.a(), encode).v();
    }

    public final String getFormattedRequestBody() {
        String body;
        String str = this.requestBody;
        return (str == null || (body = formatBody(str, this.requestContentType)) == null) ? "" : body;
    }

    public final String getFormattedResponseBody() {
        String body;
        String str = this.responseBody;
        return (str == null || (body = formatBody(str, this.responseContentType)) == null) ? "" : body;
    }

    public final String getFormattedUrl(boolean encode) {
        String str = this.url;
        if (str == null) {
            return "";
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        E e2 = new E();
        e2.d(str, null);
        return a.s(e2.a(), encode).w();
    }

    public final boolean getGraphQlDetected() {
        return this.graphQlDetected;
    }

    public final String getGraphQlOperationName() {
        return this.graphQlOperationName;
    }

    public final long getHarResponseBodySize() {
        Long l9;
        Integer num = this.responseCode;
        if ((num != null && num.intValue() == 304) || (l9 = this.responsePayloadSize) == null) {
            return 0L;
        }
        return l9.longValue();
    }

    public final String getHost() {
        return this.host;
    }

    public final long getId() {
        return this.id;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getNotificationText() {
        int iOrdinal = getStatus().ordinal();
        if (iOrdinal == 0) {
            return AbstractC4549a.h(" . . .  ", this.method, " ", this.path);
        }
        if (iOrdinal == 2) {
            return AbstractC4549a.h(" ! ! !  ", this.method, " ", this.path);
        }
        return this.responseCode + " " + this.method + " " + this.path;
    }

    public final List<C3300a> getParsedRequestHeaders() {
        return (List) l.a().c(this.requestHeaders, C3471a.a(C3300a.class).f31914b);
    }

    public final List<C3300a> getParsedResponseHeaders() {
        return (List) l.a().c(this.responseHeaders, C3471a.a(C3300a.class).f31914b);
    }

    public final String getPath() {
        return this.path;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final String getRequestBody() {
        return this.requestBody;
    }

    public final String getRequestContentType() {
        return this.requestContentType;
    }

    public final Long getRequestDate() {
        return this.requestDate;
    }

    public final String getRequestDateString() {
        Long l9 = this.requestDate;
        if (l9 != null) {
            return new Date(l9.longValue()).toString();
        }
        return null;
    }

    public final String getRequestHeaders() {
        return this.requestHeaders;
    }

    public final Long getRequestHeadersSize() {
        return this.requestHeadersSize;
    }

    public final String getRequestHeadersString(boolean withMarkup) {
        String strJ0;
        List<C3300a> parsedRequestHeaders = getParsedRequestHeaders();
        return (parsedRequestHeaders == null || (strJ0 = t.J0(parsedRequestHeaders, "", null, null, new h(withMarkup), 30)) == null) ? "" : strJ0;
    }

    public final Long getRequestPayloadSize() {
        return this.requestPayloadSize;
    }

    public final String getRequestSizeString() {
        Long l9 = this.requestPayloadSize;
        return formatBytes(l9 != null ? l9.longValue() : 0L);
    }

    public final long getRequestTotalSize() {
        Long l9 = this.requestHeadersSize;
        long jLongValue = l9 != null ? l9.longValue() : 0L;
        Long l10 = this.requestPayloadSize;
        return jLongValue + (l10 != null ? l10.longValue() : 0L);
    }

    public final String getResponseBody() {
        return this.responseBody;
    }

    public final String getResponseCipherSuite() {
        return this.responseCipherSuite;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final String getResponseContentType() {
        return this.responseContentType;
    }

    public final Long getResponseDate() {
        return this.responseDate;
    }

    public final String getResponseDateString() {
        Long l9 = this.responseDate;
        if (l9 != null) {
            return new Date(l9.longValue()).toString();
        }
        return null;
    }

    public final String getResponseHeaders() {
        return this.responseHeaders;
    }

    public final Long getResponseHeadersSize() {
        return this.responseHeadersSize;
    }

    public final String getResponseHeadersString(boolean withMarkup) {
        String strJ0;
        List<C3300a> parsedResponseHeaders = getParsedResponseHeaders();
        return (parsedResponseHeaders == null || (strJ0 = t.J0(parsedResponseHeaders, "", null, null, new h(withMarkup), 30)) == null) ? "" : strJ0;
    }

    public final Bitmap getResponseImageBitmap() {
        byte[] bArr = this.responseImageData;
        if (bArr != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }

    public final byte[] getResponseImageData() {
        return this.responseImageData;
    }

    public final String getResponseMessage() {
        return this.responseMessage;
    }

    public final Long getResponsePayloadSize() {
        return this.responsePayloadSize;
    }

    public final String getResponseSizeString() {
        Long l9 = this.responsePayloadSize;
        if (l9 != null) {
            return formatBytes(l9.longValue());
        }
        return null;
    }

    public final String getResponseSummaryText() {
        int iOrdinal = getStatus().ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 2) {
            return this.error;
        }
        return this.responseCode + " " + this.responseMessage;
    }

    public final String getResponseTlsVersion() {
        return this.responseTlsVersion;
    }

    public final long getResponseTotalSize() {
        Long l9 = this.responseHeadersSize;
        return getHarResponseBodySize() + (l9 != null ? l9.longValue() : 0L);
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final CharSequence getSpannedRequestBody(Context context) {
        CharSequence charSequenceSpanBody;
        String str = this.requestBody;
        if (str != null && (charSequenceSpanBody = spanBody(str, this.requestContentType, context)) != null) {
            return charSequenceSpanBody;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf("");
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(...)");
        return spannableStringBuilderValueOf;
    }

    public final CharSequence getSpannedResponseBody(Context context) {
        CharSequence charSequenceSpanBody;
        String str = this.responseBody;
        if (str != null && (charSequenceSpanBody = spanBody(str, this.responseContentType, context)) != null) {
            return charSequenceSpanBody;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf("");
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(...)");
        return spannableStringBuilderValueOf;
    }

    public final EnumC3301b getStatus() {
        return this.error != null ? EnumC3301b.f30994c : this.responseCode == null ? EnumC3301b.f30992a : EnumC3301b.f30993b;
    }

    public final Long getTookMs() {
        return this.tookMs;
    }

    public final String getTotalSizeString() {
        Long l9 = this.requestPayloadSize;
        long jLongValue = l9 != null ? l9.longValue() : 0L;
        Long l10 = this.responsePayloadSize;
        return formatBytes(jLongValue + (l10 != null ? l10.longValue() : 0L));
    }

    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean hasTheSameContent(com.chuckerteam.chucker.internal.data.entity.HttpTransaction r7) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chuckerteam.chucker.internal.data.entity.HttpTransaction.hasTheSameContent(com.chuckerteam.chucker.internal.data.entity.HttpTransaction):boolean");
    }

    /* JADX INFO: renamed from: isRequestBodyEncoded, reason: from getter */
    public final boolean getIsRequestBodyEncoded() {
        return this.isRequestBodyEncoded;
    }

    /* JADX INFO: renamed from: isResponseBodyEncoded, reason: from getter */
    public final boolean getIsResponseBodyEncoded() {
        return this.isResponseBodyEncoded;
    }

    public final boolean isSsl() {
        return u.J(this.scheme, "https");
    }

    public final HttpTransaction populateUrl(F httpUrl) {
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        y yVarS = a.s(httpUrl, false);
        this.url = yVarS.w();
        this.host = (String) yVarS.f3479c;
        this.path = yVarS.v();
        this.scheme = (String) yVarS.f3478b;
        return this;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final void setGraphQlDetected(boolean z3) {
        this.graphQlDetected = z3;
    }

    public final void setGraphQlOperationName(String str) {
        this.graphQlOperationName = str;
    }

    public final void setHost(String str) {
        this.host = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setProtocol(String str) {
        this.protocol = str;
    }

    public final void setRequestBody(String str) {
        this.requestBody = str;
    }

    public final void setRequestBodyEncoded(boolean z3) {
        this.isRequestBodyEncoded = z3;
    }

    public final void setRequestContentType(String str) {
        this.requestContentType = str;
    }

    public final void setRequestDate(Long l9) {
        this.requestDate = l9;
    }

    public final void setRequestHeaders(String str) {
        this.requestHeaders = str;
    }

    public final void setRequestHeadersSize(Long l9) {
        this.requestHeadersSize = l9;
    }

    public final void setRequestPayloadSize(Long l9) {
        this.requestPayloadSize = l9;
    }

    public final void setResponseBody(String str) {
        this.responseBody = str;
    }

    public final void setResponseBodyEncoded(boolean z3) {
        this.isResponseBodyEncoded = z3;
    }

    public final void setResponseCipherSuite(String str) {
        this.responseCipherSuite = str;
    }

    public final void setResponseCode(Integer num) {
        this.responseCode = num;
    }

    public final void setResponseContentType(String str) {
        this.responseContentType = str;
    }

    public final void setResponseDate(Long l9) {
        this.responseDate = l9;
    }

    public final void setResponseHeaders(String str) {
        this.responseHeaders = str;
    }

    public final void setResponseHeadersSize(Long l9) {
        this.responseHeadersSize = l9;
    }

    public final void setResponseImageData(byte[] bArr) {
        this.responseImageData = bArr;
    }

    public final void setResponseMessage(String str) {
        this.responseMessage = str;
    }

    public final void setResponsePayloadSize(Long l9) {
        this.responsePayloadSize = l9;
    }

    public final void setResponseTlsVersion(String str) {
        this.responseTlsVersion = str;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setTookMs(Long l9) {
        this.tookMs = l9;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setGraphQlOperationName(D headers) {
        Object next;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Iterator<T> it = toHttpHeaderList(headers).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String lowerCase = ((C3300a) next).getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (u.F(lowerCase, "operation-name", false)) {
                break;
            }
        }
        C3300a c3300a = (C3300a) next;
        this.graphQlOperationName = c3300a != null ? c3300a.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() : null;
    }

    public final void setRequestHeaders(D headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        setRequestHeaders(toHttpHeaderList(headers));
    }

    public final void setResponseHeaders(D headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        setResponseHeaders(toHttpHeaderList(headers));
    }

    public final void setRequestHeaders(List<C3300a> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.requestHeaders = l.a().i(headers);
    }

    public final void setResponseHeaders(List<C3300a> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.responseHeaders = l.a().i(headers);
    }

    public /* synthetic */ HttpTransaction(long j, Long l9, Long l10, Long l11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l12, String str9, String str10, Long l13, String str11, boolean z3, Integer num, String str12, String str13, Long l14, String str14, String str15, Long l15, String str16, boolean z7, byte[] bArr, boolean z10, String str17, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0L : j, l9, l10, l11, str, str2, str3, str4, str5, str6, str7, str8, l12, str9, str10, l13, str11, (i7 & 131072) != 0 ? false : z3, num, str12, str13, l14, str14, str15, l15, str16, (i7 & 67108864) != 0 ? false : z7, bArr, (i7 & C.ENCODING_PCM_MU_LAW) != 0 ? false : z10, str17);
    }

    public HttpTransaction() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, 335675393, null);
    }
}
