package A5;

import A5.f;
import a1.C0694b;
import a1.C0695c;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.ViewGroup;
import androidx.fragment.app.C0751b;
import androidx.fragment.app.C0753c;
import androidx.fragment.app.C0758e0;
import androidx.fragment.app.C0770k0;
import androidx.fragment.app.o0;
import androidx.versionedparcelable.ParcelImpl;
import b1.C0826a;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f195a;

    public /* synthetic */ f(int i7) {
        this.f195a = i7;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Uri mediaUri;
        Bundle bundle;
        switch (this.f195a) {
            case 0:
                g gVar = new g(0, 0);
                gVar.f196a = 1;
                gVar.f197b = 0.0f;
                gVar.f198c = 1.0f;
                gVar.f199d = -1;
                gVar.f200e = -1.0f;
                gVar.f201f = -1;
                gVar.f202g = -1;
                gVar.f203h = 16777215;
                gVar.f204i = 16777215;
                gVar.f196a = parcel.readInt();
                gVar.f197b = parcel.readFloat();
                gVar.f198c = parcel.readFloat();
                gVar.f199d = parcel.readInt();
                gVar.f200e = parcel.readFloat();
                gVar.f201f = parcel.readInt();
                gVar.f202g = parcel.readInt();
                gVar.f203h = parcel.readInt();
                gVar.f204i = parcel.readInt();
                gVar.j = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) gVar).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) gVar).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) gVar).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) gVar).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) gVar).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) gVar).width = parcel.readInt();
                return gVar;
            case 1:
                i iVar = new i(-2, -2);
                iVar.f213a = 0.0f;
                iVar.f214b = 1.0f;
                iVar.f215c = -1;
                iVar.f216d = -1.0f;
                iVar.f219g = 16777215;
                iVar.f220h = 16777215;
                iVar.f213a = parcel.readFloat();
                iVar.f214b = parcel.readFloat();
                iVar.f215c = parcel.readInt();
                iVar.f216d = parcel.readFloat();
                iVar.f217e = parcel.readInt();
                iVar.f218f = parcel.readInt();
                iVar.f219g = parcel.readInt();
                iVar.f220h = parcel.readInt();
                iVar.f221i = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) iVar).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) iVar).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) iVar).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) iVar).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) iVar).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) iVar).width = parcel.readInt();
                return iVar;
            case 2:
                k kVar = new k();
                kVar.f231a = parcel.readInt();
                kVar.f232b = parcel.readInt();
                return kVar;
            case 3:
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new F4.k((Uri) parcel.readParcelable(F4.k.class.getClassLoader()), parcel.readString(), parcel.readInt(), parcel.readString());
            case 4:
                F5.b bVar = new F5.b();
                bVar.f2983i = 255;
                bVar.k = -2;
                bVar.f2984l = -2;
                bVar.f2985m = -2;
                bVar.f2992t = Boolean.TRUE;
                bVar.f2975a = parcel.readInt();
                bVar.f2976b = (Integer) parcel.readSerializable();
                bVar.f2977c = (Integer) parcel.readSerializable();
                bVar.f2978d = (Integer) parcel.readSerializable();
                bVar.f2979e = (Integer) parcel.readSerializable();
                bVar.f2980f = (Integer) parcel.readSerializable();
                bVar.f2981g = (Integer) parcel.readSerializable();
                bVar.f2982h = (Integer) parcel.readSerializable();
                bVar.f2983i = parcel.readInt();
                bVar.j = parcel.readString();
                bVar.k = parcel.readInt();
                bVar.f2984l = parcel.readInt();
                bVar.f2985m = parcel.readInt();
                bVar.f2987o = parcel.readString();
                bVar.f2988p = parcel.readString();
                bVar.f2989q = parcel.readInt();
                bVar.f2991s = (Integer) parcel.readSerializable();
                bVar.f2993u = (Integer) parcel.readSerializable();
                bVar.f2994v = (Integer) parcel.readSerializable();
                bVar.f2995w = (Integer) parcel.readSerializable();
                bVar.f2996x = (Integer) parcel.readSerializable();
                bVar.f2997y = (Integer) parcel.readSerializable();
                bVar.f2998z = (Integer) parcel.readSerializable();
                bVar.f2973C = (Integer) parcel.readSerializable();
                bVar.f2971A = (Integer) parcel.readSerializable();
                bVar.f2972B = (Integer) parcel.readSerializable();
                bVar.f2992t = (Boolean) parcel.readSerializable();
                bVar.f2986n = (Locale) parcel.readSerializable();
                bVar.f2974D = (Boolean) parcel.readSerializable();
                return bVar;
            case 5:
                return new WrappedParcelable(parcel);
            case 6:
                L5.a aVar = new L5.a(parcel);
                aVar.f5317a = ((Integer) parcel.readValue(L5.a.class.getClassLoader())).intValue();
                return aVar;
            case 7:
                return new ParcelImpl(parcel);
            case 8:
                S.k kVar2 = new S.k(parcel);
                kVar2.f7156a = parcel.readInt();
                return kVar2;
            case 9:
                String string = parcel.readString();
                string.getClass();
                return new X0.a(parcel.readInt(), string);
            case 10:
                return new Y0.a(parcel);
            case 11:
                return new Z0.a(parcel);
            case 12:
                return new Z0.b(parcel);
            case 13:
                return new C0694b(parcel);
            case 14:
                return new C0695c(parcel);
            case 15:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new f(15);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final int f9167a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final MediaDescriptionCompat f9168b;

                    {
                        this.f9167a = parcel.readInt();
                        this.f9168b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f9167a + ", mDescription=" + this.f9168b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i7) {
                        parcel2.writeInt(this.f9167a);
                        this.f9168b.writeToParcel(parcel2, i7);
                    }
                };
            case 16:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle extras = mediaDescription.getExtras();
                if (extras != null) {
                    extras.setClassLoader(android.support.v4.media.session.a.class.getClassLoader());
                    mediaUri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                } else {
                    mediaUri = null;
                }
                if (mediaUri == null) {
                    bundle = extras;
                } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                    bundle = null;
                } else {
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = extras;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                mediaDescriptionCompat.f9177i = objCreateFromParcel;
                return mediaDescriptionCompat;
            case 17:
                return new MediaMetadataCompat(parcel);
            case 18:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 19:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new f(19);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final MediaDescriptionCompat f9181a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final long f9182b;

                    {
                        this.f9181a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.f9182b = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb2.append(this.f9181a);
                        sb2.append(", Id=");
                        return Z1.a.g(this.f9182b, " }", sb2);
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i7) {
                        this.f9181a.writeToParcel(parcel2, i7);
                        parcel2.writeLong(this.f9182b);
                    }
                };
            case 20:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.f9183a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return mediaSessionCompat$ResultReceiverWrapper;
            case 21:
                final Parcelable parcelable = parcel.readParcelable(null);
                return new Parcelable(parcelable) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new f(21);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final Parcelable f9184a;

                    {
                        this.f9184a = parcelable;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
                        Parcelable parcelable2 = this.f9184a;
                        if (parcelable2 == null) {
                            return mediaSessionCompat$Token.f9184a == null;
                        }
                        Parcelable parcelable3 = mediaSessionCompat$Token.f9184a;
                        if (parcelable3 == null) {
                            return false;
                        }
                        return parcelable2.equals(parcelable3);
                    }

                    public final int hashCode() {
                        Parcelable parcelable2 = this.f9184a;
                        if (parcelable2 == null) {
                            return 0;
                        }
                        return parcelable2.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i7) {
                        parcel2.writeParcelable(this.f9184a, i7);
                    }
                };
            case 22:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f9185a = parcel.readInt();
                parcelableVolumeInfo.f9187c = parcel.readInt();
                parcelableVolumeInfo.f9188d = parcel.readInt();
                parcelableVolumeInfo.f9189e = parcel.readInt();
                parcelableVolumeInfo.f9186b = parcel.readInt();
                return parcelableVolumeInfo;
            case 23:
                return new PlaybackStateCompat(parcel);
            case 24:
                return new C0751b(parcel);
            case 25:
                return new C0753c(parcel);
            case 26:
                C0758e0 c0758e0 = new C0758e0();
                c0758e0.f10016a = parcel.readString();
                c0758e0.f10017b = parcel.readInt();
                return c0758e0;
            case 27:
                C0770k0 c0770k0 = new C0770k0();
                c0770k0.f10077e = null;
                c0770k0.f10078f = new ArrayList();
                c0770k0.f10079g = new ArrayList();
                c0770k0.f10073a = parcel.createStringArrayList();
                c0770k0.f10074b = parcel.createStringArrayList();
                c0770k0.f10075c = (C0751b[]) parcel.createTypedArray(C0751b.CREATOR);
                c0770k0.f10076d = parcel.readInt();
                c0770k0.f10077e = parcel.readString();
                c0770k0.f10078f = parcel.createStringArrayList();
                c0770k0.f10079g = parcel.createTypedArrayList(C0753c.CREATOR);
                c0770k0.f10080h = parcel.createTypedArrayList(C0758e0.CREATOR);
                return c0770k0;
            case 28:
                return new o0(parcel);
            default:
                return new C0826a(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f195a) {
            case 0:
                return new g[i7];
            case 1:
                return new i[i7];
            case 2:
                return new k[i7];
            case 3:
                return new F4.k[i7];
            case 4:
                return new F5.b[i7];
            case 5:
                return new WrappedParcelable[i7];
            case 6:
                return new L5.a[i7];
            case 7:
                return new ParcelImpl[i7];
            case 8:
                return new S.k[i7];
            case 9:
                return new X0.a[i7];
            case 10:
                return new Y0.a[i7];
            case 11:
                return new Z0.a[i7];
            case 12:
                return new Z0.b[i7];
            case 13:
                return new C0694b[i7];
            case 14:
                return new C0695c[i7];
            case 15:
                return new MediaBrowserCompat$MediaItem[i7];
            case 16:
                return new MediaDescriptionCompat[i7];
            case 17:
                return new MediaMetadataCompat[i7];
            case 18:
                return new RatingCompat[i7];
            case 19:
                return new MediaSessionCompat$QueueItem[i7];
            case 20:
                return new MediaSessionCompat$ResultReceiverWrapper[i7];
            case 21:
                return new MediaSessionCompat$Token[i7];
            case 22:
                return new ParcelableVolumeInfo[i7];
            case 23:
                return new PlaybackStateCompat[i7];
            case 24:
                return new C0751b[i7];
            case 25:
                return new C0753c[i7];
            case 26:
                return new C0758e0[i7];
            case 27:
                return new C0770k0[i7];
            case 28:
                return new o0[i7];
            default:
                return new C0826a[i7];
        }
    }
}
