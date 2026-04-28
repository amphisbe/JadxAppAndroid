package androidx.media;

import com.ss.ttm.player.MediaPlayer;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10222a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10223b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10224c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10225d = -1;

    public final boolean equals(Object obj) {
        int i7;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f10223b == audioAttributesImplBase.f10223b) {
            int i9 = this.f10224c;
            int i10 = audioAttributesImplBase.f10224c;
            int i11 = audioAttributesImplBase.f10225d;
            if (i11 == -1) {
                int i12 = audioAttributesImplBase.f10222a;
                int i13 = AudioAttributesCompat.f10218b;
                if ((i10 & 1) != 1) {
                    if ((i10 & 4) != 4) {
                        switch (i12) {
                            case 2:
                                i7 = 0;
                                break;
                            case 3:
                                i7 = 8;
                                break;
                            case 4:
                                i7 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i7 = 5;
                                break;
                            case 6:
                                i7 = 2;
                                break;
                            case 11:
                                i7 = 10;
                                break;
                            case 12:
                            default:
                                i7 = 3;
                                break;
                            case 13:
                                i7 = 1;
                                break;
                        }
                    } else {
                        i7 = 6;
                    }
                } else {
                    i7 = 7;
                }
            } else {
                i7 = i11;
            }
            if (i7 == 6) {
                i10 |= 4;
            } else if (i7 == 7) {
                i10 |= 1;
            }
            if (i9 == (i10 & MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME) && this.f10222a == audioAttributesImplBase.f10222a && this.f10225d == i11) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10223b), Integer.valueOf(this.f10224c), Integer.valueOf(this.f10222a), Integer.valueOf(this.f10225d)});
    }

    public final String toString() {
        String strK;
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f10225d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f10225d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        int i7 = this.f10222a;
        int i9 = AudioAttributesCompat.f10218b;
        switch (i7) {
            case 0:
                strK = "USAGE_UNKNOWN";
                break;
            case 1:
                strK = "USAGE_MEDIA";
                break;
            case 2:
                strK = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strK = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strK = "USAGE_ALARM";
                break;
            case 5:
                strK = "USAGE_NOTIFICATION";
                break;
            case 6:
                strK = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strK = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strK = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strK = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strK = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strK = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strK = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strK = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strK = "USAGE_GAME";
                break;
            case 15:
            default:
                strK = AbstractC3879d.k(i7, "unknown usage ");
                break;
            case 16:
                strK = "USAGE_ASSISTANT";
                break;
        }
        sb2.append(strK);
        sb2.append(" content=");
        sb2.append(this.f10223b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f10224c).toUpperCase());
        return sb2.toString();
    }
}
