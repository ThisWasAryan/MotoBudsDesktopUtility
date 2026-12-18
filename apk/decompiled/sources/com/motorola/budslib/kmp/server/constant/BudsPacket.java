package com.motorola.budslib.kmp.server.constant;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.aa;
import defpackage.l;
import defpackage.wa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket;", "", "HEAD", "PDU", "PAYLOAD", "Command", "Response", "Notification", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsPacket {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Command;", "Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PDU;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Command extends PDU {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Command$Companion;", "", "", "COMMAND_TYPE_NO_ACK", "I", "COMMAND_TYPE_ACK", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Companion;", "", "", "PACKET_LENGTH_STRING_MIN", "I", "FRAME_START", "FRAME_TAIL", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$HEAD;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class HEAD {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Notification;", "Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PDU;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Notification extends PDU {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Notification$Companion;", "", "", "NOTIFICATION_TYPE_NO_ACK", "I", "NOTIFICATION_TYPE_ACK", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PAYLOAD;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class PAYLOAD {
        public final int a;
        public final byte[] b;
        public final int c;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PAYLOAD$Companion;", "", "", "PAYLOAD_TYPE_UNKNOWN", "I", "PAYLOAD_TYPE_INFO", "PAYLOAD_TYPE_CONFIG", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public PAYLOAD(int i, byte[] bArr) {
            this.a = i;
            this.b = bArr;
            int i2 = i >> 8;
            int i3 = 2;
            if (i != 2) {
                if (i2 == 0) {
                    i3 = 1;
                } else if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5 && i2 != 7 && i2 != 10) {
                    i3 = 0;
                }
            }
            this.c = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PDU;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static class PDU {
        public static final Map g = MapsKt.g(new Pair(0, "get profile version"), new Pair(1, "get support features"), new Pair(2, "get support configurations"), new Pair(3, "get device name"), new Pair(4, "get hardware info"), new Pair(5, "get battery level"), new Pair(6, "get primary earbud"), new Pair(7, "set device name"), new Pair(8, "primary earbud changed"), new Pair(9, "battery level changed"), new Pair(10, "get earbuds color"), new Pair(11, "list support info and configs"), new Pair(12, "get channel id"), new Pair(256, "get toggle configs"), new Pair(257, "get toggle config"), new Pair(258, "set toggle config"), new Pair(259, "get demo state"), new Pair(260, "set demo state"), new Pair(261, "toggle config status changed"), new Pair(262, "demo state changed"), new Pair(512, "get current anc mode"), new Pair(513, "set current anc mode"), new Pair(514, "get adaptation status"), new Pair(515, "set adaptation status"), new Pair(518, "set ear canal state"), new Pair(519, "ear canal status indication"), new Pair(516, "anc mode changed"), new Pair(517, "adaptation status changed"), new Pair(768, "get EQ state"), new Pair(769, "get available EQ sets"), new Pair(770, "get EQ set"), new Pair(771, "set EQ set"), new Pair(772, "get user set number of bands"), new Pair(773, "get user set config"), new Pair(774, "set user set config"), new Pair(775, "EQ state changed"), new Pair(776, "EQ set changed"), new Pair(777, "EQ user bands changed"), new Pair(778, "get spatial audio state"), new Pair(779, "set spatial audio state"), new Pair(780, "get hi-res mode"), new Pair(781, "set hi-res mode"), new Pair(782, "get game mode"), new Pair(783, "set game mode"), new Pair(784, "spatial audio state changed"), new Pair(785, "hi-res mode state changed"), new Pair(786, "game mode state changed"), new Pair(787, "get volume boost state"), new Pair(788, "set volume boost state"), new Pair(789, "volume boost state changed"), new Pair(1024, "set fit state"), new Pair(1025, "fit status changed"), new Pair(1026, "get in-ear detection state"), new Pair(1027, "set in-ear detection state"), new Pair(1028, "in ear status changed"), new Pair(1029, "find my device"), new Pair(1030, "get dual connection state"), new Pair(1031, "set dual connection state"), new Pair(1032, "get dual connection device"), new Pair(1033, "dual connection device changed"), new Pair(1034, "get le audio state"), new Pair(1035, "set le audio state"), new Pair(1036, "in case status indication"), new Pair(1037, "in ear detection state notification"), new Pair(1038, "find my device state notification"), new Pair(1039, "dual connection state changed notification"), new Pair(1040, "le audio state changed notification"), new Pair(1536, "get fmd config values"), new Pair(1537, "set fmd config values"), new Pair(790, "get auto volume state"), new Pair(791, "set auto volume state"), new Pair(792, "get case recording state"), new Pair(793, "set case recording state"), new Pair(794, "auto volume state changed"), new Pair(795, "case recording state changed"), new Pair(1280, "set current time"), new Pair(1281, "check point data changed notification"), new Pair(1282, "get check point data status"), new Pair(1283, "get check point data"), new Pair(796, "get bass enhancement state"), new Pair(797, "set bass enhancement state"), new Pair(798, "bass enhancement state changed"), new Pair(1792, "get log collect data status"), new Pair(1793, "get log collect data"), new Pair(15, "read random nonce"), new Pair(16, "read account key"), new Pair(2560, "audio sharing control"), new Pair(2561, "get audio sharing state"), new Pair(2562, "audio sharing notification"), new Pair(520, "get danger detection state"), new Pair(521, "set danger detection state"), new Pair(522, "danger detection state changed"), new Pair(523, "get max volume protection state"), new Pair(524, "set max volume protection state"), new Pair(525, "max volume protection state changed"), new Pair(526, "get boost voice strongly state"), new Pair(527, "set boost voice strongly state"), new Pair(528, "boost voice strongly state changed"), new Pair(529, "get conversation awareness state"), new Pair(530, "set conversation awareness state"), new Pair(531, "conversation awareness state changed"), new Pair(799, "get leakage compensation state"), new Pair(800, "set leakage compensation state"), new Pair(801, "leakage compensation state changed"), new Pair(1794, "get log data type"));
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final byte[] f;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\bq\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010&\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0004R\u0014\u0010'\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0004R\u0014\u0010(\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0004R\u0014\u0010*\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0004R\u0014\u0010+\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0004R\u0014\u0010,\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0004R\u0014\u0010-\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0004R\u0014\u0010.\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0004R\u0014\u0010/\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0004R\u0014\u00100\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0004R\u0014\u00101\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0004R\u0014\u00102\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0004R\u0014\u00103\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0004R\u0014\u00104\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0004R\u0014\u00105\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0004R\u0014\u00106\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0004R\u0014\u00107\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0004R\u0014\u00108\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0004R\u0014\u00109\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0004R\u0014\u0010:\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0004R\u0014\u0010;\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0004R\u0014\u0010<\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0004R\u0014\u0010=\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\u0004R\u0014\u0010>\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0004R\u0014\u0010?\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\u0004R\u0014\u0010@\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0004R\u0014\u0010A\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010\u0004R\u0014\u0010B\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0004R\u0014\u0010C\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\u0004R\u0014\u0010D\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0004R\u0014\u0010E\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\u0004R\u0014\u0010F\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0004R\u0014\u0010G\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\u0004R\u0014\u0010H\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0004R\u0014\u0010I\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\u0004R\u0014\u0010J\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0004R\u0014\u0010K\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\u0004R\u0014\u0010L\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0004R\u0014\u0010M\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\u0004R\u0014\u0010N\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0004R\u0014\u0010O\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010\u0004R\u0014\u0010P\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0004R\u0014\u0010Q\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010\u0004R\u0014\u0010R\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\u0004R\u0014\u0010S\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\u0004R\u0014\u0010T\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010\u0004R\u0014\u0010U\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010\u0004R\u0014\u0010V\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\u0004R\u0014\u0010W\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010\u0004R\u0014\u0010X\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u0010\u0004R\u0014\u0010Y\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bY\u0010\u0004R\u0014\u0010Z\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bZ\u0010\u0004R\u0014\u0010[\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u0010\u0004R\u0014\u0010\\\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\\\u0010\u0004R\u0014\u0010]\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010\u0004R\u0014\u0010^\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b^\u0010\u0004R\u0014\u0010_\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010\u0004R\u0014\u0010`\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u0010\u0004R\u0014\u0010a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010\u0004R\u0014\u0010b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010\u0004R\u0014\u0010c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010\u0004R\u0014\u0010d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010\u0004R\u0014\u0010e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010\u0004R\u0014\u0010f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010\u0004R\u0014\u0010g\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u0010\u0004R\u0014\u0010h\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u0010\u0004R\u0014\u0010i\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bi\u0010\u0004R\u0014\u0010j\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bj\u0010\u0004R\u0014\u0010k\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bk\u0010\u0004R\u0014\u0010l\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bl\u0010\u0004R\u0014\u0010m\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bm\u0010\u0004R\u0014\u0010n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bn\u0010\u0004R\u0014\u0010o\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bo\u0010\u0004R\u0014\u0010p\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010\u0004R\u0014\u0010q\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010\u0004R\u0014\u0010r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010\u0004¨\u0006s"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PDU$Companion;", "", "", "OP_CODE_UNKNOWN", "I", "OP_GET_PROFILE_VERSION", "OP_GET_SUPPORT_FEATURE", "OP_GET_SUPPORT_CONFIGURATIONS", "OP_GET_DEVICE_NAME", "OP_GET_HARDWARE_INFO", "OP_GET_EARBUDS_BATTERY_LEVEL", "OP_GET_PRIMARY_EARBUD", "OP_SET_DEVICE_NAME", "OP_PRIMARY_EARBUD_CHANGED", "OP_BATTERY_LEVEL_CHANGED", "OP_GET_EARBUDS_COLOR", "OP_LIST_SUPPORT_INFO_AND_CONFIGS", "OP_GET_CHANNEL_ID", "OP_SET_SUPPORT_CONFIGURATIONS", "OP_SUPPORT_CONFIGURATIONS_CHANGED", "OP_READ_RANDOM_NONCE", "OP_READ_ACCOUNT_KEY_COMMAND", "OP_GET_TOGGLE_CONFIGURATIONS", "OP_GET_TOGGLE_CONFIGURATION", "OP_SET_TOGGLE_CONFIGURATION", "OP_GET_DEMO_STATE", "OP_SET_DEMO_STATE", "OP_TOGGLE_CONFIGURATION_STATUS_CHANGED", "OP_DEMO_STATE_CHANGED", "OP_GET_CURRENT_ANC_MODE", "OP_SET_CURRENT_ANC_MODE", "OP_GET_ADAPTATION_STATUS", "OP_SET_ADAPTATION_STATUS", "OP_ANC_MODE_CHANGED", "OP_ADAPTATION_STATUS_CHANGED", "OP_SET_EAR_CANAL_STATE", "OP_EAR_CANAL_STATUS_INDICATION", "OP_GET_DANGER_DETECTION_STATE", "OP_SET_DANGER_DETECTION_STATE", "OP_DANGER_DETECTION_STATE_CHANGED", "OP_GET_MAX_VOLUME_PROTECTION_STATE", "OP_SET_MAX_VOLUME_PROTECTION_STATE", "OP_MAX_VOLUME_PROTECTION_STATE_CHANGED", "OP_GET_BOOST_VOICE_STRONGLY_STATE", "OP_SET_BOOST_VOICE_STRONGLY_STATE", "OP_BOOST_VOICE_STRONGLY_STATE_CHANGED", "OP_GET_CONVERSATION_AWARENESS_STATE", "OP_SET_CONVERSATION_AWARENESS_STATE", "OP_CONVERSATION_AWARENESS_STATE_CHANGED", "OP_GET_EQ_STATE", "OP_GET_AVAILABLE_EQ_SETS", "OP_GET_EQ_SET", "OP_SET_EQ_SET", "OP_GET_USER_SET_NUMBER_OF_BANDS", "OP_GET_USER_SET_CONFIGURATION", "OP_SET_USER_SET_CONFIGURATION", "OP_EQ_STATE_CHANGED", "OP_EQ_SET_CHANGED", "OP_EQ_USER_BANDS_CHANGED", "OP_GET_SPATIAL_AUDIO_STATE", "OP_SET_SPATIAL_AUDIO_STATE", "OP_GET_HI_RES_MODE_STATE", "OP_SET_HI_RES_MODE_STATE", "OP_GET_GAME_MODE_STATE", "OP_SET_GAME_MODE_STATE", "OP_SPATIAL_AUDIO_STATE_CHANGED", "OP_HI_RES_MODE_STATE_CHANGED", "OP_GAME_MODE_STATE_CHANGED", "OP_GET_VOLUME_BOOST_STATE", "OP_SET_VOLUME_BOOST_STATE", "OP_VOLUME_BOOST_STATE_CHANGED", "OP_GET_AUTO_VOLUME_STATE", "OP_SET_AUTO_VOLUME_STATE", "OP_GET_CASE_RECORDING_STATE", "OP_SET_CASE_RECORDING_STATE", "OP_AUTO_VOLUME_STATE_CHANGED", "OP_CASE_RECORDING_STATE_CHANGED", "OP_GET_BASS_ENHANCEMENT_STATE", "OP_SET_BASS_ENHANCEMENT_STATE", "OP_BASS_ENHANCEMENT_STATE_CHANGED", "OP_GET_LEAKAGE_COMPENSATION_STATE", "OP_SET_LEAKAGE_COMPENSATION_STATE", "OP_LEAKAGE_COMPENSATION_STATE_CHANGED", "OP_SET_FIT_STATE", "OP_FIT_STATUS_INDICATION", "OP_GET_IN_EAR_DETECTION_STATE", "OP_SET_IN_EAR_DETECTION_STATE", "OP_IN_EAR_STATUS_INDICATION", "OP_FIND_MY_DEVICE", "OP_GET_DUAL_CONNECTION_STATE", "OP_SET_DUAL_CONNECTION_STATE", "OP_GET_DUAL_CONNECTION_DEVICE", "OP_DUAL_CONNECTION_DEVICE_INDICATE", "OP_GET_LE_AUDIO_STATE", "OP_SET_LE_AUDIO_STATE", "OP_IN_CASE_STATUS_INDICATION", "OP_IN_EAR_DETECTION_STATE_NOTIFICATION", "OP_FIND_MY_DEVICE_STATE_NOTIFICATION", "OP_DUAL_CONNECTION_STATE_CHANGED_NOTIFICATION", "OP_LE_AUDIO_STATE_CHANGED_NOTIFICATION", "OP_SET_CURRENT_TIME", "OP_CHECK_POINT_DATA_NOTIFICATION", "OP_GET_CHECK_POINT_DATA_STATUS", "OP_GET_CHECK_POINT_DATA", "OP_GET_FMD_CONFIG_VALUES", "OP_SET_FMD_CONFIG_VALUES", "OP_GET_LOG_COLLECT_DATA_STATUS", "OP_GET_LOG_COLLECT_DATA", "OP_GET_LOG_DATA_TYPE", "OP_AUDIO_SHARING_CONTROL", "OP_GET_AUDIO_SHARING_STATE", "OP_AUDIO_SHARING_NOTIFICATION", "RESULT_SUCCESS", "RESULT_FEATURE_NOT_SUPPORT", "RESULT_COMMAND_NOT_SUPPORT", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
            public static String a(int i) {
                String str = (String) PDU.g.get(Integer.valueOf(i));
                return str == null ? wa.e(i, "unknown opCode ") : str;
            }
        }

        public PDU(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = bArr;
        }

        public final String toString() {
            String str;
            String strA = Companion.a(this.a);
            int i = this.b;
            if (i == 0) {
                str = "command no ack";
            } else if (i == 32) {
                str = "response no ack";
            } else if (i == 64) {
                str = "notification no ack";
            } else if (i == 128) {
                str = "command ack";
            } else if (i != 160) {
                str = i != 192 ? "unknown pdu type" : "notification ack";
            } else {
                str = "response ack";
            }
            byte[] bArr = this.f;
            String strConcat = bArr == null ? "" : ArraysKt.J(bArr, ",", new aa(23), 30).concat(",");
            StringBuilder sbT = l.t("pdu {opcode -> [", strA, "] type-> [", str, "] result-> [");
            wa.n(sbT, this.c, "] length-> [", this.d, "] sn number-> [");
            sbT.append(this.e);
            sbT.append("] payload-> ");
            sbT.append(strConcat);
            sbT.append("}");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Response;", "Lcom/motorola/budslib/kmp/server/constant/BudsPacket$PDU;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Response extends PDU {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/server/constant/BudsPacket$Response$Companion;", "", "", "RESPONSE_TYPE_NO_ACK", "I", "RESPONSE_TYPE_ACK", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }
    }
}
