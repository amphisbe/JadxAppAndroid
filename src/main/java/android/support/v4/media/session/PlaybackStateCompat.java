package android.support.v4.media.session;

import A5.f;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new f(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f9196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f9198i;
    public final long j;
    public final Bundle k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f9200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f9202d;

        public CustomAction(Parcel parcel) {
            this.f9199a = parcel.readString();
            this.f9200b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f9201c = parcel.readInt();
            this.f9202d = parcel.readBundle(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f9200b) + ", mIcon=" + this.f9201c + ", mExtras=" + this.f9202d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            parcel.writeString(this.f9199a);
            TextUtils.writeToParcel(this.f9200b, parcel, i7);
            parcel.writeInt(this.f9201c);
            parcel.writeBundle(this.f9202d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f9190a = parcel.readInt();
        this.f9191b = parcel.readLong();
        this.f9193d = parcel.readFloat();
        this.f9197h = parcel.readLong();
        this.f9192c = parcel.readLong();
        this.f9194e = parcel.readLong();
        this.f9196g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f9198i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.j = parcel.readLong();
        this.k = parcel.readBundle(a.class.getClassLoader());
        this.f9195f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f9190a);
        sb2.append(", position=");
        sb2.append(this.f9191b);
        sb2.append(", buffered position=");
        sb2.append(this.f9192c);
        sb2.append(", speed=");
        sb2.append(this.f9193d);
        sb2.append(", updated=");
        sb2.append(this.f9197h);
        sb2.append(", actions=");
        sb2.append(this.f9194e);
        sb2.append(", error code=");
        sb2.append(this.f9195f);
        sb2.append(", error message=");
        sb2.append(this.f9196g);
        sb2.append(", custom actions=");
        sb2.append(this.f9198i);
        sb2.append(", active item id=");
        return Z1.a.g(this.j, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f9190a);
        parcel.writeLong(this.f9191b);
        parcel.writeFloat(this.f9193d);
        parcel.writeLong(this.f9197h);
        parcel.writeLong(this.f9192c);
        parcel.writeLong(this.f9194e);
        TextUtils.writeToParcel(this.f9196g, parcel, i7);
        parcel.writeTypedList(this.f9198i);
        parcel.writeLong(this.j);
        parcel.writeBundle(this.k);
        parcel.writeInt(this.f9195f);
    }
}
