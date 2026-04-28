package e3;

import K9.q;
import b7.InterfaceC0981b;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import f3.C3434a;
import f3.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: e3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006¨\u0006!"}, d2 = {"Le3/b;", "", "", "a", "Ljava/lang/String;", MobileAdsBridge.versionMethodName, "()Ljava/lang/String;", "version", "Lf3/b;", "b", "Lf3/b;", "getCreator", "()Lf3/b;", "creator", "Lf3/a;", t.j, "Lf3/a;", "getBrowser", "()Lf3/a;", "browser", "", "d", "Ljava/util/List;", "getPages", "()Ljava/util/List;", "pages", "Lf3/d;", "e", "getEntries", "entries", "f", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Log.kt\ncom/chuckerteam/chucker/internal/data/har/Log\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n1557#2:26\n1628#2,3:27\n*S KotlinDebug\n*F\n+ 1 Log.kt\ncom/chuckerteam/chucker/internal/data/har/Log\n*L\n22#1:26\n22#1:27,3\n*E\n"})
public final /* data */ class C3352b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("version")
    private final String version;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("creator")
    private final f3.b creator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("browser")
    private final C3434a browser;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("pages")
    private final List<Object> pages;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("entries")
    private final List<d> entries;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public C3352b(List transactions, f3.b creator) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(creator, "creator");
        List list = transactions;
        ArrayList entries = new ArrayList(q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            entries.add(new d((HttpTransaction) it.next()));
        }
        Intrinsics.checkNotNullParameter("1.2", "version");
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.version = "1.2";
        this.creator = creator;
        this.browser = null;
        this.pages = null;
        this.entries = entries;
        this.comment = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3352b)) {
            return false;
        }
        C3352b c3352b = (C3352b) obj;
        return Intrinsics.areEqual(this.version, c3352b.version) && Intrinsics.areEqual(this.creator, c3352b.creator) && Intrinsics.areEqual(this.browser, c3352b.browser) && Intrinsics.areEqual(this.pages, c3352b.pages) && Intrinsics.areEqual(this.entries, c3352b.entries) && Intrinsics.areEqual(this.comment, c3352b.comment);
    }

    public final int hashCode() {
        int iHashCode = (this.creator.hashCode() + (this.version.hashCode() * 31)) * 31;
        C3434a c3434a = this.browser;
        int iHashCode2 = (iHashCode + (c3434a == null ? 0 : c3434a.hashCode())) * 31;
        List<Object> list = this.pages;
        int iD = AbstractC4549a.d(this.entries, (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str = this.comment;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Log(version=" + this.version + ", creator=" + this.creator + ", browser=" + this.browser + ", pages=" + this.pages + ", entries=" + this.entries + ", comment=" + this.comment + ")";
    }
}
