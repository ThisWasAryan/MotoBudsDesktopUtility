package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'm' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/metrics/Attributes;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class Attributes {
    public static final Attributes A;
    public static final Attributes A0;
    public static final Attributes B;
    public static final Attributes B0;
    public static final Attributes C;
    public static final Attributes C0;
    public static final Attributes D;
    public static final Attributes D0;
    public static final Attributes E;
    public static final Attributes E0;
    public static final Attributes F;
    public static final Attributes F0;
    public static final Attributes G;
    public static final Attributes G0;
    public static final Attributes H;
    public static final Attributes H0;
    public static final Attributes I;
    public static final Attributes I0;
    public static final Attributes J;
    public static final Attributes J0;
    public static final Attributes K;
    public static final Attributes K0;
    public static final Attributes L;
    public static final Attributes L0;
    public static final Attributes M;
    public static final Attributes M0;
    public static final Attributes N;
    public static final Attributes N0;
    public static final Attributes O;
    public static final Attributes O0;
    public static final Attributes P;
    public static final Attributes P0;
    public static final Attributes Q;
    public static final Attributes Q0;
    public static final Attributes R;
    public static final Attributes R0;
    public static final Attributes S;
    public static final Attributes S0;
    public static final Attributes T;
    public static final Attributes T0;
    public static final Attributes U;
    public static final Attributes U0;
    public static final Attributes V;
    public static final /* synthetic */ Attributes[] V0;
    public static final Attributes W;
    public static final /* synthetic */ EnumEntries W0;
    public static final Attributes X;
    public static final Attributes Y;
    public static final Attributes Z;
    public static final Attributes a0;
    public static final Attributes b0;
    public static final Attributes c0;
    public static final Attributes d0;
    public static final Attributes e0;
    public static final Attributes f0;
    public static final Attributes g0;
    public static final Attributes h0;
    public static final Attributes i0;
    public static final Attributes j0;
    public static final Attributes k0;
    public static final Companion l;
    public static final Attributes l0;
    public static final Attributes m;
    public static final Attributes m0;
    public static final Attributes n;
    public static final Attributes n0;
    public static final Attributes o;
    public static final Attributes o0;
    public static final Attributes p;
    public static final Attributes p0;
    public static final Attributes q;
    public static final Attributes q0;
    public static final Attributes r;
    public static final Attributes r0;
    public static final Attributes s;
    public static final Attributes s0;
    public static final Attributes t;
    public static final Attributes t0;
    public static final Attributes u;
    public static final Attributes u0;
    public static final Attributes v;
    public static final Attributes v0;
    public static final Attributes w;
    public static final Attributes w0;
    public static final Attributes x;
    public static final Attributes x0;
    public static final Attributes y;
    public static final Attributes y0;
    public static final Attributes z;
    public static final Attributes z0;
    public final String f;
    public final TYPE g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/buds/core/metrics/Attributes$Companion;", "", "", "TAG", "Ljava/lang/String;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static boolean a(Attributes attributes, Integer num) {
            attributes.getClass();
            return attributes.g == TYPE.f && num.intValue() >= attributes.h && num.intValue() <= attributes.i;
        }

        public static boolean b(Attributes attributes, String str) {
            attributes.getClass();
            return attributes.g == TYPE.g && str != null && str.length() != 0 && str.length() >= attributes.j && str.length() <= attributes.k;
        }
    }

    static {
        TYPE type = TYPE.f;
        CATEGORY[] categoryArr = CATEGORY.f;
        Attributes attributes = new Attributes("APP_USED", 0, "app_used", type, 1, 0, 104);
        m = attributes;
        Attributes attributes2 = new Attributes("PERMISSION", 1, "perm", type, 1, 0, 104);
        n = attributes2;
        Attributes attributes3 = new Attributes("DEVICE_TYPE", 2, "device_type", type, 2, 0, 104);
        o = attributes3;
        TYPE type2 = TYPE.g;
        CATEGORY[] categoryArr2 = CATEGORY.f;
        Attributes attributes4 = new Attributes("BUD_MODEL", 3, "bud_model", type2, 0, 20, 56);
        p = attributes4;
        Attributes attributes5 = new Attributes("BUD_COLOR", 4, "bud_color", type2, 0, 50, 56);
        q = attributes5;
        Attributes attributes6 = new Attributes("NOISE_CTRL", 5, "noise_ctrl", type, 2, 0, 104);
        r = attributes6;
        Attributes attributes7 = new Attributes("DBTAP_R", 6, "dbtap_r", type, 1, 0, 104);
        s = attributes7;
        Attributes attributes8 = new Attributes("DBTAP_L", 7, "dbtap_l", type, 1, 0, 104);
        t = attributes8;
        Attributes attributes9 = new Attributes("DBTAP_R_A", 8, "dbtap_r_a", type, 15, 0, 104);
        u = attributes9;
        Attributes attributes10 = new Attributes("DBTAP_L_A", 9, "dbtap_l_a", type, 15, 0, 104);
        v = attributes10;
        Attributes attributes11 = new Attributes("TRPTAP_R", 10, "trptap_r", type, 15, 0, 104);
        w = attributes11;
        Attributes attributes12 = new Attributes("TRPTAP_L", 11, "trptap_l", type, 15, 0, 104);
        x = attributes12;
        Attributes attributes13 = new Attributes("TRPTAP_R_A", 12, "trptap_r_a", type, 15, 0, 104);
        y = attributes13;
        Attributes attributes14 = new Attributes("TRPTAP_L_A", 13, "trptap_l_a", type, 15, 0, 104);
        z = attributes14;
        Attributes attributes15 = new Attributes("LGTAP_R", 14, "lgtap_r", type, 15, 0, 104);
        A = attributes15;
        Attributes attributes16 = new Attributes("LGTAP_L", 15, "lgtap_l", type, 15, 0, 104);
        B = attributes16;
        Attributes attributes17 = new Attributes("LGTAP_R_A", 16, "lgtap_r_a", type, 15, 0, 104);
        C = attributes17;
        Attributes attributes18 = new Attributes("LGTAP_L_A", 17, "lgtap_l_a", type, 15, 0, 104);
        D = attributes18;
        Attributes attributes19 = new Attributes("TUT", 18, "tut", type, 100, 0, 96);
        E = attributes19;
        Attributes attributes20 = new Attributes("DUAL_CN", 19, "dual_cn", type, 1, 0, 104);
        F = attributes20;
        Attributes attributes21 = new Attributes("FIT", 20, "fit", type, 100, 0, 96);
        G = attributes21;
        Attributes attributes22 = new Attributes("IN_EAR", 21, "in_ear", type, 1, 0, 104);
        H = attributes22;
        Attributes attributes23 = new Attributes("HI_RES", 22, "hi_res", type, 1, 0, 104);
        I = attributes23;
        Attributes attributes24 = new Attributes("SPA_AUD_SUP", 23, "spa_aud_sup", type, 1, 0, 104);
        J = attributes24;
        Attributes attributes25 = new Attributes("SPA_AUD", 24, "spa_aud", type, 1, 0, 104);
        K = attributes25;
        Attributes attributes26 = new Attributes("GAME", 25, "game", type, 1, 0, 104);
        L = attributes26;
        Attributes attributes27 = new Attributes("FIRMWARE", 26, "firmware", type2, 0, 20, 56);
        M = attributes27;
        Attributes attributes28 = new Attributes("BUD_ADDR", 27, "bud_addr", type2, 0, 30, 56);
        N = attributes28;
        Attributes attributes29 = new Attributes("RING", 28, "ring", type, 100, 0, 96);
        O = attributes29;
        Attributes attributes30 = new Attributes("ADPT_HEAR_SUP", 29, "adpt_hear_sup", type, 1, 0, 104);
        P = attributes30;
        Attributes attributes31 = new Attributes("ADPT_HEAR", 30, "adpt_hear", type, 1, 0, 104);
        Q = attributes31;
        Attributes attributes32 = new Attributes("HOME_WGT_USES", 31, "home_wgt_uses", type, 100, 0, 96);
        R = attributes32;
        Attributes attributes33 = new Attributes("CLI_WGT_USES", 32, "cli_wgt_uses", type, 100, 0, 96);
        S = attributes33;
        Attributes attributes34 = new Attributes("LE_AUD_SUP", 33, "le_aud_sup", type, 1, 0, 104);
        T = attributes34;
        Attributes attributes35 = new Attributes("LE_AUD", 34, "le_aud", type, 1, 0, 104);
        U = attributes35;
        Attributes attributes36 = new Attributes("BUD_SERIAL", 35, "bud_serial", type2, 0, 50, 56);
        V = attributes36;
        Attributes attributes37 = new Attributes("CRTK_SUP", 36, "crtk_sup", type, 1, 0, 104);
        W = attributes37;
        Attributes attributes38 = new Attributes("CRTK", 37, "crtk", type, 1, 0, 104);
        X = attributes38;
        Attributes attributes39 = new Attributes("FDBK_DLG_SEL", 38, "fdbk_dlg_sel", type, 2, 0, 104);
        Y = attributes39;
        Attributes attributes40 = new Attributes("USG_TIME", 39, "usg_time", type, 1440, 0, 96);
        Z = attributes40;
        Attributes attributes41 = new Attributes("AUTO_VOL", 40, "auto_vol", type, 1, 0, 104);
        a0 = attributes41;
        Attributes attributes42 = new Attributes("CS_REC", 41, "cs_rec", type, 1, 0, 104);
        b0 = attributes42;
        Attributes attributes43 = new Attributes("CS_REC_CNT", 42, "cs_rec_cnt", type, 100, 0, 96);
        c0 = attributes43;
        Attributes attributes44 = new Attributes("DBTAP_R_CNT", 43, "dbtap_r_cnt", type, 100, 0, 96);
        d0 = attributes44;
        Attributes attributes45 = new Attributes("DBTAP_L_CNT", 44, "dbtap_l_cnt", type, 100, 0, 96);
        e0 = attributes45;
        Attributes attributes46 = new Attributes("TRPTAP_R_CNT", 45, "trptap_r_cnt", type, 100, 0, 96);
        f0 = attributes46;
        Attributes attributes47 = new Attributes("TRPTAP_L_CNT", 46, "trptap_l_cnt", type, 100, 0, 96);
        g0 = attributes47;
        Attributes attributes48 = new Attributes("LGTAP_R_CNT", 47, "lgtap_r_cnt", type, 100, 0, 96);
        h0 = attributes48;
        Attributes attributes49 = new Attributes("LGTAP_L_CNT", 48, "lgtap_l_cnt", type, 100, 0, 96);
        i0 = attributes49;
        Attributes attributes50 = new Attributes("SLTAP_R", 49, "sltap_r", type, 1, 0, 104);
        j0 = attributes50;
        Attributes attributes51 = new Attributes("SLTAP_L", 50, "sltap_l", type, 1, 0, 104);
        k0 = attributes51;
        Attributes attributes52 = new Attributes("SLTAP_R_A", 51, "sltap_r_a", type, 255, 0, 104);
        l0 = attributes52;
        Attributes attributes53 = new Attributes("SLTAP_L_A", 52, "sltap_l_a", type, 255, 0, 104);
        m0 = attributes53;
        Attributes attributes54 = new Attributes("SLTAP_R_CNT", 53, "sltap_r_cnt", type, 100, 0, 96);
        n0 = attributes54;
        Attributes attributes55 = new Attributes("SLTAP_L_CNT", 54, "sltap_l_cnt", type, 100, 0, 96);
        o0 = attributes55;
        Attributes attributes56 = new Attributes("MUSIC_TIME", 55, "music_time", type2, 0, 50, 24);
        p0 = attributes56;
        Attributes attributes57 = new Attributes("CALL_TIME", 56, "call_time", type2, 0, 50, 24);
        q0 = attributes57;
        Attributes attributes58 = new Attributes("DUAL_CN_USAGE", 57, "dual_cn_usage", type, 1, 0, 104);
        r0 = attributes58;
        Attributes attributes59 = new Attributes("CN_DEV_TYPE", 58, "cn_dev_type", type, 3, 0, 104);
        s0 = attributes59;
        Attributes attributes60 = new Attributes("MOTO_AI_SUP", 59, "moto_ai_sup", type, 3, 0, 104);
        t0 = attributes60;
        Attributes attributes61 = new Attributes("VOL_BOOST", 60, "vol_boost", type, 1, 0, 104);
        u0 = attributes61;
        Attributes attributes62 = new Attributes("VOL_BOOST_SUP", 61, "vol_boost_sup", type, 1, 0, 104);
        v0 = attributes62;
        Attributes attributes63 = new Attributes("NOD_GES_SUP", 62, "nod_ges_sup", type, 1, 0, 104);
        w0 = attributes63;
        Attributes attributes64 = new Attributes("NOD_GES", 63, "up_down_ges", type, 1, 0, 104);
        x0 = attributes64;
        Attributes attributes65 = new Attributes("SHAKE_GES", 64, "side_side_ges", type, 1, 0, 104);
        y0 = attributes65;
        Attributes attributes66 = new Attributes("NOD_GES_CNT", 65, "nod_ges_cnt", type, 100, 0, 96);
        z0 = attributes66;
        Attributes attributes67 = new Attributes("SHAKE_GES_CNT", 66, "shake_ges_cnt", type, 100, 0, 96);
        A0 = attributes67;
        Attributes attributes68 = new Attributes("FMD_DP_SUP", 67, "fmd_dp_sup", type, 1, 0, 104);
        B0 = attributes68;
        Attributes attributes69 = new Attributes("FMD_DP_CNT", 68, "fmd_dp_cnt", type, 100, 0, 96);
        C0 = attributes69;
        Attributes attributes70 = new Attributes("IN_APP_PAIR", 69, "in_app_pair", type, 20, 0, 96);
        D0 = attributes70;
        Attributes attributes71 = new Attributes("PAIR_COUNT", 70, "pair_count", type, 100, 0, 96);
        E0 = attributes71;
        Attributes attributes72 = new Attributes("BASS_EN", 71, "bass_en", type, 1, 0, 104);
        F0 = attributes72;
        Attributes attributes73 = new Attributes("LIV_TRNSLTE", 72, "liv_trnslte", type, 1, 0, 104);
        G0 = attributes73;
        Attributes attributes74 = new Attributes("SND_RECG", 73, "snd_recg", type, 1, 0, 104);
        H0 = attributes74;
        Attributes attributes75 = new Attributes("AUD_SHR_HOST_CNT", 74, "aud_shr_host_cnt", type, 200, 0, 96);
        I0 = attributes75;
        Attributes attributes76 = new Attributes("AUD_SHR_JOIN_CNT", 75, "aud_shr_join_cnt", type, 200, 0, 96);
        J0 = attributes76;
        Attributes attributes77 = new Attributes("SET_CMP", 76, "set_cmp", type, 1, 0, 104);
        K0 = attributes77;
        Attributes attributes78 = new Attributes("CONV_AWARE", 77, "conv_aware", type, 1, 0, 104);
        L0 = attributes78;
        Attributes attributes79 = new Attributes("BOOST_VOICE", 78, "boost_voice", type, 1, 0, 104);
        M0 = attributes79;
        Attributes attributes80 = new Attributes("MAX_VOL_PROT", 79, "max_vol_prot", type, 1, 0, 104);
        N0 = attributes80;
        Attributes attributes81 = new Attributes("LEAK_COMP", 80, "leak_comp", type, 1, 0, 104);
        O0 = attributes81;
        Attributes attributes82 = new Attributes("AMBIENT_SND", 81, "ambient_snd", type, 1, 0, 104);
        P0 = attributes82;
        Attributes attributes83 = new Attributes("SESS_CNT", 82, "sess_cnt", type, 100, 0, 104);
        Q0 = attributes83;
        Attributes attributes84 = new Attributes("SESS_DUR", 83, "sess_dur", type, 86400, 0, 104);
        R0 = attributes84;
        Attributes attributes85 = new Attributes("ONB_STEP", 84, "onb_step", type, 5, 0, 96);
        S0 = attributes85;
        Attributes attributes86 = new Attributes("SCRN_VIEW", 85, "scrn_view", type2, 0, 10000, 56);
        T0 = attributes86;
        Attributes attributes87 = new Attributes("GEMINI_ACTION", 86, "gemini_action", type2, 0, 10000, 24);
        U0 = attributes87;
        Attributes[] attributesArr = {attributes, attributes2, attributes3, attributes4, attributes5, attributes6, attributes7, attributes8, attributes9, attributes10, attributes11, attributes12, attributes13, attributes14, attributes15, attributes16, attributes17, attributes18, attributes19, attributes20, attributes21, attributes22, attributes23, attributes24, attributes25, attributes26, attributes27, attributes28, attributes29, attributes30, attributes31, attributes32, attributes33, attributes34, attributes35, attributes36, attributes37, attributes38, attributes39, attributes40, attributes41, attributes42, attributes43, attributes44, attributes45, attributes46, attributes47, attributes48, attributes49, attributes50, attributes51, attributes52, attributes53, attributes54, attributes55, attributes56, attributes57, attributes58, attributes59, attributes60, attributes61, attributes62, attributes63, attributes64, attributes65, attributes66, attributes67, attributes68, attributes69, attributes70, attributes71, attributes72, attributes73, attributes74, attributes75, attributes76, attributes77, attributes78, attributes79, attributes80, attributes81, attributes82, attributes83, attributes84, attributes85, attributes86, attributes87};
        V0 = attributesArr;
        W0 = EnumEntriesKt.a(attributesArr);
        l = new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Attributes(String str, int i, String str2, TYPE type, int i2, int i3, int i4) {
        super(str, i);
        int i5 = (i4 & 8) != 0 ? 0 : 1;
        i2 = (i4 & 16) != 0 ? Integer.MAX_VALUE : i2;
        int i6 = (i4 & 32) != 0 ? 0 : 1;
        i3 = (i4 & 64) != 0 ? Integer.MAX_VALUE : i3;
        this.f = str2;
        this.g = type;
        this.h = i5;
        this.i = i2;
        this.j = i6;
        this.k = i3;
    }

    public static Attributes valueOf(String str) {
        return (Attributes) Enum.valueOf(Attributes.class, str);
    }

    public static Attributes[] values() {
        return (Attributes[]) V0.clone();
    }
}
