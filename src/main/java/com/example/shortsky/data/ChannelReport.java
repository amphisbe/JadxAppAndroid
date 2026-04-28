package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/data/ChannelReport;", "", "eventName", "", "properties", "Lcom/example/shortsky/data/ChannelReport$Properties;", "contents", "Lcom/example/shortsky/data/ChannelReport$Contents;", "<init>", "(Ljava/lang/String;Lcom/example/shortsky/data/ChannelReport$Properties;Lcom/example/shortsky/data/ChannelReport$Contents;)V", "getEventName", "()Ljava/lang/String;", "getProperties", "()Lcom/example/shortsky/data/ChannelReport$Properties;", "getContents", "()Lcom/example/shortsky/data/ChannelReport$Contents;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Properties", "Contents", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChannelReport {

    @InterfaceC0981b("contents")
    private final Contents contents;

    @InterfaceC0981b("event_name")
    private final String eventName;

    @InterfaceC0981b("properties")
    private final Properties properties;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/data/ChannelReport$Contents;", "", "currency", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Contents {

        @InterfaceC0981b("currency")
        private final String currency;

        @InterfaceC0981b(AppMeasurementSdk.ConditionalUserProperty.VALUE)
        private final String value;

        public Contents() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Contents copy$default(Contents contents, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = contents.currency;
            }
            if ((i7 & 2) != 0) {
                str2 = contents.value;
            }
            return contents.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Contents copy(String currency, String value) {
            return new Contents(currency, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Contents)) {
                return false;
            }
            Contents contents = (Contents) other;
            return Intrinsics.areEqual(this.currency, contents.currency) && Intrinsics.areEqual(this.value, contents.value);
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            String str = this.currency;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.value;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return AbstractC4549a.i("Contents(currency=", this.currency, ", value=", this.value, ")");
        }

        public Contents(String str, String str2) {
            this.currency = str;
            this.value = str2;
        }

        public /* synthetic */ Contents(String str, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/example/shortsky/data/ChannelReport$Properties;", "", "contentId", "", "<init>", "(Ljava/lang/String;)V", "getContentId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Properties {

        @InterfaceC0981b(AppLovinEventParameters.CONTENT_IDENTIFIER)
        private final String contentId;

        public Properties() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Properties copy$default(Properties properties, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = properties.contentId;
            }
            return properties.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentId() {
            return this.contentId;
        }

        public final Properties copy(String contentId) {
            return new Properties(contentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Properties) && Intrinsics.areEqual(this.contentId, ((Properties) other).contentId);
        }

        public final String getContentId() {
            return this.contentId;
        }

        public int hashCode() {
            String str = this.contentId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC4549a.g("Properties(contentId=", this.contentId, ")");
        }

        public Properties(String str) {
            this.contentId = str;
        }

        public /* synthetic */ Properties(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? null : str);
        }
    }

    public ChannelReport() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ChannelReport copy$default(ChannelReport channelReport, String str, Properties properties, Contents contents, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = channelReport.eventName;
        }
        if ((i7 & 2) != 0) {
            properties = channelReport.properties;
        }
        if ((i7 & 4) != 0) {
            contents = channelReport.contents;
        }
        return channelReport.copy(str, properties, contents);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Properties getProperties() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Contents getContents() {
        return this.contents;
    }

    public final ChannelReport copy(String eventName, Properties properties, Contents contents) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new ChannelReport(eventName, properties, contents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelReport)) {
            return false;
        }
        ChannelReport channelReport = (ChannelReport) other;
        return Intrinsics.areEqual(this.eventName, channelReport.eventName) && Intrinsics.areEqual(this.properties, channelReport.properties) && Intrinsics.areEqual(this.contents, channelReport.contents);
    }

    public final Contents getContents() {
        return this.contents;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Properties getProperties() {
        return this.properties;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        Properties properties = this.properties;
        int iHashCode2 = (iHashCode + (properties == null ? 0 : properties.hashCode())) * 31;
        Contents contents = this.contents;
        return iHashCode2 + (contents != null ? contents.hashCode() : 0);
    }

    public String toString() {
        return "ChannelReport(eventName=" + this.eventName + ", properties=" + this.properties + ", contents=" + this.contents + ")";
    }

    public ChannelReport(String eventName, Properties properties, Contents contents) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.properties = properties;
        this.contents = contents;
    }

    public /* synthetic */ ChannelReport(String str, Properties properties, Contents contents, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? null : properties, (i7 & 4) != 0 ? null : contents);
    }
}
