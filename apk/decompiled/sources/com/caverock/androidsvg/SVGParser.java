package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import defpackage.yb;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class SVGParser {
    public int d;
    public SVG a = null;
    public SVG.SvgContainer b = null;
    public boolean c = false;
    public boolean e = false;
    public SVGElem f = null;
    public StringBuilder g = null;
    public boolean h = false;
    public StringBuilder i = null;

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVGParser$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SVGAttr.values().length];
            b = iArr;
            try {
                SVGAttr sVGAttr = SVGAttr.f;
                iArr[82] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = b;
                SVGAttr sVGAttr2 = SVGAttr.f;
                iArr2[83] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = b;
                SVGAttr sVGAttr3 = SVGAttr.f;
                iArr3[81] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = b;
                SVGAttr sVGAttr4 = SVGAttr.f;
                iArr4[25] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                int[] iArr5 = b;
                SVGAttr sVGAttr5 = SVGAttr.f;
                iArr5[79] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                int[] iArr6 = b;
                SVGAttr sVGAttr6 = SVGAttr.f;
                iArr6[26] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                int[] iArr7 = b;
                SVGAttr sVGAttr7 = SVGAttr.f;
                iArr7[48] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                int[] iArr8 = b;
                SVGAttr sVGAttr8 = SVGAttr.f;
                iArr8[13] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                int[] iArr9 = b;
                SVGAttr sVGAttr9 = SVGAttr.f;
                iArr9[43] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                int[] iArr10 = b;
                SVGAttr sVGAttr10 = SVGAttr.f;
                iArr10[56] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                int[] iArr11 = b;
                SVGAttr sVGAttr11 = SVGAttr.f;
                iArr11[57] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                int[] iArr12 = b;
                SVGAttr sVGAttr12 = SVGAttr.f;
                iArr12[6] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                int[] iArr13 = b;
                SVGAttr sVGAttr13 = SVGAttr.f;
                iArr13[7] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                int[] iArr14 = b;
                SVGAttr sVGAttr14 = SVGAttr.f;
                iArr14[49] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                int[] iArr15 = b;
                SVGAttr sVGAttr15 = SVGAttr.f;
                iArr15[84] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                int[] iArr16 = b;
                SVGAttr sVGAttr16 = SVGAttr.f;
                iArr16[85] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                int[] iArr17 = b;
                SVGAttr sVGAttr17 = SVGAttr.f;
                iArr17[86] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                int[] iArr18 = b;
                SVGAttr sVGAttr18 = SVGAttr.f;
                iArr18[87] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                int[] iArr19 = b;
                SVGAttr sVGAttr19 = SVGAttr.f;
                iArr19[9] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                int[] iArr20 = b;
                SVGAttr sVGAttr20 = SVGAttr.f;
                iArr20[10] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                int[] iArr21 = b;
                SVGAttr sVGAttr21 = SVGAttr.f;
                iArr21[52] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                int[] iArr22 = b;
                SVGAttr sVGAttr22 = SVGAttr.f;
                iArr22[53] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                int[] iArr23 = b;
                SVGAttr sVGAttr23 = SVGAttr.f;
                iArr23[73] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                int[] iArr24 = b;
                SVGAttr sVGAttr24 = SVGAttr.f;
                iArr24[54] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                int[] iArr25 = b;
                SVGAttr sVGAttr25 = SVGAttr.f;
                iArr25[55] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                int[] iArr26 = b;
                SVGAttr sVGAttr26 = SVGAttr.f;
                iArr26[50] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                int[] iArr27 = b;
                SVGAttr sVGAttr27 = SVGAttr.f;
                iArr27[51] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                int[] iArr28 = b;
                SVGAttr sVGAttr28 = SVGAttr.f;
                iArr28[34] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                int[] iArr29 = b;
                SVGAttr sVGAttr29 = SVGAttr.f;
                iArr29[32] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                int[] iArr30 = b;
                SVGAttr sVGAttr30 = SVGAttr.f;
                iArr30[33] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                int[] iArr31 = b;
                SVGAttr sVGAttr31 = SVGAttr.f;
                iArr31[41] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                int[] iArr32 = b;
                SVGAttr sVGAttr32 = SVGAttr.f;
                iArr32[24] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                int[] iArr33 = b;
                SVGAttr sVGAttr33 = SVGAttr.f;
                iArr33[23] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                int[] iArr34 = b;
                SVGAttr sVGAttr34 = SVGAttr.f;
                iArr34[60] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                int[] iArr35 = b;
                SVGAttr sVGAttr35 = SVGAttr.f;
                iArr35[11] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                int[] iArr36 = b;
                SVGAttr sVGAttr36 = SVGAttr.f;
                iArr36[12] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                int[] iArr37 = b;
                SVGAttr sVGAttr37 = SVGAttr.f;
                iArr37[39] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                int[] iArr38 = b;
                SVGAttr sVGAttr38 = SVGAttr.f;
                iArr38[3] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                int[] iArr39 = b;
                SVGAttr sVGAttr39 = SVGAttr.f;
                iArr39[61] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                int[] iArr40 = b;
                SVGAttr sVGAttr40 = SVGAttr.f;
                iArr40[46] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                int[] iArr41 = b;
                SVGAttr sVGAttr41 = SVGAttr.f;
                iArr41[44] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                int[] iArr42 = b;
                SVGAttr sVGAttr42 = SVGAttr.f;
                iArr42[45] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                int[] iArr43 = b;
                SVGAttr sVGAttr43 = SVGAttr.f;
                iArr43[37] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                int[] iArr44 = b;
                SVGAttr sVGAttr44 = SVGAttr.f;
                iArr44[36] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                int[] iArr45 = b;
                SVGAttr sVGAttr45 = SVGAttr.f;
                iArr45[72] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                int[] iArr46 = b;
                SVGAttr sVGAttr46 = SVGAttr.f;
                iArr46[0] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                int[] iArr47 = b;
                SVGAttr sVGAttr47 = SVGAttr.f;
                iArr47[15] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                int[] iArr48 = b;
                SVGAttr sVGAttr48 = SVGAttr.f;
                iArr48[16] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                int[] iArr49 = b;
                SVGAttr sVGAttr49 = SVGAttr.f;
                iArr49[17] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                int[] iArr50 = b;
                SVGAttr sVGAttr50 = SVGAttr.f;
                iArr50[64] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                int[] iArr51 = b;
                SVGAttr sVGAttr51 = SVGAttr.f;
                iArr51[70] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                int[] iArr52 = b;
                SVGAttr sVGAttr52 = SVGAttr.f;
                iArr52[71] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                int[] iArr53 = b;
                SVGAttr sVGAttr53 = SVGAttr.f;
                iArr53[67] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                int[] iArr54 = b;
                SVGAttr sVGAttr54 = SVGAttr.f;
                iArr54[68] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                int[] iArr55 = b;
                SVGAttr sVGAttr55 = SVGAttr.f;
                iArr55[69] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                int[] iArr56 = b;
                SVGAttr sVGAttr56 = SVGAttr.f;
                iArr56[65] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                int[] iArr57 = b;
                SVGAttr sVGAttr57 = SVGAttr.f;
                iArr57[66] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                int[] iArr58 = b;
                SVGAttr sVGAttr58 = SVGAttr.f;
                iArr58[40] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                int[] iArr59 = b;
                SVGAttr sVGAttr59 = SVGAttr.f;
                iArr59[5] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                int[] iArr60 = b;
                SVGAttr sVGAttr60 = SVGAttr.f;
                iArr60[18] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                int[] iArr61 = b;
                SVGAttr sVGAttr61 = SVGAttr.f;
                iArr61[19] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                int[] iArr62 = b;
                SVGAttr sVGAttr62 = SVGAttr.f;
                iArr62[20] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                int[] iArr63 = b;
                SVGAttr sVGAttr63 = SVGAttr.f;
                iArr63[21] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                int[] iArr64 = b;
                SVGAttr sVGAttr64 = SVGAttr.f;
                iArr64[22] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                int[] iArr65 = b;
                SVGAttr sVGAttr65 = SVGAttr.f;
                iArr65[75] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                int[] iArr66 = b;
                SVGAttr sVGAttr66 = SVGAttr.f;
                iArr66[8] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                int[] iArr67 = b;
                SVGAttr sVGAttr67 = SVGAttr.f;
                iArr67[74] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                int[] iArr68 = b;
                SVGAttr sVGAttr68 = SVGAttr.f;
                iArr68[42] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                int[] iArr69 = b;
                SVGAttr sVGAttr69 = SVGAttr.f;
                iArr69[28] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                int[] iArr70 = b;
                SVGAttr sVGAttr70 = SVGAttr.f;
                iArr70[29] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                int[] iArr71 = b;
                SVGAttr sVGAttr71 = SVGAttr.f;
                iArr71[30] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                int[] iArr72 = b;
                SVGAttr sVGAttr72 = SVGAttr.f;
                iArr72[31] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                int[] iArr73 = b;
                SVGAttr sVGAttr73 = SVGAttr.f;
                iArr73[14] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                int[] iArr74 = b;
                SVGAttr sVGAttr74 = SVGAttr.f;
                iArr74[90] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                int[] iArr75 = b;
                SVGAttr sVGAttr75 = SVGAttr.f;
                iArr75[62] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                int[] iArr76 = b;
                SVGAttr sVGAttr76 = SVGAttr.f;
                iArr76[63] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                int[] iArr77 = b;
                SVGAttr sVGAttr77 = SVGAttr.f;
                iArr77[1] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                int[] iArr78 = b;
                SVGAttr sVGAttr78 = SVGAttr.f;
                iArr78[2] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                int[] iArr79 = b;
                SVGAttr sVGAttr79 = SVGAttr.f;
                iArr79[4] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                int[] iArr80 = b;
                SVGAttr sVGAttr80 = SVGAttr.f;
                iArr80[35] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                int[] iArr81 = b;
                SVGAttr sVGAttr81 = SVGAttr.f;
                iArr81[58] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                int[] iArr82 = b;
                SVGAttr sVGAttr82 = SVGAttr.f;
                iArr82[59] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                int[] iArr83 = b;
                SVGAttr sVGAttr83 = SVGAttr.f;
                iArr83[88] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                int[] iArr84 = b;
                SVGAttr sVGAttr84 = SVGAttr.f;
                iArr84[89] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                int[] iArr85 = b;
                SVGAttr sVGAttr85 = SVGAttr.f;
                iArr85[78] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                int[] iArr86 = b;
                SVGAttr sVGAttr86 = SVGAttr.f;
                iArr86[27] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                int[] iArr87 = b;
                SVGAttr sVGAttr87 = SVGAttr.f;
                iArr87[80] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                int[] iArr88 = b;
                SVGAttr sVGAttr88 = SVGAttr.f;
                iArr88[77] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                int[] iArr89 = b;
                SVGAttr sVGAttr89 = SVGAttr.f;
                iArr89[38] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr90 = new int[SVGElem.values().length];
            a = iArr90;
            try {
                SVGElem sVGElem = SVGElem.f;
                iArr90[0] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                int[] iArr91 = a;
                SVGElem sVGElem2 = SVGElem.f;
                iArr91[7] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                int[] iArr92 = a;
                SVGElem sVGElem3 = SVGElem.f;
                iArr92[1] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                int[] iArr93 = a;
                SVGElem sVGElem4 = SVGElem.f;
                iArr93[4] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                int[] iArr94 = a;
                SVGElem sVGElem5 = SVGElem.f;
                iArr94[29] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                int[] iArr95 = a;
                SVGElem sVGElem6 = SVGElem.f;
                iArr95[13] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                int[] iArr96 = a;
                SVGElem sVGElem7 = SVGElem.f;
                iArr96[18] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                int[] iArr97 = a;
                SVGElem sVGElem8 = SVGElem.f;
                iArr97[2] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                int[] iArr98 = a;
                SVGElem sVGElem9 = SVGElem.f;
                iArr98[6] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                int[] iArr99 = a;
                SVGElem sVGElem10 = SVGElem.f;
                iArr99[9] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                int[] iArr100 = a;
                SVGElem sVGElem11 = SVGElem.f;
                iArr100[16] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                int[] iArr101 = a;
                SVGElem sVGElem12 = SVGElem.f;
                iArr101[15] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                int[] iArr102 = a;
                SVGElem sVGElem13 = SVGElem.f;
                iArr102[24] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                int[] iArr103 = a;
                SVGElem sVGElem14 = SVGElem.f;
                iArr103[28] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                int[] iArr104 = a;
                SVGElem sVGElem15 = SVGElem.f;
                iArr104[27] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                int[] iArr105 = a;
                SVGElem sVGElem16 = SVGElem.f;
                iArr105[22] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                int[] iArr106 = a;
                SVGElem sVGElem17 = SVGElem.f;
                iArr106[23] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                int[] iArr107 = a;
                SVGElem sVGElem18 = SVGElem.f;
                iArr107[11] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                int[] iArr108 = a;
                SVGElem sVGElem19 = SVGElem.f;
                iArr108[10] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                int[] iArr109 = a;
                SVGElem sVGElem20 = SVGElem.f;
                iArr109[17] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                int[] iArr110 = a;
                SVGElem sVGElem21 = SVGElem.f;
                iArr110[20] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                int[] iArr111 = a;
                SVGElem sVGElem22 = SVGElem.f;
                iArr111[26] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                int[] iArr112 = a;
                SVGElem sVGElem23 = SVGElem.f;
                iArr112[5] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                int[] iArr113 = a;
                SVGElem sVGElem24 = SVGElem.f;
                iArr113[3] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                int[] iArr114 = a;
                SVGElem sVGElem25 = SVGElem.f;
                iArr114[25] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                int[] iArr115 = a;
                SVGElem sVGElem26 = SVGElem.f;
                iArr115[14] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                int[] iArr116 = a;
                SVGElem sVGElem27 = SVGElem.f;
                iArr116[8] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                int[] iArr117 = a;
                SVGElem sVGElem28 = SVGElem.f;
                iArr117[30] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                int[] iArr118 = a;
                SVGElem sVGElem29 = SVGElem.f;
                iArr118[12] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                int[] iArr119 = a;
                SVGElem sVGElem30 = SVGElem.f;
                iArr119[21] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                int[] iArr120 = a;
                SVGElem sVGElem31 = SVGElem.f;
                iArr120[19] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AspectRatioKeywords {
        public static final HashMap a;

        static {
            HashMap map = new HashMap(10);
            a = map;
            map.put("none", PreserveAspectRatio.Alignment.f);
            map.put("xMinYMin", PreserveAspectRatio.Alignment.g);
            map.put("xMidYMin", PreserveAspectRatio.Alignment.h);
            map.put("xMaxYMin", PreserveAspectRatio.Alignment.i);
            map.put("xMinYMid", PreserveAspectRatio.Alignment.j);
            map.put("xMidYMid", PreserveAspectRatio.Alignment.k);
            map.put("xMaxYMid", PreserveAspectRatio.Alignment.l);
            map.put("xMinYMax", PreserveAspectRatio.Alignment.m);
            map.put("xMidYMax", PreserveAspectRatio.Alignment.n);
            map.put("xMaxYMax", PreserveAspectRatio.Alignment.o);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ColourKeywords {
        public static final HashMap a;

        static {
            HashMap map = new HashMap(47);
            a = map;
            wa.j(-984833, map, "aliceblue", -332841, "antiquewhite");
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            wa.j(-983041, map, "azure", -657956, "beige");
            wa.j(-6972, map, "bisque", -16777216, "black");
            wa.j(-5171, map, "blanchedalmond", -16776961, "blue");
            wa.j(-7722014, map, "blueviolet", -5952982, "brown");
            wa.j(-2180985, map, "burlywood", -10510688, "cadetblue");
            wa.j(-8388864, map, "chartreuse", -2987746, "chocolate");
            wa.j(-32944, map, "coral", -10185235, "cornflowerblue");
            wa.j(-1828, map, "cornsilk", -2354116, "crimson");
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            wa.j(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            wa.j(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
            wa.j(-29696, map, "darkorange", -6737204, "darkorchid");
            wa.j(-7667712, map, "darkred", -1468806, "darksalmon");
            wa.j(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            wa.j(-60269, map, "deeppink", -16728065, "deepskyblue");
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            wa.j(-1296, map, "floralwhite", -14513374, "forestgreen");
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            wa.j(-460545, map, "ghostwhite", -10496, "gold");
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            wa.j(-16744448, map, "green", -5374161, "greenyellow");
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            wa.j(-38476, map, "hotpink", -3318692, "indianred");
            wa.j(-11861886, map, "indigo", -16, "ivory");
            wa.j(-989556, map, "khaki", -1644806, "lavender");
            wa.j(-3851, map, "lavenderblush", -8586240, "lawngreen");
            wa.j(-1331, map, "lemonchiffon", -5383962, "lightblue");
            wa.j(-1015680, map, "lightcoral", -2031617, "lightcyan");
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            wa.j(-18751, map, "lightpink", -24454, "lightsalmon");
            wa.j(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            wa.j(-16711936, map, "lime", -13447886, "limegreen");
            map.put("linen", -331546);
            map.put("magenta", -65281);
            wa.j(-8388608, map, "maroon", -10039894, "mediumaquamarine");
            wa.j(-16777011, map, "mediumblue", -4565549, "mediumorchid");
            wa.j(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
            wa.j(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
            wa.j(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
            wa.j(-15132304, map, "midnightblue", -655366, "mintcream");
            wa.j(-6943, map, "mistyrose", -6987, "moccasin");
            wa.j(-8531, map, "navajowhite", -16777088, "navy");
            wa.j(-133658, map, "oldlace", -8355840, "olive");
            wa.j(-9728477, map, "olivedrab", -23296, "orange");
            wa.j(-47872, map, "orangered", -2461482, "orchid");
            wa.j(-1120086, map, "palegoldenrod", -6751336, "palegreen");
            wa.j(-5247250, map, "paleturquoise", -2396013, "palevioletred");
            wa.j(-4139, map, "papayawhip", -9543, "peachpuff");
            wa.j(-3308225, map, "peru", -16181, "pink");
            wa.j(-2252579, map, "plum", -5185306, "powderblue");
            wa.j(-8388480, map, "purple", -10079335, "rebeccapurple");
            wa.j(-65536, map, "red", -4419697, "rosybrown");
            wa.j(-12490271, map, "royalblue", -7650029, "saddlebrown");
            wa.j(-360334, map, "salmon", -744352, "sandybrown");
            wa.j(-13726889, map, "seagreen", -2578, "seashell");
            wa.j(-6270419, map, "sienna", -4144960, "silver");
            wa.j(-7876885, map, "skyblue", -9807155, "slateblue");
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            wa.j(-12156236, map, "steelblue", -2968436, "tan");
            wa.j(-16744320, map, "teal", -2572328, "thistle");
            wa.j(-40121, map, "tomato", -12525360, "turquoise");
            wa.j(-1146130, map, "violet", -663885, "wheat");
            wa.j(-1, map, "white", -657931, "whitesmoke");
            wa.j(-256, map, "yellow", -6632142, "yellowgreen");
            map.put("transparent", 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FontSizeKeywords {
        public static final HashMap a;

        static {
            HashMap map = new HashMap(9);
            a = map;
            SVG.Unit unit = SVG.Unit.i;
            map.put("xx-small", new SVG.Length(0.694f, unit));
            map.put("x-small", new SVG.Length(0.833f, unit));
            map.put("small", new SVG.Length(10.0f, unit));
            map.put("medium", new SVG.Length(12.0f, unit));
            map.put("large", new SVG.Length(14.4f, unit));
            map.put("x-large", new SVG.Length(17.3f, unit));
            map.put("xx-large", new SVG.Length(20.7f, unit));
            SVG.Unit unit2 = SVG.Unit.j;
            map.put("smaller", new SVG.Length(83.33f, unit2));
            map.put("larger", new SVG.Length(120.0f, unit2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FontWeightKeywords {
        public static final HashMap a;

        static {
            HashMap map = new HashMap(13);
            a = map;
            map.put("normal", 400);
            map.put("bold", 700);
            wa.j(1, map, "bolder", -1, "lighter");
            wa.j(100, map, "100", 200, "200");
            map.put("300", 300);
            map.put("400", 400);
            wa.j(500, map, "500", 600, "600");
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", 900);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SVGAttr {
        public static final SVGAttr f;
        public static final SVGAttr g;
        public static final SVGAttr h;
        public static final SVGAttr i;
        public static final HashMap j;
        public static final /* synthetic */ SVGAttr[] k;

        static {
            SVGAttr sVGAttr = new SVGAttr("CLASS", 0);
            f = sVGAttr;
            SVGAttr sVGAttr2 = new SVGAttr("clip", 1);
            SVGAttr sVGAttr3 = new SVGAttr("clip_path", 2);
            SVGAttr sVGAttr4 = new SVGAttr("clipPathUnits", 3);
            SVGAttr sVGAttr5 = new SVGAttr("clip_rule", 4);
            SVGAttr sVGAttr6 = new SVGAttr("color", 5);
            SVGAttr sVGAttr7 = new SVGAttr("cx", 6);
            SVGAttr sVGAttr8 = new SVGAttr("cy", 7);
            SVGAttr sVGAttr9 = new SVGAttr("direction", 8);
            SVGAttr sVGAttr10 = new SVGAttr("dx", 9);
            SVGAttr sVGAttr11 = new SVGAttr("dy", 10);
            SVGAttr sVGAttr12 = new SVGAttr("fx", 11);
            SVGAttr sVGAttr13 = new SVGAttr("fy", 12);
            SVGAttr sVGAttr14 = new SVGAttr("d", 13);
            SVGAttr sVGAttr15 = new SVGAttr(JsonConstants.KEY_DISPLAY, 14);
            SVGAttr sVGAttr16 = new SVGAttr("fill", 15);
            SVGAttr sVGAttr17 = new SVGAttr("fill_rule", 16);
            SVGAttr sVGAttr18 = new SVGAttr("fill_opacity", 17);
            SVGAttr sVGAttr19 = new SVGAttr("font", 18);
            SVGAttr sVGAttr20 = new SVGAttr("font_family", 19);
            SVGAttr sVGAttr21 = new SVGAttr("font_size", 20);
            SVGAttr sVGAttr22 = new SVGAttr("font_weight", 21);
            SVGAttr sVGAttr23 = new SVGAttr("font_style", 22);
            SVGAttr sVGAttr24 = new SVGAttr("gradientTransform", 23);
            SVGAttr sVGAttr25 = new SVGAttr("gradientUnits", 24);
            SVGAttr sVGAttr26 = new SVGAttr("height", 25);
            SVGAttr sVGAttr27 = new SVGAttr("href", 26);
            SVGAttr sVGAttr28 = new SVGAttr("image_rendering", 27);
            SVGAttr sVGAttr29 = new SVGAttr("marker", 28);
            SVGAttr sVGAttr30 = new SVGAttr("marker_start", 29);
            SVGAttr sVGAttr31 = new SVGAttr("marker_mid", 30);
            SVGAttr sVGAttr32 = new SVGAttr("marker_end", 31);
            SVGAttr sVGAttr33 = new SVGAttr("markerHeight", 32);
            SVGAttr sVGAttr34 = new SVGAttr("markerUnits", 33);
            SVGAttr sVGAttr35 = new SVGAttr("markerWidth", 34);
            SVGAttr sVGAttr36 = new SVGAttr("mask", 35);
            SVGAttr sVGAttr37 = new SVGAttr("maskContentUnits", 36);
            SVGAttr sVGAttr38 = new SVGAttr("maskUnits", 37);
            SVGAttr sVGAttr39 = new SVGAttr("media", 38);
            SVGAttr sVGAttr40 = new SVGAttr("offset", 39);
            SVGAttr sVGAttr41 = new SVGAttr("opacity", 40);
            SVGAttr sVGAttr42 = new SVGAttr("orient", 41);
            SVGAttr sVGAttr43 = new SVGAttr("overflow", 42);
            SVGAttr sVGAttr44 = new SVGAttr("pathLength", 43);
            SVGAttr sVGAttr45 = new SVGAttr("patternContentUnits", 44);
            SVGAttr sVGAttr46 = new SVGAttr("patternTransform", 45);
            SVGAttr sVGAttr47 = new SVGAttr("patternUnits", 46);
            SVGAttr sVGAttr48 = new SVGAttr("points", 47);
            g = sVGAttr48;
            SVGAttr sVGAttr49 = new SVGAttr("preserveAspectRatio", 48);
            SVGAttr sVGAttr50 = new SVGAttr("r", 49);
            SVGAttr sVGAttr51 = new SVGAttr("refX", 50);
            SVGAttr sVGAttr52 = new SVGAttr("refY", 51);
            SVGAttr sVGAttr53 = new SVGAttr("requiredFeatures", 52);
            SVGAttr sVGAttr54 = new SVGAttr("requiredExtensions", 53);
            SVGAttr sVGAttr55 = new SVGAttr("requiredFormats", 54);
            SVGAttr sVGAttr56 = new SVGAttr("requiredFonts", 55);
            SVGAttr sVGAttr57 = new SVGAttr("rx", 56);
            SVGAttr sVGAttr58 = new SVGAttr("ry", 57);
            SVGAttr sVGAttr59 = new SVGAttr("solid_color", 58);
            SVGAttr sVGAttr60 = new SVGAttr("solid_opacity", 59);
            SVGAttr sVGAttr61 = new SVGAttr("spreadMethod", 60);
            SVGAttr sVGAttr62 = new SVGAttr("startOffset", 61);
            SVGAttr sVGAttr63 = new SVGAttr("stop_color", 62);
            SVGAttr sVGAttr64 = new SVGAttr("stop_opacity", 63);
            SVGAttr sVGAttr65 = new SVGAttr("stroke", 64);
            SVGAttr sVGAttr66 = new SVGAttr("stroke_dasharray", 65);
            SVGAttr sVGAttr67 = new SVGAttr("stroke_dashoffset", 66);
            SVGAttr sVGAttr68 = new SVGAttr("stroke_linecap", 67);
            SVGAttr sVGAttr69 = new SVGAttr("stroke_linejoin", 68);
            SVGAttr sVGAttr70 = new SVGAttr("stroke_miterlimit", 69);
            SVGAttr sVGAttr71 = new SVGAttr("stroke_opacity", 70);
            SVGAttr sVGAttr72 = new SVGAttr("stroke_width", 71);
            SVGAttr sVGAttr73 = new SVGAttr("style", 72);
            SVGAttr sVGAttr74 = new SVGAttr("systemLanguage", 73);
            SVGAttr sVGAttr75 = new SVGAttr("text_anchor", 74);
            SVGAttr sVGAttr76 = new SVGAttr("text_decoration", 75);
            SVGAttr sVGAttr77 = new SVGAttr("transform", 76);
            h = sVGAttr77;
            SVGAttr sVGAttr78 = new SVGAttr("type", 77);
            SVGAttr sVGAttr79 = new SVGAttr("vector_effect", 78);
            SVGAttr sVGAttr80 = new SVGAttr("version", 79);
            SVGAttr sVGAttr81 = new SVGAttr("viewBox", 80);
            SVGAttr sVGAttr82 = new SVGAttr("width", 81);
            SVGAttr sVGAttr83 = new SVGAttr("x", 82);
            SVGAttr sVGAttr84 = new SVGAttr("y", 83);
            SVGAttr sVGAttr85 = new SVGAttr("x1", 84);
            SVGAttr sVGAttr86 = new SVGAttr("y1", 85);
            SVGAttr sVGAttr87 = new SVGAttr("x2", 86);
            SVGAttr sVGAttr88 = new SVGAttr("y2", 87);
            SVGAttr sVGAttr89 = new SVGAttr("viewport_fill", 88);
            SVGAttr sVGAttr90 = new SVGAttr("viewport_fill_opacity", 89);
            SVGAttr sVGAttr91 = new SVGAttr("visibility", 90);
            SVGAttr sVGAttr92 = new SVGAttr("UNSUPPORTED", 91);
            i = sVGAttr92;
            k = new SVGAttr[]{sVGAttr, sVGAttr2, sVGAttr3, sVGAttr4, sVGAttr5, sVGAttr6, sVGAttr7, sVGAttr8, sVGAttr9, sVGAttr10, sVGAttr11, sVGAttr12, sVGAttr13, sVGAttr14, sVGAttr15, sVGAttr16, sVGAttr17, sVGAttr18, sVGAttr19, sVGAttr20, sVGAttr21, sVGAttr22, sVGAttr23, sVGAttr24, sVGAttr25, sVGAttr26, sVGAttr27, sVGAttr28, sVGAttr29, sVGAttr30, sVGAttr31, sVGAttr32, sVGAttr33, sVGAttr34, sVGAttr35, sVGAttr36, sVGAttr37, sVGAttr38, sVGAttr39, sVGAttr40, sVGAttr41, sVGAttr42, sVGAttr43, sVGAttr44, sVGAttr45, sVGAttr46, sVGAttr47, sVGAttr48, sVGAttr49, sVGAttr50, sVGAttr51, sVGAttr52, sVGAttr53, sVGAttr54, sVGAttr55, sVGAttr56, sVGAttr57, sVGAttr58, sVGAttr59, sVGAttr60, sVGAttr61, sVGAttr62, sVGAttr63, sVGAttr64, sVGAttr65, sVGAttr66, sVGAttr67, sVGAttr68, sVGAttr69, sVGAttr70, sVGAttr71, sVGAttr72, sVGAttr73, sVGAttr74, sVGAttr75, sVGAttr76, sVGAttr77, sVGAttr78, sVGAttr79, sVGAttr80, sVGAttr81, sVGAttr82, sVGAttr83, sVGAttr84, sVGAttr85, sVGAttr86, sVGAttr87, sVGAttr88, sVGAttr89, sVGAttr90, sVGAttr91, sVGAttr92};
            j = new HashMap();
            for (SVGAttr sVGAttr93 : values()) {
                if (sVGAttr93 == f) {
                    j.put("class", sVGAttr93);
                } else if (sVGAttr93 != i) {
                    j.put(sVGAttr93.name().replace('_', '-'), sVGAttr93);
                }
            }
        }

        public static SVGAttr a(String str) {
            SVGAttr sVGAttr = (SVGAttr) j.get(str);
            return sVGAttr != null ? sVGAttr : i;
        }

        public static SVGAttr valueOf(String str) {
            return (SVGAttr) Enum.valueOf(SVGAttr.class, str);
        }

        public static SVGAttr[] values() {
            return (SVGAttr[]) k.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SVGElem {
        public static final SVGElem f;
        public static final SVGElem g;
        public static final SVGElem h;
        public static final SVGElem i;
        public static final HashMap j;
        public static final /* synthetic */ SVGElem[] k;

        /* JADX INFO: Fake field, exist only in values array */
        SVGElem EF1;

        static {
            SVGElem sVGElem = new SVGElem("svg", 0);
            SVGElem sVGElem2 = new SVGElem("a", 1);
            SVGElem sVGElem3 = new SVGElem("circle", 2);
            SVGElem sVGElem4 = new SVGElem("clipPath", 3);
            SVGElem sVGElem5 = new SVGElem("defs", 4);
            SVGElem sVGElem6 = new SVGElem("desc", 5);
            f = sVGElem6;
            SVGElem sVGElem7 = new SVGElem("ellipse", 6);
            SVGElem sVGElem8 = new SVGElem("g", 7);
            SVGElem sVGElem9 = new SVGElem("image", 8);
            SVGElem sVGElem10 = new SVGElem("line", 9);
            SVGElem sVGElem11 = new SVGElem("linearGradient", 10);
            SVGElem sVGElem12 = new SVGElem("marker", 11);
            SVGElem sVGElem13 = new SVGElem("mask", 12);
            SVGElem sVGElem14 = new SVGElem("path", 13);
            SVGElem sVGElem15 = new SVGElem("pattern", 14);
            SVGElem sVGElem16 = new SVGElem("polygon", 15);
            SVGElem sVGElem17 = new SVGElem("polyline", 16);
            SVGElem sVGElem18 = new SVGElem("radialGradient", 17);
            SVGElem sVGElem19 = new SVGElem("rect", 18);
            SVGElem sVGElem20 = new SVGElem("solidColor", 19);
            SVGElem sVGElem21 = new SVGElem("stop", 20);
            SVGElem sVGElem22 = new SVGElem("style", 21);
            SVGElem sVGElem23 = new SVGElem("SWITCH", 22);
            g = sVGElem23;
            SVGElem sVGElem24 = new SVGElem("symbol", 23);
            SVGElem sVGElem25 = new SVGElem("text", 24);
            SVGElem sVGElem26 = new SVGElem("textPath", 25);
            SVGElem sVGElem27 = new SVGElem("title", 26);
            h = sVGElem27;
            SVGElem sVGElem28 = new SVGElem("tref", 27);
            SVGElem sVGElem29 = new SVGElem("tspan", 28);
            SVGElem sVGElem30 = new SVGElem("use", 29);
            SVGElem sVGElem31 = new SVGElem("view", 30);
            SVGElem sVGElem32 = new SVGElem("UNSUPPORTED", 31);
            i = sVGElem32;
            k = new SVGElem[]{sVGElem, sVGElem2, sVGElem3, sVGElem4, sVGElem5, sVGElem6, sVGElem7, sVGElem8, sVGElem9, sVGElem10, sVGElem11, sVGElem12, sVGElem13, sVGElem14, sVGElem15, sVGElem16, sVGElem17, sVGElem18, sVGElem19, sVGElem20, sVGElem21, sVGElem22, sVGElem23, sVGElem24, sVGElem25, sVGElem26, sVGElem27, sVGElem28, sVGElem29, sVGElem30, sVGElem31, sVGElem32};
            j = new HashMap();
            for (SVGElem sVGElem33 : values()) {
                if (sVGElem33 == g) {
                    j.put("switch", sVGElem33);
                } else if (sVGElem33 != i) {
                    j.put(sVGElem33.name(), sVGElem33);
                }
            }
        }

        public static SVGElem valueOf(String str) {
            return (SVGElem) Enum.valueOf(SVGElem.class, str);
        }

        public static SVGElem[] values() {
            return (SVGElem[]) k.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class TextScanner {
        public final String a;
        public final int c;
        public int b = 0;
        public final NumberParser d = new NumberParser();

        public TextScanner(String str) {
            this.c = 0;
            String strTrim = str.trim();
            this.a = strTrim;
            this.c = strTrim.length();
        }

        public static boolean g(int i) {
            return i == 32 || i == 10 || i == 13 || i == 9;
        }

        public final int a() {
            int i = this.b;
            int i2 = this.c;
            if (i == i2) {
                return -1;
            }
            int i3 = i + 1;
            this.b = i3;
            if (i3 < i2) {
                return this.a.charAt(i3);
            }
            return -1;
        }

        public final Boolean b(Object obj) {
            if (obj == null) {
                return null;
            }
            p();
            int i = this.b;
            if (i == this.c) {
                return null;
            }
            char cCharAt = this.a.charAt(i);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        public final float c(float f) {
            if (Float.isNaN(f)) {
                return Float.NaN;
            }
            p();
            return i();
        }

        public final boolean d(char c) {
            int i = this.b;
            boolean z = i < this.c && this.a.charAt(i) == c;
            if (z) {
                this.b++;
            }
            return z;
        }

        public final boolean e(String str) {
            int length = str.length();
            int i = this.b;
            boolean z = i <= this.c - length && this.a.substring(i, i + length).equals(str);
            if (z) {
                this.b += length;
            }
            return z;
        }

        public final boolean f() {
            return this.b == this.c;
        }

        public final Integer h() {
            int i = this.b;
            if (i == this.c) {
                return null;
            }
            this.b = i + 1;
            return Integer.valueOf(this.a.charAt(i));
        }

        public final float i() {
            int i = this.b;
            int i2 = this.c;
            NumberParser numberParser = this.d;
            float fA = numberParser.a(this.a, i, i2);
            if (!Float.isNaN(fA)) {
                this.b = numberParser.a;
            }
            return fA;
        }

        public final SVG.Length j() {
            float fI = i();
            if (Float.isNaN(fI)) {
                return null;
            }
            SVG.Unit unitN = n();
            return unitN == null ? new SVG.Length(fI, SVG.Unit.f) : new SVG.Length(fI, unitN);
        }

        public final String k() {
            if (f()) {
                return null;
            }
            int i = this.b;
            String str = this.a;
            char cCharAt = str.charAt(i);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iA = a();
            while (iA != -1 && iA != cCharAt) {
                iA = a();
            }
            if (iA == -1) {
                this.b = i;
                return null;
            }
            int i2 = this.b;
            this.b = i2 + 1;
            return str.substring(i + 1, i2);
        }

        public final String l() {
            return m(' ', false);
        }

        public final String m(char c, boolean z) {
            if (f()) {
                return null;
            }
            int i = this.b;
            String str = this.a;
            char cCharAt = str.charAt(i);
            if ((!z && g(cCharAt)) || cCharAt == c) {
                return null;
            }
            int i2 = this.b;
            int iA = a();
            while (iA != -1 && iA != c && (z || !g(iA))) {
                iA = a();
            }
            return str.substring(i2, this.b);
        }

        public final SVG.Unit n() {
            if (f()) {
                return null;
            }
            int i = this.b;
            String str = this.a;
            char cCharAt = str.charAt(i);
            int i2 = this.b;
            if (cCharAt == '%') {
                this.b = i2 + 1;
                return SVG.Unit.j;
            }
            if (i2 > this.c - 2) {
                return null;
            }
            try {
                SVG.Unit unitValueOf = SVG.Unit.valueOf(str.substring(i2, i2 + 2).toLowerCase(Locale.US));
                this.b += 2;
                return unitValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final float o() {
            p();
            int i = this.b;
            int i2 = this.c;
            NumberParser numberParser = this.d;
            float fA = numberParser.a(this.a, i, i2);
            if (!Float.isNaN(fA)) {
                this.b = numberParser.a;
            }
            return fA;
        }

        public final boolean p() {
            q();
            int i = this.b;
            if (i == this.c || this.a.charAt(i) != ',') {
                return false;
            }
            this.b++;
            q();
            return true;
        }

        public final void q() {
            while (true) {
                int i = this.b;
                if (i >= this.c || !g(this.a.charAt(i))) {
                    return;
                } else {
                    this.b++;
                }
            }
        }
    }

    public static Matrix A(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        TextScanner textScanner = new TextScanner(str);
        textScanner.q();
        while (!textScanner.f()) {
            String strSubstring = null;
            if (!textScanner.f()) {
                int i = textScanner.b;
                String str2 = textScanner.a;
                int iCharAt = str2.charAt(i);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = textScanner.a();
                    }
                }
                int i2 = textScanner.b;
                while (TextScanner.g(iCharAt)) {
                    iCharAt = textScanner.a();
                }
                if (iCharAt == 40) {
                    textScanner.b++;
                    strSubstring = str2.substring(i, i2);
                } else {
                    textScanner.b = i;
                }
            }
            if (strSubstring == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    textScanner.q();
                    float fI = textScanner.i();
                    textScanner.p();
                    float fI2 = textScanner.i();
                    textScanner.p();
                    float fI3 = textScanner.i();
                    textScanner.p();
                    float fI4 = textScanner.i();
                    textScanner.p();
                    float fI5 = textScanner.i();
                    textScanner.p();
                    float fI6 = textScanner.i();
                    textScanner.q();
                    if (Float.isNaN(fI6) || !textScanner.d(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fI, fI3, fI5, fI2, fI4, fI6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    textScanner.q();
                    float fI7 = textScanner.i();
                    float fO = textScanner.o();
                    float fO2 = textScanner.o();
                    textScanner.q();
                    if (Float.isNaN(fI7) || !textScanner.d(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fO)) {
                        matrix.preRotate(fI7);
                    } else {
                        if (Float.isNaN(fO2)) {
                            throw new SVGParseException("Invalid transform list: ".concat(str));
                        }
                        matrix.preRotate(fI7, fO, fO2);
                    }
                    break;
                    break;
                case "scale":
                    textScanner.q();
                    float fI8 = textScanner.i();
                    float fO3 = textScanner.o();
                    textScanner.q();
                    if (Float.isNaN(fI8) || !textScanner.d(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fO3)) {
                        matrix.preScale(fI8, fO3);
                    } else {
                        matrix.preScale(fI8, fI8);
                    }
                    break;
                    break;
                case "skewX":
                    textScanner.q();
                    float fI9 = textScanner.i();
                    textScanner.q();
                    if (Float.isNaN(fI9) || !textScanner.d(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fI9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    textScanner.q();
                    float fI10 = textScanner.i();
                    textScanner.q();
                    if (Float.isNaN(fI10) || !textScanner.d(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fI10)));
                    break;
                    break;
                case "translate":
                    textScanner.q();
                    float fI11 = textScanner.i();
                    float fO4 = textScanner.o();
                    textScanner.q();
                    if (Float.isNaN(fI11) || !textScanner.d(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fO4)) {
                        matrix.preTranslate(fI11, fO4);
                    } else {
                        matrix.preTranslate(fI11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException(l.k("Invalid transform list fn: ", strSubstring, ")"));
            }
            if (textScanner.f()) {
                return matrix;
            }
            textScanner.p();
        }
        return matrix;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:150:0x0283  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:235:0x0396  */
    /* JADX WARN: Code duplicated, block: B:310:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:344:0x050b  */
    /* JADX WARN: Code duplicated, block: B:389:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:444:0x0674  */
    public static void D(SVG.Style style, String str, String str2) {
        SVG.CSSClipRect cSSClipRect;
        Boolean bool;
        SVG.Style.TextAnchor textAnchor;
        SVG.Style.TextDecoration textDecoration;
        String strM;
        SVG.Length lengthT;
        String strSubstring;
        SVG.Length lengthT2;
        SVG.Style.FontStyle fontStyle;
        SVG.Style.RenderQuality renderQuality;
        SVG.Length lengthJ;
        SVG.Length[] lengthArr;
        SVG.Style.LineCap lineCap;
        SVG.Style.LineJoin lineJoin;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int iOrdinal = SVGAttr.a(str).ordinal();
        if (iOrdinal == 1) {
            if (!"auto".equals(str2) && str2.startsWith("rect(")) {
                TextScanner textScanner = new TextScanner(str2.substring(5));
                textScanner.q();
                SVG.Length lengthV = v(textScanner);
                textScanner.p();
                SVG.Length lengthV2 = v(textScanner);
                textScanner.p();
                SVG.Length lengthV3 = v(textScanner);
                textScanner.p();
                SVG.Length lengthV4 = v(textScanner);
                textScanner.q();
                if (textScanner.d(')') || textScanner.f()) {
                    cSSClipRect = new SVG.CSSClipRect();
                    cSSClipRect.a = lengthV;
                    cSSClipRect.b = lengthV2;
                    cSSClipRect.c = lengthV3;
                    cSSClipRect.d = lengthV4;
                } else {
                    cSSClipRect = null;
                }
            } else {
                cSSClipRect = null;
            }
            style.B = cSSClipRect;
            if (cSSClipRect != null) {
                style.f |= 1048576;
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            style.J = s(str2);
            style.f |= 268435456;
            return;
        }
        SVG.Style.FillRule fillRule = SVG.Style.FillRule.g;
        SVG.Style.FillRule fillRule2 = SVG.Style.FillRule.f;
        if (iOrdinal == 4) {
            style.K = "nonzero".equals(str2) ? fillRule2 : "evenodd".equals(str2) ? fillRule : null;
            style.f |= 536870912;
        }
        try {
            if (iOrdinal == 5) {
                style.s = o(str2);
                style.f |= 4096;
                return;
            }
            if (iOrdinal == 8) {
                SVG.Style.TextDirection textDirection = str2.equals("ltr") ? SVG.Style.TextDirection.f : !str2.equals("rtl") ? null : SVG.Style.TextDirection.g;
                style.y = textDirection;
                if (textDirection != null) {
                    style.f |= 68719476736L;
                    return;
                }
                return;
            }
            if (iOrdinal == 35) {
                style.L = s(str2);
                style.f |= 1073741824;
                return;
            }
            if (iOrdinal == 40) {
                style.r = w(str2);
                style.f |= 2048;
                return;
            }
            if (iOrdinal == 42) {
                switch (str2) {
                    case "hidden":
                    case "scroll":
                        bool = Boolean.FALSE;
                        break;
                    case "auto":
                    case "visible":
                        bool = Boolean.TRUE;
                        break;
                    default:
                        bool = null;
                        break;
                }
                style.A = bool;
                if (bool != null) {
                    style.f |= 524288;
                    return;
                }
                return;
            }
            if (iOrdinal == 78) {
                SVG.Style.VectorEffect vectorEffect = str2.equals("none") ? SVG.Style.VectorEffect.f : !str2.equals("non-scaling-stroke") ? null : SVG.Style.VectorEffect.g;
                style.Q = vectorEffect;
                if (vectorEffect != null) {
                    style.f |= 34359738368L;
                    return;
                }
                return;
            }
            SVG.CurrentColor currentColor = SVG.CurrentColor.f;
            if (iOrdinal == 58) {
                if (str2.equals("currentColor")) {
                    style.M = currentColor;
                } else {
                    try {
                        style.M = o(str2);
                    } catch (SVGParseException e) {
                        Log.w("SVGParser", e.getMessage());
                        return;
                    }
                }
                style.f |= 2147483648L;
                return;
            }
            if (iOrdinal == 59) {
                style.N = w(str2);
                style.f |= 4294967296L;
                return;
            }
            if (iOrdinal == 74) {
                switch (str2) {
                    case "middle":
                        textAnchor = SVG.Style.TextAnchor.g;
                        break;
                    case "end":
                        textAnchor = SVG.Style.TextAnchor.h;
                        break;
                    case "start":
                        textAnchor = SVG.Style.TextAnchor.f;
                        break;
                    default:
                        textAnchor = null;
                        break;
                }
                style.z = textAnchor;
                if (textAnchor != null) {
                    style.f |= 262144;
                    return;
                }
                return;
            }
            if (iOrdinal == 75) {
                switch (str2) {
                    case "line-through":
                        textDecoration = SVG.Style.TextDecoration.i;
                        break;
                    case "underline":
                        textDecoration = SVG.Style.TextDecoration.g;
                        break;
                    case "none":
                        textDecoration = SVG.Style.TextDecoration.f;
                        break;
                    case "blink":
                        textDecoration = SVG.Style.TextDecoration.j;
                        break;
                    case "overline":
                        textDecoration = SVG.Style.TextDecoration.h;
                        break;
                    default:
                        textDecoration = null;
                        break;
                }
                style.x = textDecoration;
                if (textDecoration != null) {
                    style.f |= 131072;
                    return;
                }
                return;
            }
            SVG.Style.FontStyle fontStyle2 = SVG.Style.FontStyle.h;
            SVG.Style.FontStyle fontStyle3 = SVG.Style.FontStyle.g;
            SVG.Style.FontStyle fontStyle4 = SVG.Style.FontStyle.f;
            switch (iOrdinal) {
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains("|" + str2 + '|')) {
                            style.F = Boolean.valueOf(!str2.equals("none"));
                            style.f |= 16777216;
                            break;
                        }
                    }
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    SVG.SvgPaint svgPaintX = x(str2);
                    style.g = svgPaintX;
                    if (svgPaintX != null) {
                        style.f |= 1;
                    }
                    break;
                case 16:
                    SVG.Style.FillRule fillRule3 = "nonzero".equals(str2) ? fillRule2 : "evenodd".equals(str2) ? fillRule : null;
                    style.h = fillRule3;
                    if (fillRule3 != null) {
                        style.f |= 2;
                    }
                    break;
                case 17:
                    Float fW = w(str2);
                    style.i = fW;
                    if (fW != null) {
                        style.f |= 4;
                    }
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains("|" + str2 + '|')) {
                        TextScanner textScanner2 = new TextScanner(str2);
                        Integer num = null;
                        SVG.Style.FontStyle fontStyle5 = null;
                        String str3 = null;
                        while (true) {
                            strM = textScanner2.m('/', false);
                            textScanner2.q();
                            if (strM == null) {
                                break;
                            } else if (num == null || fontStyle5 == null) {
                                if (!strM.equals("normal") && (num != null || (num = (Integer) FontWeightKeywords.a.get(strM)) == null)) {
                                    if (fontStyle5 == null) {
                                        switch (strM) {
                                            case "oblique":
                                                fontStyle5 = fontStyle2;
                                                break;
                                            case "italic":
                                                fontStyle5 = fontStyle3;
                                                break;
                                            case "normal":
                                                fontStyle5 = fontStyle4;
                                                break;
                                            default:
                                                fontStyle5 = null;
                                                break;
                                        }
                                        if (fontStyle5 != null) {
                                            continue;
                                        }
                                    }
                                    if (str3 == null && strM.equals("small-caps")) {
                                        str3 = strM;
                                    }
                                }
                            }
                        }
                        try {
                            lengthT = (SVG.Length) FontSizeKeywords.a.get(strM);
                            if (lengthT == null) {
                                lengthT = t(strM);
                            }
                        } catch (SVGParseException unused) {
                            lengthT = null;
                        }
                        if (textScanner2.d('/')) {
                            textScanner2.q();
                            String strL = textScanner2.l();
                            if (strL != null) {
                                t(strL);
                            }
                            textScanner2.q();
                        }
                        if (textScanner2.f()) {
                            strSubstring = null;
                        } else {
                            int i = textScanner2.b;
                            textScanner2.b = textScanner2.c;
                            strSubstring = textScanner2.a.substring(i);
                        }
                        style.t = r(strSubstring);
                        style.u = lengthT;
                        style.v = Integer.valueOf(num == null ? 400 : num.intValue());
                        if (fontStyle5 == null) {
                            fontStyle5 = fontStyle4;
                        }
                        style.w = fontStyle5;
                        style.f |= 122880;
                        break;
                    }
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    ArrayList arrayListR = r(str2);
                    style.t = arrayListR;
                    if (arrayListR != null) {
                        style.f |= 8192;
                    }
                    break;
                case 20:
                    try {
                        SVG.Length length = (SVG.Length) FontSizeKeywords.a.get(str2);
                        lengthT2 = length == null ? t(str2) : length;
                    } catch (SVGParseException unused2) {
                        lengthT2 = null;
                    }
                    style.u = lengthT2;
                    if (lengthT2 != null) {
                        style.f |= 16384;
                    }
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    Integer num2 = (Integer) FontWeightKeywords.a.get(str2);
                    style.v = num2;
                    if (num2 != null) {
                        style.f |= 32768;
                    }
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    switch (str2) {
                        case "oblique":
                            fontStyle = fontStyle2;
                            break;
                        case "italic":
                            fontStyle = fontStyle3;
                            break;
                        case "normal":
                            fontStyle = fontStyle4;
                            break;
                        default:
                            fontStyle = null;
                            break;
                    }
                    style.w = fontStyle;
                    if (fontStyle != null) {
                        style.f |= 65536;
                    }
                    break;
                default:
                    switch (iOrdinal) {
                        case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                            switch (str2) {
                                case "optimizeQuality":
                                    renderQuality = SVG.Style.RenderQuality.g;
                                    break;
                                case "auto":
                                    renderQuality = SVG.Style.RenderQuality.f;
                                    break;
                                case "optimizeSpeed":
                                    renderQuality = SVG.Style.RenderQuality.h;
                                    break;
                                default:
                                    renderQuality = null;
                                    break;
                            }
                            style.R = renderQuality;
                            if (renderQuality != null) {
                                style.f |= 137438953472L;
                            }
                            break;
                        case 28:
                            String strS = s(str2);
                            style.C = strS;
                            style.D = strS;
                            style.E = strS;
                            style.f |= 14680064;
                            break;
                        case 29:
                            style.C = s(str2);
                            style.f |= 2097152;
                            break;
                        case 30:
                            style.D = s(str2);
                            style.f |= 4194304;
                            break;
                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                            style.E = s(str2);
                            style.f |= 8388608;
                            break;
                        default:
                            switch (iOrdinal) {
                                case 62:
                                    if (str2.equals("currentColor")) {
                                        style.H = currentColor;
                                    } else {
                                        try {
                                            style.H = o(str2);
                                        } catch (SVGParseException e2) {
                                            Log.w("SVGParser", e2.getMessage());
                                            return;
                                        }
                                    }
                                    style.f |= 67108864;
                                    break;
                                case 63:
                                    style.I = w(str2);
                                    style.f |= 134217728;
                                    break;
                                case 64:
                                    SVG.SvgPaint svgPaintX2 = x(str2);
                                    style.j = svgPaintX2;
                                    if (svgPaintX2 != null) {
                                        style.f |= 8;
                                    }
                                    break;
                                case 65:
                                    if (!"none".equals(str2)) {
                                        TextScanner textScanner3 = new TextScanner(str2);
                                        textScanner3.q();
                                        if (textScanner3.f() || (lengthJ = textScanner3.j()) == null || lengthJ.h()) {
                                            lengthArr = null;
                                        } else {
                                            float f = lengthJ.f;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(lengthJ);
                                            while (true) {
                                                if (!textScanner3.f()) {
                                                    textScanner3.p();
                                                    SVG.Length lengthJ2 = textScanner3.j();
                                                    if (lengthJ2 != null && !lengthJ2.h()) {
                                                        arrayList.add(lengthJ2);
                                                        f += lengthJ2.f;
                                                    }
                                                } else if (f != 0.0f) {
                                                    lengthArr = (SVG.Length[]) arrayList.toArray(new SVG.Length[arrayList.size()]);
                                                }
                                                lengthArr = null;
                                            }
                                        }
                                        style.p = lengthArr;
                                        if (lengthArr != null) {
                                            style.f |= 512;
                                        }
                                    } else {
                                        style.p = null;
                                        style.f |= 512;
                                    }
                                    break;
                                case 66:
                                    style.q = t(str2);
                                    style.f |= 1024;
                                    break;
                                case 67:
                                    if ("butt".equals(str2)) {
                                        lineCap = SVG.Style.LineCap.f;
                                    } else if ("round".equals(str2)) {
                                        lineCap = SVG.Style.LineCap.g;
                                    } else {
                                        lineCap = "square".equals(str2) ? SVG.Style.LineCap.h : null;
                                    }
                                    style.m = lineCap;
                                    if (lineCap != null) {
                                        style.f |= 64;
                                    }
                                    break;
                                case 68:
                                    if ("miter".equals(str2)) {
                                        lineJoin = SVG.Style.LineJoin.f;
                                    } else if ("round".equals(str2)) {
                                        lineJoin = SVG.Style.LineJoin.g;
                                    } else {
                                        lineJoin = "bevel".equals(str2) ? SVG.Style.LineJoin.h : null;
                                    }
                                    style.n = lineJoin;
                                    if (lineJoin != null) {
                                        style.f |= 128;
                                    }
                                    break;
                                case 69:
                                    style.o = Float.valueOf(q(str2));
                                    style.f |= 256;
                                    break;
                                case 70:
                                    Float fW2 = w(str2);
                                    style.k = fW2;
                                    if (fW2 != null) {
                                        style.f |= 16;
                                    }
                                    break;
                                case 71:
                                    style.l = t(str2);
                                    style.f |= 32;
                                    break;
                                default:
                                    switch (iOrdinal) {
                                        case 88:
                                            if (str2.equals("currentColor")) {
                                                style.O = currentColor;
                                            } else {
                                                try {
                                                    style.O = o(str2);
                                                } catch (SVGParseException e3) {
                                                    Log.w("SVGParser", e3.getMessage());
                                                    return;
                                                }
                                            }
                                            style.f |= 8589934592L;
                                            break;
                                        case 89:
                                            style.P = w(str2);
                                            style.f |= 17179869184L;
                                            break;
                                        case 90:
                                            if (str2.indexOf(124) < 0) {
                                                if ("|visible|hidden|collapse|".contains("|" + str2 + '|')) {
                                                    style.G = Boolean.valueOf(str2.equals("visible"));
                                                    style.f |= 33554432;
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (SVGParseException unused3) {
        }
    }

    public static int b(float f) {
        if (f < 0.0f) {
            return 0;
        }
        if (f > 255.0f) {
            return 255;
        }
        return Math.round(f);
    }

    public static int d(float f, float f2, float f3) {
        float f4 = 0.0f;
        float f5 = f % 360.0f;
        if (f < 0.0f) {
            f5 += 360.0f;
        }
        float f6 = f5 / 60.0f;
        float f7 = f2 / 100.0f;
        float f8 = f3 / 100.0f;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        } else if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        if (f8 >= 0.0f) {
            f4 = f8 > 1.0f ? 1.0f : f8;
        }
        float f9 = f4 <= 0.5f ? (f7 + 1.0f) * f4 : (f4 + f7) - (f7 * f4);
        float f10 = (f4 * 2.0f) - f9;
        return b(e(f10, f9, f6 - 2.0f) * 256.0f) | (b(e(f10, f9, f6 + 2.0f) * 256.0f) << 16) | (b(e(f10, f9, f6) * 256.0f) << 8);
    }

    public static float e(float f, float f2, float f3) {
        if (f3 < 0.0f) {
            f3 += 6.0f;
        }
        if (f3 >= 6.0f) {
            f3 -= 6.0f;
        }
        if (f3 < 1.0f) {
            return e3.a(f2, f, f3, f);
        }
        if (f3 < 3.0f) {
            return f2;
        }
        return f3 < 4.0f ? e3.a(4.0f, f3, f2 - f, f) : f;
    }

    public static void g(SVG.SvgConditional svgConditional, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = SVGAttr.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal != 73) {
                switch (iOrdinal) {
                    case 52:
                        TextScanner textScanner = new TextScanner(strTrim);
                        HashSet hashSet = new HashSet();
                        while (!textScanner.f()) {
                            String strL = textScanner.l();
                            if (strL.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                                hashSet.add(strL.substring(35));
                            } else {
                                hashSet.add("UNSUPPORTED");
                            }
                            textScanner.q();
                        }
                        svgConditional.f(hashSet);
                        break;
                    case 53:
                        svgConditional.i(strTrim);
                        break;
                    case 54:
                        TextScanner textScanner2 = new TextScanner(strTrim);
                        HashSet hashSet2 = new HashSet();
                        while (!textScanner2.f()) {
                            hashSet2.add(textScanner2.l());
                            textScanner2.q();
                        }
                        svgConditional.j(hashSet2);
                        break;
                    case 55:
                        ArrayList arrayListR = r(strTrim);
                        svgConditional.h(arrayListR != null ? new HashSet(arrayListR) : new HashSet(0));
                        break;
                }
            } else {
                TextScanner textScanner3 = new TextScanner(strTrim);
                HashSet hashSet3 = new HashSet();
                while (!textScanner3.f()) {
                    String strL2 = textScanner3.l();
                    int iIndexOf = strL2.indexOf(45);
                    if (iIndexOf != -1) {
                        strL2 = strL2.substring(0, iIndexOf);
                    }
                    hashSet3.add(new Locale(strL2, "", "").getLanguage());
                    textScanner3.q();
                }
                svgConditional.k(hashSet3);
            }
        }
    }

    public static void h(SVG.SvgElementBase svgElementBase, Attributes attributes) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String qName = attributes.getQName(i);
            if (qName.equals("id") || qName.equals("xml:id")) {
                svgElementBase.c = attributes.getValue(i).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i).trim();
                if ("default".equals(strTrim)) {
                    svgElementBase.d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SVGParseException(l.j("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    svgElementBase.d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public static void i(SVG.GradientElement gradientElement, Attributes attributes) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = SVGAttr.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 23) {
                gradientElement.j = A(strTrim);
            } else if (iOrdinal != 24) {
                if (iOrdinal != 26) {
                    if (iOrdinal != 60) {
                        continue;
                    } else {
                        try {
                            gradientElement.k = SVG.GradientSpread.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SVGParseException(l.k("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                    }
                } else if ("".equals(attributes.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                    gradientElement.l = strTrim;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                gradientElement.i = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    yb.k("Invalid value for attribute gradientUnits");
                    return;
                }
                gradientElement.i = Boolean.TRUE;
            }
        }
    }

    public static void j(SVG.PolyLine polyLine, Attributes attributes, String str) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (SVGAttr.a(attributes.getLocalName(i)) == SVGAttr.g) {
                TextScanner textScanner = new TextScanner(attributes.getValue(i));
                ArrayList arrayList = new ArrayList();
                textScanner.q();
                while (!textScanner.f()) {
                    float fI = textScanner.i();
                    if (Float.isNaN(fI)) {
                        throw new SVGParseException(l.k("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    textScanner.p();
                    float fI2 = textScanner.i();
                    if (Float.isNaN(fI2)) {
                        throw new SVGParseException(l.k("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    textScanner.p();
                    arrayList.add(Float.valueOf(fI));
                    arrayList.add(Float.valueOf(fI2));
                }
                polyLine.o = new float[arrayList.size()];
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    polyLine.o[i2] = ((Float) obj).floatValue();
                    i2++;
                }
            }
        }
    }

    public static void k(SVG.SvgElementBase svgElementBase, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            if (strTrim.length() != 0) {
                int iOrdinal = SVGAttr.a(attributes.getLocalName(i)).ordinal();
                if (iOrdinal == 0) {
                    CSSParser.CSSTextScanner cSSTextScanner = new CSSParser.CSSTextScanner(strTrim);
                    ArrayList arrayList = null;
                    while (!cSSTextScanner.f()) {
                        String strL = cSSTextScanner.l();
                        if (strL != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strL);
                            cSSTextScanner.q();
                        }
                    }
                    svgElementBase.g = arrayList;
                } else if (iOrdinal != 72) {
                    if (svgElementBase.e == null) {
                        svgElementBase.e = new SVG.Style();
                    }
                    D(svgElementBase.e, attributes.getLocalName(i), attributes.getValue(i).trim());
                } else {
                    TextScanner textScanner = new TextScanner(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strM = textScanner.m(':', false);
                        textScanner.q();
                        if (!textScanner.d(':')) {
                            break;
                        }
                        textScanner.q();
                        String strM2 = textScanner.m(';', true);
                        if (strM2 == null) {
                            break;
                        }
                        textScanner.q();
                        if (textScanner.f() || textScanner.d(';')) {
                            if (svgElementBase.f == null) {
                                svgElementBase.f = new SVG.Style();
                            }
                            D(svgElementBase.f, strM, strM2);
                            textScanner.q();
                        }
                    }
                }
            }
        }
    }

    public static void l(SVG.TextPositionedContainer textPositionedContainer, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = SVGAttr.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 9) {
                textPositionedContainer.p = u(strTrim);
            } else if (iOrdinal == 10) {
                textPositionedContainer.q = u(strTrim);
            } else if (iOrdinal == 82) {
                textPositionedContainer.n = u(strTrim);
            } else if (iOrdinal == 83) {
                textPositionedContainer.o = u(strTrim);
            }
        }
    }

    public static void m(SVG.HasTransform hasTransform, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (SVGAttr.a(attributes.getLocalName(i)) == SVGAttr.h) {
                hasTransform.l(A(attributes.getValue(i)));
            }
        }
    }

    public static void n(SVG.SvgViewBoxContainer svgViewBoxContainer, Attributes attributes) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = SVGAttr.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 48) {
                y(svgViewBoxContainer, strTrim);
            } else if (iOrdinal != 80) {
                continue;
            } else {
                TextScanner textScanner = new TextScanner(strTrim);
                textScanner.q();
                float fI = textScanner.i();
                textScanner.p();
                float fI2 = textScanner.i();
                textScanner.p();
                float fI3 = textScanner.i();
                textScanner.p();
                float fI4 = textScanner.i();
                if (Float.isNaN(fI) || Float.isNaN(fI2) || Float.isNaN(fI3) || Float.isNaN(fI4)) {
                    yb.k("Invalid viewBox definition - should have four numbers");
                    return;
                } else if (fI3 < 0.0f) {
                    yb.k("Invalid viewBox. width cannot be negative");
                    return;
                } else {
                    if (fI4 < 0.0f) {
                        yb.k("Invalid viewBox. height cannot be negative");
                        return;
                    }
                    svgViewBoxContainer.o = new SVG.Box(fI, fI2, fI3, fI4);
                }
            }
        }
    }

    public static SVG.Colour o(String str) throws SVGParseException {
        long j;
        int i;
        if (str.charAt(0) == '#') {
            int length = str.length();
            IntegerParser integerParser = null;
            if (1 < length) {
                long j2 = 0;
                int i2 = 1;
                while (true) {
                    if (i2 < length) {
                        char cCharAt = str.charAt(i2);
                        if (cCharAt < '0' || cCharAt > '9') {
                            if (cCharAt >= 'A' && cCharAt <= 'F') {
                                j = j2 * 16;
                                i = cCharAt - 'A';
                            } else if (cCharAt >= 'a' && cCharAt <= 'f') {
                                j = j2 * 16;
                                i = cCharAt - 'a';
                            }
                            j2 = j + ((long) i) + 10;
                        } else {
                            j2 = (j2 * 16) + ((long) (cCharAt - '0'));
                        }
                        if (j2 <= 4294967295L) {
                            i2++;
                        }
                    }
                    if (i2 != 1) {
                        integerParser = new IntegerParser(j2, i2);
                    }
                }
            }
            if (integerParser == null) {
                throw new SVGParseException("Bad hex colour value: ".concat(str));
            }
            long j3 = integerParser.b;
            int i3 = integerParser.a;
            if (i3 == 4) {
                int i4 = (int) j3;
                int i5 = i4 & 3840;
                int i6 = i4 & 240;
                int i7 = i4 & 15;
                return new SVG.Colour(i7 | (i5 << 8) | (-16777216) | (i5 << 12) | (i6 << 8) | (i6 << 4) | (i7 << 4));
            }
            if (i3 != 5) {
                if (i3 == 7) {
                    return new SVG.Colour(((int) j3) | (-16777216));
                }
                if (i3 != 9) {
                    throw new SVGParseException("Bad hex colour value: ".concat(str));
                }
                int i8 = (int) j3;
                return new SVG.Colour((i8 >>> 8) | (i8 << 24));
            }
            int i9 = (int) j3;
            int i10 = 61440 & i9;
            int i11 = i9 & 3840;
            int i12 = i9 & 240;
            int i13 = i9 & 15;
            return new SVG.Colour((i13 << 24) | (i13 << 28) | (i10 << 8) | (i10 << 4) | (i11 << 4) | i11 | i12 | (i12 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (zStartsWith || lowerCase.startsWith("rgb(")) {
            TextScanner textScanner = new TextScanner(str.substring(zStartsWith ? 5 : 4));
            textScanner.q();
            float fI = textScanner.i();
            if (!Float.isNaN(fI) && textScanner.d('%')) {
                fI = (fI * 256.0f) / 100.0f;
            }
            float fC = textScanner.c(fI);
            if (!Float.isNaN(fC) && textScanner.d('%')) {
                fC = (fC * 256.0f) / 100.0f;
            }
            float fC2 = textScanner.c(fC);
            if (!Float.isNaN(fC2) && textScanner.d('%')) {
                fC2 = (fC2 * 256.0f) / 100.0f;
            }
            if (!zStartsWith) {
                textScanner.q();
                if (Float.isNaN(fC2) || !textScanner.d(')')) {
                    throw new SVGParseException("Bad rgb() colour value: ".concat(str));
                }
                return new SVG.Colour((b(fI) << 16) | (-16777216) | (b(fC) << 8) | b(fC2));
            }
            float fC3 = textScanner.c(fC2);
            textScanner.q();
            if (Float.isNaN(fC3) || !textScanner.d(')')) {
                throw new SVGParseException("Bad rgba() colour value: ".concat(str));
            }
            return new SVG.Colour((b(fC3 * 256.0f) << 24) | (b(fI) << 16) | (b(fC) << 8) | b(fC2));
        }
        boolean zStartsWith2 = lowerCase.startsWith("hsla(");
        if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
            Integer num = (Integer) ColourKeywords.a.get(lowerCase);
            if (num != null) {
                return new SVG.Colour(num.intValue());
            }
            throw new SVGParseException("Invalid colour keyword: ".concat(lowerCase));
        }
        TextScanner textScanner2 = new TextScanner(str.substring(zStartsWith2 ? 5 : 4));
        textScanner2.q();
        float fI2 = textScanner2.i();
        float fC4 = textScanner2.c(fI2);
        if (!Float.isNaN(fC4)) {
            textScanner2.d('%');
        }
        float fC5 = textScanner2.c(fC4);
        if (!Float.isNaN(fC5)) {
            textScanner2.d('%');
        }
        if (!zStartsWith2) {
            textScanner2.q();
            if (Float.isNaN(fC5) || !textScanner2.d(')')) {
                throw new SVGParseException("Bad hsl() colour value: ".concat(str));
            }
            return new SVG.Colour(d(fI2, fC4, fC5) | (-16777216));
        }
        float fC6 = textScanner2.c(fC5);
        textScanner2.q();
        if (Float.isNaN(fC6) || !textScanner2.d(')')) {
            throw new SVGParseException("Bad hsla() colour value: ".concat(str));
        }
        return new SVG.Colour((b(fC6 * 256.0f) << 24) | d(fI2, fC4, fC5));
    }

    public static float p(int i, String str) throws SVGParseException {
        float fA = new NumberParser().a(str, 0, i);
        if (Float.isNaN(fA)) {
            throw new SVGParseException(l.j("Invalid float value: ", str));
        }
        return fA;
    }

    public static float q(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return p(length, str);
        }
        yb.k("Invalid float value (empty string)");
        return 0.0f;
    }

    public static ArrayList r(String str) {
        TextScanner textScanner = new TextScanner(str);
        ArrayList arrayList = null;
        do {
            String strK = textScanner.k();
            if (strK == null) {
                strK = textScanner.m(',', true);
            }
            if (strK == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strK);
            textScanner.p();
        } while (!textScanner.f());
        return arrayList;
    }

    public static String s(String str) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static SVG.Length t(String str) throws SVGParseException {
        SVG.Unit unitValueOf;
        if (str.length() == 0) {
            yb.k("Invalid length value (empty string)");
            return null;
        }
        int length = str.length();
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            unitValueOf = SVG.Unit.j;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                unitValueOf = SVG.Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: ".concat(str));
            }
        } else {
            unitValueOf = SVG.Unit.f;
        }
        try {
            return new SVG.Length(p(length, str), unitValueOf);
        } catch (NumberFormatException e) {
            throw new SVGParseException("Invalid length value: ".concat(str), e);
        }
    }

    public static ArrayList u(String str) throws SVGParseException {
        String str2;
        if (str.length() == 0) {
            yb.k("Invalid length list (empty string)");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        TextScanner textScanner = new TextScanner(str);
        textScanner.q();
        while (!textScanner.f()) {
            float fI = textScanner.i();
            if (Float.isNaN(fI)) {
                StringBuilder sb = new StringBuilder("Invalid length list value: ");
                int i = textScanner.b;
                while (true) {
                    boolean zF = textScanner.f();
                    str2 = textScanner.a;
                    if (zF || TextScanner.g(str2.charAt(textScanner.b))) {
                        break;
                    }
                    textScanner.b++;
                }
                String strSubstring = str2.substring(i, textScanner.b);
                textScanner.b = i;
                sb.append(strSubstring);
                throw new SVGParseException(sb.toString());
            }
            SVG.Unit unitN = textScanner.n();
            if (unitN == null) {
                unitN = SVG.Unit.f;
            }
            arrayList.add(new SVG.Length(fI, unitN));
            textScanner.p();
        }
        return arrayList;
    }

    public static SVG.Length v(TextScanner textScanner) {
        return textScanner.e("auto") ? new SVG.Length(0.0f) : textScanner.j();
    }

    public static Float w(String str) {
        try {
            float fQ = q(str);
            float f = 0.0f;
            if (fQ < 0.0f) {
                fQ = f;
            } else {
                f = 1.0f;
                if (fQ > 1.0f) {
                    fQ = f;
                }
            }
            return Float.valueOf(fQ);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    public static SVG.SvgPaint x(String str) {
        boolean zStartsWith = str.startsWith("url(");
        SVG.SvgPaint svgPaintO = SVG.Colour.h;
        SVG.CurrentColor currentColor = SVG.CurrentColor.f;
        SVG.SvgPaint svgPaint = null;
        if (!zStartsWith) {
            if (str.equals("none")) {
                return svgPaintO;
            }
            if (str.equals("currentColor")) {
                return currentColor;
            }
            try {
                return o(str);
            } catch (SVGParseException unused) {
                return null;
            }
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new SVG.PaintReference(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        if (strTrim2.length() > 0) {
            if (!strTrim2.equals("none")) {
                if (strTrim2.equals("currentColor")) {
                    svgPaintO = currentColor;
                } else {
                    try {
                        svgPaintO = o(strTrim2);
                    } catch (SVGParseException unused2) {
                        svgPaintO = null;
                    }
                }
            }
            svgPaint = svgPaintO;
        }
        return new SVG.PaintReference(strTrim, svgPaint);
    }

    public static void y(SVG.SvgPreserveAspectRatioContainer svgPreserveAspectRatioContainer, String str) throws SVGParseException {
        PreserveAspectRatio.Scale scale;
        TextScanner textScanner = new TextScanner(str);
        textScanner.q();
        String strL = textScanner.l();
        if ("defer".equals(strL)) {
            textScanner.q();
            strL = textScanner.l();
        }
        PreserveAspectRatio.Alignment alignment = (PreserveAspectRatio.Alignment) AspectRatioKeywords.a.get(strL);
        textScanner.q();
        if (textScanner.f()) {
            scale = null;
        } else {
            String strL2 = textScanner.l();
            strL2.getClass();
            if (strL2.equals("meet")) {
                scale = PreserveAspectRatio.Scale.f;
            } else {
                if (!strL2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: ".concat(str));
                }
                scale = PreserveAspectRatio.Scale.g;
            }
        }
        svgPreserveAspectRatioContainer.n = new PreserveAspectRatio(alignment, scale);
    }

    public static HashMap z(TextScanner textScanner) {
        HashMap map = new HashMap();
        textScanner.q();
        String strM = textScanner.m('=', false);
        while (strM != null) {
            textScanner.d('=');
            map.put(strM, textScanner.k());
            textScanner.q();
            strM = textScanner.m('=', false);
        }
        return map;
    }

    public final void B(InputStream inputStream) throws SVGParseException {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            SAXHandler sAXHandler = new SAXHandler();
            xMLReader.setContentHandler(sAXHandler);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", sAXHandler);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e) {
            throw new SVGParseException("Stream error", e);
        } catch (ParserConfigurationException e2) {
            throw new SVGParseException("XML parser problem", e2);
        } catch (SAXException e3) {
            throw new SVGParseException("SVG parse error", e3);
        }
    }

    public final void C(InputStream inputStream) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                XPPAttributesWrapper xPPAttributesWrapper = new XPPAttributesWrapper();
                xPPAttributesWrapper.a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        E();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        TextScanner textScanner = new TextScanner(xmlPullParserNewPullParser.getText());
                        String strL = textScanner.l();
                        z(textScanner);
                        strL.equals("xml-stylesheet");
                    } else if (eventType == 10) {
                        if (this.a.a == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                B(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        F(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, xPPAttributesWrapper);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        c(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        H(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        G(xmlPullParserNewPullParser.getText());
                    }
                }
            } catch (IOException e) {
                throw new SVGParseException("Stream error", e);
            }
        } catch (XmlPullParserException e2) {
            throw new SVGParseException("XML parser problem", e2);
        }
    }

    public final void E() {
        SVG svg = new SVG();
        svg.a = null;
        svg.b = new CSSParser.Ruleset();
        svg.c = new HashMap();
        this.a = svg;
    }

    /* JADX WARN: Code duplicated, block: B:374:0x0711 A[PHI: r1
  0x0711: PHI (r1v51 int) = (r1v50 int), (r1v52 int), (r1v52 int), (r1v52 int), (r1v50 int) binds: [B:359:0x06b9, B:829:0x0711, B:381:0x0739, B:373:0x06fe, B:363:0x06c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:455:0x0969  */
    /* JADX WARN: Code duplicated, block: B:458:0x0970  */
    /* JADX WARN: Code duplicated, block: B:828:0x09aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:835:0x098e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final void F(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        int i;
        char c;
        float fI;
        float f;
        int i2;
        char cCharAt;
        boolean z;
        if (this.c) {
            this.d++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            SVGElem sVGElem = (SVGElem) SVGElem.j.get(str2.length() > 0 ? str2 : str3);
            if (sVGElem == null) {
                sVGElem = SVGElem.i;
            }
            int i3 = 77;
            int i4 = 0;
            switch (sVGElem.ordinal()) {
                case 0:
                    SVG.Svg svg = new SVG.Svg();
                    svg.a = this.a;
                    svg.b = this.b;
                    h(svg, attributes);
                    k(svg, attributes);
                    g(svg, attributes);
                    n(svg, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim = attributes.getValue(i4).trim();
                        int iOrdinal = SVGAttr.a(attributes.getLocalName(i4)).ordinal();
                        if (iOrdinal == 25) {
                            SVG.Length lengthT = t(strTrim);
                            svg.s = lengthT;
                            if (lengthT.h()) {
                                yb.k("Invalid <svg> element. height cannot be negative");
                                return;
                            }
                        } else if (iOrdinal != 79) {
                            switch (iOrdinal) {
                                case 81:
                                    SVG.Length lengthT2 = t(strTrim);
                                    svg.r = lengthT2;
                                    if (lengthT2.h()) {
                                        yb.k("Invalid <svg> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    svg.p = t(strTrim);
                                    break;
                                case 83:
                                    svg.q = t(strTrim);
                                    break;
                            }
                        } else {
                            continue;
                        }
                        i4++;
                    }
                    SVG.SvgContainer svgContainer = this.b;
                    if (svgContainer == null) {
                        this.a.a = svg;
                    } else {
                        svgContainer.e(svg);
                    }
                    this.b = svg;
                    return;
                case 1:
                case 7:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Group group = new SVG.Group();
                    group.a = this.a;
                    group.b = this.b;
                    h(group, attributes);
                    k(group, attributes);
                    m(group, attributes);
                    g(group, attributes);
                    this.b.e(group);
                    this.b = group;
                    return;
                case 2:
                    SVG.SvgContainer svgContainer2 = this.b;
                    if (svgContainer2 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Circle circle = new SVG.Circle();
                    circle.a = this.a;
                    circle.b = svgContainer2;
                    h(circle, attributes);
                    k(circle, attributes);
                    m(circle, attributes);
                    g(circle, attributes);
                    for (int i5 = 0; i5 < attributes.getLength(); i5++) {
                        String strTrim2 = attributes.getValue(i5).trim();
                        int iOrdinal2 = SVGAttr.a(attributes.getLocalName(i5)).ordinal();
                        if (iOrdinal2 == 6) {
                            circle.o = t(strTrim2);
                        } else if (iOrdinal2 == 7) {
                            circle.p = t(strTrim2);
                        } else if (iOrdinal2 != 49) {
                            continue;
                        } else {
                            SVG.Length lengthT3 = t(strTrim2);
                            circle.q = lengthT3;
                            if (lengthT3.h()) {
                                yb.k("Invalid <circle> element. r cannot be negative");
                                return;
                            }
                        }
                    }
                    this.b.e(circle);
                    return;
                case 3:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.ClipPath clipPath = new SVG.ClipPath();
                    clipPath.a = this.a;
                    clipPath.b = this.b;
                    h(clipPath, attributes);
                    k(clipPath, attributes);
                    m(clipPath, attributes);
                    g(clipPath, attributes);
                    for (int i6 = 0; i6 < attributes.getLength(); i6++) {
                        String strTrim3 = attributes.getValue(i6).trim();
                        if (SVGAttr.a(attributes.getLocalName(i6)).ordinal() == 3) {
                            if ("objectBoundingBox".equals(strTrim3)) {
                                clipPath.o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim3)) {
                                    yb.k("Invalid value for attribute clipPathUnits");
                                    return;
                                }
                                clipPath.o = Boolean.TRUE;
                            }
                        }
                    }
                    this.b.e(clipPath);
                    this.b = clipPath;
                    return;
                case 4:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Defs defs = new SVG.Defs();
                    defs.a = this.a;
                    defs.b = this.b;
                    h(defs, attributes);
                    k(defs, attributes);
                    m(defs, attributes);
                    this.b.e(defs);
                    this.b = defs;
                    return;
                case 5:
                case 26:
                    this.e = true;
                    this.f = sVGElem;
                    return;
                case 6:
                    SVG.SvgContainer svgContainer3 = this.b;
                    if (svgContainer3 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Ellipse ellipse = new SVG.Ellipse();
                    ellipse.a = this.a;
                    ellipse.b = svgContainer3;
                    h(ellipse, attributes);
                    k(ellipse, attributes);
                    m(ellipse, attributes);
                    g(ellipse, attributes);
                    for (int i7 = 0; i7 < attributes.getLength(); i7++) {
                        String strTrim4 = attributes.getValue(i7).trim();
                        int iOrdinal3 = SVGAttr.a(attributes.getLocalName(i7)).ordinal();
                        if (iOrdinal3 == 6) {
                            ellipse.o = t(strTrim4);
                        } else if (iOrdinal3 == 7) {
                            ellipse.p = t(strTrim4);
                        } else if (iOrdinal3 == 56) {
                            SVG.Length lengthT4 = t(strTrim4);
                            ellipse.q = lengthT4;
                            if (lengthT4.h()) {
                                yb.k("Invalid <ellipse> element. rx cannot be negative");
                                return;
                            }
                        } else if (iOrdinal3 != 57) {
                            continue;
                        } else {
                            SVG.Length lengthT5 = t(strTrim4);
                            ellipse.r = lengthT5;
                            if (lengthT5.h()) {
                                yb.k("Invalid <ellipse> element. ry cannot be negative");
                                return;
                            }
                        }
                    }
                    this.b.e(ellipse);
                    return;
                case 8:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Image image = new SVG.Image();
                    image.a = this.a;
                    image.b = this.b;
                    h(image, attributes);
                    k(image, attributes);
                    m(image, attributes);
                    g(image, attributes);
                    for (int i8 = 0; i8 < attributes.getLength(); i8++) {
                        String strTrim5 = attributes.getValue(i8).trim();
                        int iOrdinal4 = SVGAttr.a(attributes.getLocalName(i8)).ordinal();
                        if (iOrdinal4 == 25) {
                            SVG.Length lengthT6 = t(strTrim5);
                            image.s = lengthT6;
                            if (lengthT6.h()) {
                                yb.k("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (iOrdinal4 != 26) {
                            if (iOrdinal4 != 48) {
                                switch (iOrdinal4) {
                                    case 81:
                                        SVG.Length lengthT7 = t(strTrim5);
                                        image.r = lengthT7;
                                        if (lengthT7.h()) {
                                            yb.k("Invalid <use> element. width cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 82:
                                        image.p = t(strTrim5);
                                        break;
                                    case 83:
                                        image.q = t(strTrim5);
                                        break;
                                }
                            } else {
                                y(image, strTrim5);
                            }
                        } else if ("".equals(attributes.getURI(i8)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i8))) {
                            image.o = strTrim5;
                        }
                    }
                    this.b.e(image);
                    this.b = image;
                    return;
                case 9:
                    SVG.SvgContainer svgContainer4 = this.b;
                    if (svgContainer4 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Line line = new SVG.Line();
                    line.a = this.a;
                    line.b = svgContainer4;
                    h(line, attributes);
                    k(line, attributes);
                    m(line, attributes);
                    g(line, attributes);
                    for (int i9 = 0; i9 < attributes.getLength(); i9++) {
                        String strTrim6 = attributes.getValue(i9).trim();
                        switch (SVGAttr.a(attributes.getLocalName(i9)).ordinal()) {
                            case 84:
                                line.o = t(strTrim6);
                                break;
                            case 85:
                                line.p = t(strTrim6);
                                break;
                            case 86:
                                line.q = t(strTrim6);
                                break;
                            case 87:
                                line.r = t(strTrim6);
                                break;
                        }
                    }
                    this.b.e(line);
                    return;
                case 10:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.SvgLinearGradient svgLinearGradient = new SVG.SvgLinearGradient();
                    svgLinearGradient.a = this.a;
                    svgLinearGradient.b = this.b;
                    h(svgLinearGradient, attributes);
                    k(svgLinearGradient, attributes);
                    i(svgLinearGradient, attributes);
                    for (int i10 = 0; i10 < attributes.getLength(); i10++) {
                        String strTrim7 = attributes.getValue(i10).trim();
                        switch (SVGAttr.a(attributes.getLocalName(i10)).ordinal()) {
                            case 84:
                                svgLinearGradient.m = t(strTrim7);
                                break;
                            case 85:
                                svgLinearGradient.n = t(strTrim7);
                                break;
                            case 86:
                                svgLinearGradient.o = t(strTrim7);
                                break;
                            case 87:
                                svgLinearGradient.p = t(strTrim7);
                                break;
                        }
                    }
                    this.b.e(svgLinearGradient);
                    this.b = svgLinearGradient;
                    return;
                case 11:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Marker marker = new SVG.Marker();
                    marker.a = this.a;
                    marker.b = this.b;
                    h(marker, attributes);
                    k(marker, attributes);
                    g(marker, attributes);
                    n(marker, attributes);
                    for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                        String strTrim8 = attributes.getValue(i11).trim();
                        int iOrdinal5 = SVGAttr.a(attributes.getLocalName(i11)).ordinal();
                        if (iOrdinal5 != 41) {
                            if (iOrdinal5 == 50) {
                                marker.q = t(strTrim8);
                            } else if (iOrdinal5 != 51) {
                                switch (iOrdinal5) {
                                    case 32:
                                        SVG.Length lengthT8 = t(strTrim8);
                                        marker.t = lengthT8;
                                        if (lengthT8.h()) {
                                            yb.k("Invalid <marker> element. markerHeight cannot be negative");
                                            return;
                                        }
                                        continue;
                                    case 33:
                                        if ("strokeWidth".equals(strTrim8)) {
                                            marker.p = false;
                                            continue;
                                        } else {
                                            if (!"userSpaceOnUse".equals(strTrim8)) {
                                                yb.k("Invalid value for attribute markerUnits");
                                                return;
                                            }
                                            marker.p = true;
                                        }
                                        break;
                                    case 34:
                                        SVG.Length lengthT9 = t(strTrim8);
                                        marker.s = lengthT9;
                                        if (lengthT9.h()) {
                                            yb.k("Invalid <marker> element. markerWidth cannot be negative");
                                            return;
                                        }
                                        break;
                                }
                            } else {
                                marker.r = t(strTrim8);
                            }
                        } else if ("auto".equals(strTrim8)) {
                            marker.u = Float.valueOf(Float.NaN);
                        } else {
                            marker.u = Float.valueOf(q(strTrim8));
                        }
                    }
                    this.b.e(marker);
                    this.b = marker;
                    return;
                case 12:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Mask mask = new SVG.Mask();
                    mask.a = this.a;
                    mask.b = this.b;
                    h(mask, attributes);
                    k(mask, attributes);
                    g(mask, attributes);
                    for (int i12 = 0; i12 < attributes.getLength(); i12++) {
                        String strTrim9 = attributes.getValue(i12).trim();
                        int iOrdinal6 = SVGAttr.a(attributes.getLocalName(i12)).ordinal();
                        if (iOrdinal6 == 25) {
                            SVG.Length lengthT10 = t(strTrim9);
                            mask.q = lengthT10;
                            if (lengthT10.h()) {
                                yb.k("Invalid <mask> element. height cannot be negative");
                                return;
                            }
                        } else if (iOrdinal6 != 36) {
                            if (iOrdinal6 != 37) {
                                switch (iOrdinal6) {
                                    case 81:
                                        SVG.Length lengthT11 = t(strTrim9);
                                        mask.p = lengthT11;
                                        if (lengthT11.h()) {
                                            yb.k("Invalid <mask> element. width cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 82:
                                        t(strTrim9);
                                        break;
                                    case 83:
                                        t(strTrim9);
                                        break;
                                }
                            } else if ("objectBoundingBox".equals(strTrim9)) {
                                mask.n = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim9)) {
                                    yb.k("Invalid value for attribute maskUnits");
                                    return;
                                }
                                mask.n = Boolean.TRUE;
                            }
                        } else if ("objectBoundingBox".equals(strTrim9)) {
                            mask.o = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim9)) {
                                yb.k("Invalid value for attribute maskContentUnits");
                                return;
                            }
                            mask.o = Boolean.TRUE;
                        }
                    }
                    this.b.e(mask);
                    this.b = mask;
                    return;
                case 13:
                    SVG.SvgContainer svgContainer5 = this.b;
                    if (svgContainer5 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Path path = new SVG.Path();
                    path.a = this.a;
                    path.b = svgContainer5;
                    h(path, attributes);
                    k(path, attributes);
                    m(path, attributes);
                    g(path, attributes);
                    int i13 = 0;
                    while (i13 < attributes.getLength()) {
                        String strTrim10 = attributes.getValue(i13).trim();
                        int iOrdinal7 = SVGAttr.a(attributes.getLocalName(i13)).ordinal();
                        if (iOrdinal7 == 13) {
                            TextScanner textScanner = new TextScanner(strTrim10);
                            SVG.PathDefinition pathDefinition = new SVG.PathDefinition();
                            pathDefinition.b = i4;
                            pathDefinition.d = i4;
                            pathDefinition.a = new byte[8];
                            pathDefinition.c = new float[16];
                            if (textScanner.f()) {
                                i = i13;
                            } else {
                                int iIntValue = textScanner.h().intValue();
                                char c2 = 'm';
                                if (iIntValue == i3 || iIntValue == 109) {
                                    float f2 = 0.0f;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    float f5 = 0.0f;
                                    float f6 = 0.0f;
                                    float f7 = 0.0f;
                                    while (true) {
                                        textScanner.q();
                                        switch (iIntValue) {
                                            case 65:
                                            case 97:
                                                i = i13;
                                                c = c2;
                                                float f8 = f4;
                                                float fI2 = textScanner.i();
                                                float fC = textScanner.c(fI2);
                                                float fC2 = textScanner.c(fC);
                                                Boolean boolB = textScanner.b(Float.valueOf(fC2));
                                                Boolean boolB2 = textScanner.b(boolB);
                                                if (boolB2 == null) {
                                                    fI = Float.NaN;
                                                } else {
                                                    textScanner.p();
                                                    fI = textScanner.i();
                                                }
                                                float fC3 = textScanner.c(fI);
                                                if (Float.isNaN(fC3) || fI2 < 0.0f || fC < 0.0f) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    float f9 = fI;
                                                    if (iIntValue == 97) {
                                                        fC3 += f8;
                                                        f = f9 + f2;
                                                    } else {
                                                        f = f9;
                                                    }
                                                    float f10 = fC3;
                                                    pathDefinition.e(fI2, fC, fC2, boolB.booleanValue(), boolB2.booleanValue(), f, f10);
                                                    f2 = f;
                                                    f3 = f2;
                                                    f4 = f10;
                                                    f5 = f4;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c && (((cCharAt = textScanner.a.charAt(i2)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 67:
                                            case 99:
                                                i = i13;
                                                c = c2;
                                                float fI3 = textScanner.i();
                                                float fC4 = textScanner.c(fI3);
                                                float fC5 = textScanner.c(fC4);
                                                float fC6 = textScanner.c(fC5);
                                                float fC7 = textScanner.c(fC6);
                                                float fC8 = textScanner.c(fC7);
                                                if (Float.isNaN(fC8)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 99) {
                                                        fC7 += f2;
                                                        fC8 += f4;
                                                        fI3 += f2;
                                                        fC4 += f4;
                                                        fC5 += f2;
                                                        fC6 += f4;
                                                    }
                                                    float f11 = fC5;
                                                    float f12 = fC8;
                                                    float f13 = fC7;
                                                    pathDefinition.b(fI3, fC4, f11, fC6, f13, f12);
                                                    f3 = f11;
                                                    f5 = fC6;
                                                    f2 = f13;
                                                    f4 = f12;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 72:
                                            case 104:
                                                i = i13;
                                                c = c2;
                                                float fI4 = textScanner.i();
                                                if (Float.isNaN(fI4)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 104) {
                                                        fI4 += f2;
                                                    }
                                                    f2 = fI4;
                                                    pathDefinition.c(f2, f4);
                                                    f3 = f2;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 76:
                                            case 108:
                                                i = i13;
                                                char c3 = c2;
                                                float fI5 = textScanner.i();
                                                float fC9 = textScanner.c(fI5);
                                                if (Float.isNaN(fC9)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 108) {
                                                        fI5 += f2;
                                                        fC9 += f4;
                                                    }
                                                    f2 = fI5;
                                                    f4 = fC9;
                                                    pathDefinition.c(f2, f4);
                                                    f3 = f2;
                                                    c = c3;
                                                    f5 = f4;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 77:
                                            case 109:
                                                i = i13;
                                                float fI6 = textScanner.i();
                                                float fC10 = textScanner.c(fI6);
                                                if (Float.isNaN(fC10)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 109 && pathDefinition.b != 0) {
                                                        fI6 += f2;
                                                        fC10 += f4;
                                                    }
                                                    f2 = fI6;
                                                    f4 = fC10;
                                                    pathDefinition.a(f2, f4);
                                                    f3 = f2;
                                                    f6 = f3;
                                                    f7 = f4;
                                                    c = 'm';
                                                    iIntValue = iIntValue != 109 ? 76 : 108;
                                                    f5 = f7;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 81:
                                            case 113:
                                                i = i13;
                                                float fI7 = textScanner.i();
                                                float fC11 = textScanner.c(fI7);
                                                float fC12 = textScanner.c(fC11);
                                                float fC13 = textScanner.c(fC12);
                                                if (Float.isNaN(fC13)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 113) {
                                                        fC12 += f2;
                                                        fC13 += f4;
                                                        fI7 += f2;
                                                        fC11 += f4;
                                                    }
                                                    f2 = fC12;
                                                    f4 = fC13;
                                                    f5 = fC11;
                                                    f3 = fI7;
                                                    pathDefinition.d(f3, f5, f2, f4);
                                                    c = 'm';
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 83:
                                            case 115:
                                                float f14 = (f2 * 2.0f) - f3;
                                                float f15 = (2.0f * f4) - f5;
                                                float fI8 = textScanner.i();
                                                float fC14 = textScanner.c(fI8);
                                                i = i13;
                                                float fC15 = textScanner.c(fC14);
                                                float fC16 = textScanner.c(fC15);
                                                if (Float.isNaN(fC16)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                } else {
                                                    if (iIntValue == 115) {
                                                        fC15 += f2;
                                                        fC16 += f4;
                                                        fI8 += f2;
                                                        fC14 += f4;
                                                    }
                                                    float f16 = fI8;
                                                    float f17 = fC16;
                                                    float f18 = fC15;
                                                    float f19 = fC14;
                                                    pathDefinition.b(f14, f15, f16, f19, f18, f17);
                                                    f3 = f16;
                                                    f5 = f19;
                                                    f2 = f18;
                                                    f4 = f17;
                                                    c = 'm';
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 84:
                                            case 116:
                                                f3 = (f2 * 2.0f) - f3;
                                                f5 = (2.0f * f4) - f5;
                                                float fI9 = textScanner.i();
                                                float fC17 = textScanner.c(fI9);
                                                if (Float.isNaN(fC17)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                    i = i13;
                                                } else {
                                                    if (iIntValue == 116) {
                                                        fI9 += f2;
                                                        fC17 += f4;
                                                    }
                                                    f2 = fI9;
                                                    f4 = fC17;
                                                    pathDefinition.d(f3, f5, f2, f4);
                                                    i = i13;
                                                    c = c2;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 86:
                                            case 118:
                                                float fI10 = textScanner.i();
                                                if (Float.isNaN(fI10)) {
                                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                                    i = i13;
                                                } else {
                                                    if (iIntValue == 118) {
                                                        fI10 += f4;
                                                    }
                                                    f4 = fI10;
                                                    pathDefinition.c(f2, f4);
                                                    i = i13;
                                                    c = c2;
                                                    f5 = f4;
                                                    textScanner.p();
                                                    if (textScanner.f()) {
                                                        i2 = textScanner.b;
                                                        if (i2 != textScanner.c) {
                                                            iIntValue = textScanner.h().intValue();
                                                        }
                                                        c2 = c;
                                                        i13 = i;
                                                    }
                                                }
                                                break;
                                            case 90:
                                            case 122:
                                                pathDefinition.close();
                                                i = i13;
                                                c = c2;
                                                f2 = f6;
                                                f3 = f2;
                                                f4 = f7;
                                                f5 = f4;
                                                textScanner.p();
                                                if (textScanner.f()) {
                                                    i2 = textScanner.b;
                                                    if (i2 != textScanner.c) {
                                                        iIntValue = textScanner.h().intValue();
                                                    }
                                                    c2 = c;
                                                    i13 = i;
                                                }
                                                break;
                                            default:
                                                i = i13;
                                                break;
                                        }
                                    }
                                } else {
                                    i = i13;
                                }
                            }
                            path.o = pathDefinition;
                        } else {
                            if (iOrdinal7 == 43 && q(strTrim10) < 0.0f) {
                                yb.k("Invalid <path> element. pathLength cannot be negative");
                                return;
                            }
                            i = i13;
                        }
                        i13 = i + 1;
                        i3 = 77;
                        i4 = 0;
                    }
                    this.b.e(path);
                    return;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Pattern pattern = new SVG.Pattern();
                    pattern.a = this.a;
                    pattern.b = this.b;
                    h(pattern, attributes);
                    k(pattern, attributes);
                    g(pattern, attributes);
                    n(pattern, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim11 = attributes.getValue(i4).trim();
                        int iOrdinal8 = SVGAttr.a(attributes.getLocalName(i4)).ordinal();
                        if (iOrdinal8 == 25) {
                            SVG.Length lengthT12 = t(strTrim11);
                            pattern.v = lengthT12;
                            if (lengthT12.h()) {
                                yb.k("Invalid <pattern> element. height cannot be negative");
                                return;
                            }
                        } else if (iOrdinal8 != 26) {
                            switch (iOrdinal8) {
                                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                    if ("objectBoundingBox".equals(strTrim11)) {
                                        pattern.q = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim11)) {
                                            yb.k("Invalid value for attribute patternContentUnits");
                                            return;
                                        }
                                        pattern.q = Boolean.TRUE;
                                    }
                                    break;
                                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                                    pattern.r = A(strTrim11);
                                    break;
                                case 46:
                                    if ("objectBoundingBox".equals(strTrim11)) {
                                        pattern.p = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim11)) {
                                            yb.k("Invalid value for attribute patternUnits");
                                            return;
                                        }
                                        pattern.p = Boolean.TRUE;
                                    }
                                    break;
                                default:
                                    switch (iOrdinal8) {
                                        case 81:
                                            SVG.Length lengthT13 = t(strTrim11);
                                            pattern.u = lengthT13;
                                            if (lengthT13.h()) {
                                                yb.k("Invalid <pattern> element. width cannot be negative");
                                                return;
                                            }
                                            break;
                                            break;
                                        case 82:
                                            pattern.s = t(strTrim11);
                                            break;
                                        case 83:
                                            pattern.t = t(strTrim11);
                                            break;
                                    }
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4))) {
                            pattern.w = strTrim11;
                        }
                        i4++;
                    }
                    this.b.e(pattern);
                    this.b = pattern;
                    return;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    SVG.SvgContainer svgContainer6 = this.b;
                    if (svgContainer6 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Polygon polygon = new SVG.Polygon();
                    polygon.a = this.a;
                    polygon.b = svgContainer6;
                    h(polygon, attributes);
                    k(polygon, attributes);
                    m(polygon, attributes);
                    g(polygon, attributes);
                    j(polygon, attributes, "polygon");
                    this.b.e(polygon);
                    return;
                case 16:
                    SVG.SvgContainer svgContainer7 = this.b;
                    if (svgContainer7 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.PolyLine polyLine = new SVG.PolyLine();
                    polyLine.a = this.a;
                    polyLine.b = svgContainer7;
                    h(polyLine, attributes);
                    k(polyLine, attributes);
                    m(polyLine, attributes);
                    g(polyLine, attributes);
                    j(polyLine, attributes, "polyline");
                    this.b.e(polyLine);
                    return;
                case 17:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.SvgRadialGradient svgRadialGradient = new SVG.SvgRadialGradient();
                    svgRadialGradient.a = this.a;
                    svgRadialGradient.b = this.b;
                    h(svgRadialGradient, attributes);
                    k(svgRadialGradient, attributes);
                    i(svgRadialGradient, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim12 = attributes.getValue(i4).trim();
                        int iOrdinal9 = SVGAttr.a(attributes.getLocalName(i4)).ordinal();
                        if (iOrdinal9 == 6) {
                            svgRadialGradient.m = t(strTrim12);
                        } else if (iOrdinal9 == 7) {
                            svgRadialGradient.n = t(strTrim12);
                        } else if (iOrdinal9 == 11) {
                            svgRadialGradient.p = t(strTrim12);
                        } else if (iOrdinal9 == 12) {
                            svgRadialGradient.q = t(strTrim12);
                        } else if (iOrdinal9 != 49) {
                            continue;
                        } else {
                            SVG.Length lengthT14 = t(strTrim12);
                            svgRadialGradient.o = lengthT14;
                            if (lengthT14.h()) {
                                yb.k("Invalid <radialGradient> element. r cannot be negative");
                                return;
                            }
                        }
                        i4++;
                    }
                    this.b.e(svgRadialGradient);
                    this.b = svgRadialGradient;
                    return;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    SVG.SvgContainer svgContainer8 = this.b;
                    if (svgContainer8 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Rect rect = new SVG.Rect();
                    rect.a = this.a;
                    rect.b = svgContainer8;
                    h(rect, attributes);
                    k(rect, attributes);
                    m(rect, attributes);
                    g(rect, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim13 = attributes.getValue(i4).trim();
                        int iOrdinal10 = SVGAttr.a(attributes.getLocalName(i4)).ordinal();
                        if (iOrdinal10 == 25) {
                            SVG.Length lengthT15 = t(strTrim13);
                            rect.r = lengthT15;
                            if (lengthT15.h()) {
                                yb.k("Invalid <rect> element. height cannot be negative");
                                return;
                            }
                        } else if (iOrdinal10 == 56) {
                            SVG.Length lengthT16 = t(strTrim13);
                            rect.s = lengthT16;
                            if (lengthT16.h()) {
                                yb.k("Invalid <rect> element. rx cannot be negative");
                                return;
                            }
                        } else if (iOrdinal10 != 57) {
                            switch (iOrdinal10) {
                                case 81:
                                    SVG.Length lengthT17 = t(strTrim13);
                                    rect.q = lengthT17;
                                    if (lengthT17.h()) {
                                        yb.k("Invalid <rect> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    rect.o = t(strTrim13);
                                    break;
                                case 83:
                                    rect.p = t(strTrim13);
                                    break;
                            }
                        } else {
                            SVG.Length lengthT18 = t(strTrim13);
                            rect.t = lengthT18;
                            if (lengthT18.h()) {
                                yb.k("Invalid <rect> element. ry cannot be negative");
                                return;
                            }
                        }
                        i4++;
                    }
                    this.b.e(rect);
                    return;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    SVG.SvgContainer svgContainer9 = this.b;
                    if (svgContainer9 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.SolidColor solidColor = new SVG.SolidColor();
                    solidColor.a = this.a;
                    solidColor.b = svgContainer9;
                    h(solidColor, attributes);
                    k(solidColor, attributes);
                    this.b.e(solidColor);
                    this.b = solidColor;
                    return;
                case 20:
                    SVG.SvgContainer svgContainer10 = this.b;
                    if (svgContainer10 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(svgContainer10 instanceof SVG.GradientElement)) {
                        yb.k("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
                        return;
                    }
                    SVG.Stop stop = new SVG.Stop();
                    stop.a = this.a;
                    stop.b = svgContainer10;
                    h(stop, attributes);
                    k(stop, attributes);
                    for (int i14 = 0; i14 < attributes.getLength(); i14++) {
                        String strTrim14 = attributes.getValue(i14).trim();
                        if (SVGAttr.a(attributes.getLocalName(i14)).ordinal() == 39) {
                            if (strTrim14.length() == 0) {
                                yb.k("Invalid offset value in <stop> (empty string)");
                                return;
                            }
                            int length = strTrim14.length();
                            if (strTrim14.charAt(strTrim14.length() - 1) == '%') {
                                length--;
                                z = true;
                            } else {
                                z = false;
                            }
                            try {
                                float fP = p(length, strTrim14);
                                float f20 = 100.0f;
                                if (z) {
                                    fP /= 100.0f;
                                }
                                if (fP < 0.0f) {
                                    f20 = 0.0f;
                                } else if (fP <= 100.0f) {
                                    f20 = fP;
                                }
                                stop.h = Float.valueOf(f20);
                            } catch (NumberFormatException e) {
                                throw new SVGParseException("Invalid offset value in <stop>: ".concat(strTrim14), e);
                            }
                        }
                    }
                    this.b.e(stop);
                    this.b = stop;
                    return;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    for (int i15 = 0; i15 < attributes.getLength(); i15++) {
                        String strTrim15 = attributes.getValue(i15).trim();
                        int iOrdinal11 = SVGAttr.a(attributes.getLocalName(i15)).ordinal();
                        if (iOrdinal11 == 38) {
                            str4 = strTrim15;
                        } else if (iOrdinal11 == 77) {
                            zEquals = strTrim15.equals("text/css");
                        }
                    }
                    if (zEquals) {
                        CSSParser.CSSTextScanner cSSTextScanner = new CSSParser.CSSTextScanner(str4);
                        cSSTextScanner.q();
                        ArrayList arrayListC = CSSParser.c(cSSTextScanner);
                        int size = arrayListC.size();
                        while (i4 < size) {
                            Object obj = arrayListC.get(i4);
                            i4++;
                            CSSParser.MediaType mediaType = (CSSParser.MediaType) obj;
                            if (mediaType == CSSParser.MediaType.f || mediaType == CSSParser.MediaType.g) {
                                this.h = true;
                                return;
                            }
                        }
                    }
                    this.c = true;
                    this.d = 1;
                    return;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Switch r1 = new SVG.Switch();
                    r1.a = this.a;
                    r1.b = this.b;
                    h(r1, attributes);
                    k(r1, attributes);
                    m(r1, attributes);
                    g(r1, attributes);
                    this.b.e(r1);
                    this.b = r1;
                    return;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Symbol symbol = new SVG.Symbol();
                    symbol.a = this.a;
                    symbol.b = this.b;
                    h(symbol, attributes);
                    k(symbol, attributes);
                    g(symbol, attributes);
                    n(symbol, attributes);
                    this.b.e(symbol);
                    this.b = symbol;
                    return;
                case 24:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Text text = new SVG.Text();
                    text.a = this.a;
                    text.b = this.b;
                    h(text, attributes);
                    k(text, attributes);
                    m(text, attributes);
                    g(text, attributes);
                    l(text, attributes);
                    this.b.e(text);
                    this.b = text;
                    return;
                case 25:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.TextPath textPath = new SVG.TextPath();
                    textPath.a = this.a;
                    textPath.b = this.b;
                    h(textPath, attributes);
                    k(textPath, attributes);
                    g(textPath, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim16 = attributes.getValue(i4).trim();
                        int iOrdinal12 = SVGAttr.a(attributes.getLocalName(i4)).ordinal();
                        if (iOrdinal12 != 26) {
                            if (iOrdinal12 == 61) {
                                textPath.o = t(strTrim16);
                            }
                        } else if ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4))) {
                            textPath.n = strTrim16;
                        }
                        i4++;
                    }
                    this.b.e(textPath);
                    this.b = textPath;
                    SVG.SvgContainer svgContainer11 = textPath.b;
                    if (svgContainer11 instanceof SVG.TextRoot) {
                        textPath.p = (SVG.TextRoot) svgContainer11;
                        return;
                    } else {
                        textPath.p = ((SVG.TextChild) svgContainer11).c();
                        return;
                    }
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    SVG.SvgContainer svgContainer12 = this.b;
                    if (svgContainer12 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(svgContainer12 instanceof SVG.TextContainer)) {
                        yb.k("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                        return;
                    }
                    SVG.TRef tRef = new SVG.TRef();
                    tRef.a = this.a;
                    tRef.b = this.b;
                    h(tRef, attributes);
                    k(tRef, attributes);
                    g(tRef, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim17 = attributes.getValue(i4).trim();
                        if (SVGAttr.a(attributes.getLocalName(i4)).ordinal() == 26 && ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4)))) {
                            tRef.n = strTrim17;
                        }
                        i4++;
                    }
                    this.b.e(tRef);
                    SVG.SvgContainer svgContainer13 = tRef.b;
                    if (svgContainer13 instanceof SVG.TextRoot) {
                        tRef.o = (SVG.TextRoot) svgContainer13;
                        return;
                    } else {
                        tRef.o = ((SVG.TextChild) svgContainer13).c();
                        return;
                    }
                case 28:
                    SVG.SvgContainer svgContainer14 = this.b;
                    if (svgContainer14 == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(svgContainer14 instanceof SVG.TextContainer)) {
                        yb.k("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                        return;
                    }
                    SVG.TSpan tSpan = new SVG.TSpan();
                    tSpan.a = this.a;
                    tSpan.b = this.b;
                    h(tSpan, attributes);
                    k(tSpan, attributes);
                    g(tSpan, attributes);
                    l(tSpan, attributes);
                    this.b.e(tSpan);
                    this.b = tSpan;
                    SVG.SvgContainer svgContainer15 = tSpan.b;
                    if (svgContainer15 instanceof SVG.TextRoot) {
                        tSpan.r = (SVG.TextRoot) svgContainer15;
                        return;
                    } else {
                        tSpan.r = ((SVG.TextChild) svgContainer15).c();
                        return;
                    }
                case 29:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.Use use = new SVG.Use();
                    use.a = this.a;
                    use.b = this.b;
                    h(use, attributes);
                    k(use, attributes);
                    m(use, attributes);
                    g(use, attributes);
                    while (i4 < attributes.getLength()) {
                        String strTrim18 = attributes.getValue(i4).trim();
                        int iOrdinal13 = SVGAttr.a(attributes.getLocalName(i4)).ordinal();
                        if (iOrdinal13 == 25) {
                            SVG.Length lengthT19 = t(strTrim18);
                            use.s = lengthT19;
                            if (lengthT19.h()) {
                                yb.k("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (iOrdinal13 != 26) {
                            switch (iOrdinal13) {
                                case 81:
                                    SVG.Length lengthT20 = t(strTrim18);
                                    use.r = lengthT20;
                                    if (lengthT20.h()) {
                                        yb.k("Invalid <use> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    use.p = t(strTrim18);
                                    break;
                                case 83:
                                    use.q = t(strTrim18);
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i4)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i4))) {
                            use.o = strTrim18;
                        }
                        i4++;
                    }
                    this.b.e(use);
                    this.b = use;
                    return;
                case 30:
                    if (this.b == null) {
                        yb.k("Invalid document. Root element must be <svg>");
                        return;
                    }
                    SVG.View view = new SVG.View();
                    view.a = this.a;
                    view.b = this.b;
                    h(view, attributes);
                    g(view, attributes);
                    n(view, attributes);
                    this.b.e(view);
                    this.b = view;
                    return;
                default:
                    this.c = true;
                    this.d = 1;
                    return;
            }
        }
    }

    public final void G(String str) {
        if (this.c) {
            return;
        }
        if (this.e) {
            if (this.g == null) {
                this.g = new StringBuilder(str.length());
            }
            this.g.append(str);
        } else if (this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(str.length());
            }
            this.i.append(str);
        } else if (this.b instanceof SVG.TextContainer) {
            a(str);
        }
    }

    public final void H(char[] cArr, int i, int i2) {
        if (this.c) {
            return;
        }
        if (this.e) {
            if (this.g == null) {
                this.g = new StringBuilder(i2);
            }
            this.g.append(cArr, i, i2);
        } else if (this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(i2);
            }
            this.i.append(cArr, i, i2);
        } else if (this.b instanceof SVG.TextContainer) {
            a(new String(cArr, i, i2));
        }
    }

    public final void a(String str) {
        SVG.SvgConditionalContainer svgConditionalContainer = (SVG.SvgConditionalContainer) this.b;
        int size = svgConditionalContainer.i.size();
        SVG.SvgObject svgObject = size == 0 ? null : (SVG.SvgObject) svgConditionalContainer.i.get(size - 1);
        if (svgObject instanceof SVG.TextSequence) {
            SVG.TextSequence textSequence = (SVG.TextSequence) svgObject;
            textSequence.c = l.p(new StringBuilder(), textSequence.c, str);
        } else {
            SVG.SvgContainer svgContainer = this.b;
            SVG.TextSequence textSequence2 = new SVG.TextSequence();
            textSequence2.c = str;
            svgContainer.e(textSequence2);
        }
    }

    public final void c(String str, String str2, String str3) {
        if (this.c) {
            int i = this.d - 1;
            this.d = i;
            if (i == 0) {
                this.c = false;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            SVGElem sVGElem = (SVGElem) SVGElem.j.get(str2);
            if (sVGElem == null) {
                sVGElem = SVGElem.i;
            }
            switch (sVGElem.ordinal()) {
                case 0:
                case 3:
                case 4:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                case 17:
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                case 20:
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                case 24:
                case 25:
                case 28:
                case 29:
                case 30:
                    this.b = ((SVG.SvgObject) this.b).b;
                    break;
                case 5:
                case 26:
                    this.e = false;
                    if (this.g != null) {
                        SVGElem sVGElem2 = this.f;
                        if (sVGElem2 == SVGElem.h || sVGElem2 == SVGElem.f) {
                            this.a.getClass();
                        }
                        this.g.setLength(0);
                    }
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    StringBuilder sb = this.i;
                    if (sb != null) {
                        this.h = false;
                        String string = sb.toString();
                        CSSParser cSSParser = new CSSParser(CSSParser.Source.f);
                        SVG svg = this.a;
                        CSSParser.CSSTextScanner cSSTextScanner = new CSSParser.CSSTextScanner(string);
                        cSSTextScanner.q();
                        svg.b.b(cSSParser.e(cSSTextScanner));
                        this.i.setLength(0);
                    }
                    break;
            }
        }
    }

    public final SVG f(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            C(inputStream);
            return this.a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class XPPAttributesWrapper implements Attributes {
        public XmlPullParser a;

        @Override // org.xml.sax.Attributes
        public final int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public final int getLength() {
            return this.a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public final String getLocalName(int i) {
            return this.a.getAttributeName(i);
        }

        @Override // org.xml.sax.Attributes
        public final String getQName(int i) {
            XmlPullParser xmlPullParser = this.a;
            String attributeName = xmlPullParser.getAttributeName(i);
            if (xmlPullParser.getAttributePrefix(i) == null) {
                return attributeName;
            }
            return xmlPullParser.getAttributePrefix(i) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public final String getType(int i) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getURI(int i) {
            return this.a.getAttributeNamespace(i);
        }

        @Override // org.xml.sax.Attributes
        public final String getValue(int i) {
            return this.a.getAttributeValue(i);
        }

        @Override // org.xml.sax.Attributes
        public final int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public final String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getValue(String str) {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class SAXHandler extends DefaultHandler2 {
        public SAXHandler() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void characters(char[] cArr, int i, int i2) {
            SVGParser.this.G(new String(cArr, i, i2));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endElement(String str, String str2, String str3) {
            SVGParser.this.c(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void processingInstruction(String str, String str2) {
            SVGParser.z(new TextScanner(str2));
            str.equals("xml-stylesheet");
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startDocument() {
            SVGParser.this.E();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
            SVGParser.this.F(str, str2, str3, attributes);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endDocument() {
        }
    }
}
