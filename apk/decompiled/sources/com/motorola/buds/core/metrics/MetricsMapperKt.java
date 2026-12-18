package com.motorola.buds.core.metrics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.BudsMetrics;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.buds.core.utils.DeviceTypeUtilKt;
import com.motorola.buds.core.utils.MotoAiUtilKt;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.buds.core.utils.PlatformContextHolder;
import defpackage.wa;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.datetime.Clock;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"buds-core_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsMapperKt {
    public static final String a(Attributes attributes) {
        return attributes.f;
    }

    public static final void b(Attributes attributes, Integer num, LinkedHashMap linkedHashMap) {
        if (num == null || num.intValue() == -1) {
            return;
        }
        int i = num.intValue() > 0 ? 1 : 0;
        Attributes.Companion companion = Attributes.l;
        Integer numValueOf = Integer.valueOf(i);
        companion.getClass();
        if (Attributes.Companion.a(attributes, numValueOf)) {
            linkedHashMap.put(attributes.f, Integer.valueOf(i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x0209  */
    /* JADX WARN: Code duplicated, block: B:109:0x0215  */
    /* JADX WARN: Code duplicated, block: B:111:0x0221  */
    /* JADX WARN: Code duplicated, block: B:118:0x0241  */
    /* JADX WARN: Code duplicated, block: B:125:0x0261  */
    /* JADX WARN: Code duplicated, block: B:128:0x027c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:133:0x0294  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:146:0x0308  */
    /* JADX WARN: Code duplicated, block: B:152:0x0326  */
    /* JADX WARN: Code duplicated, block: B:158:0x0344  */
    /* JADX WARN: Code duplicated, block: B:164:0x0362  */
    /* JADX WARN: Code duplicated, block: B:170:0x0380  */
    /* JADX WARN: Code duplicated, block: B:173:0x038e  */
    /* JADX WARN: Code duplicated, block: B:175:0x039a  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:180:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:187:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:194:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:201:0x0410  */
    /* JADX WARN: Code duplicated, block: B:208:0x042f  */
    /* JADX WARN: Code duplicated, block: B:215:0x044e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0459  */
    /* JADX WARN: Code duplicated, block: B:219:0x0465  */
    /* JADX WARN: Code duplicated, block: B:221:0x0470  */
    /* JADX WARN: Code duplicated, block: B:223:0x047c  */
    /* JADX WARN: Code duplicated, block: B:225:0x0487  */
    /* JADX WARN: Code duplicated, block: B:227:0x0493  */
    /* JADX WARN: Code duplicated, block: B:230:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:232:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:235:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:237:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:240:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:242:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:245:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:247:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:250:0x050c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0518  */
    /* JADX WARN: Code duplicated, block: B:255:0x0527  */
    /* JADX WARN: Code duplicated, block: B:257:0x0533  */
    /* JADX WARN: Code duplicated, block: B:260:0x0542  */
    /* JADX WARN: Code duplicated, block: B:262:0x054e  */
    /* JADX WARN: Code duplicated, block: B:265:0x055d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0569  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:270:0x057a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0586  */
    /* JADX WARN: Code duplicated, block: B:275:0x0597  */
    /* JADX WARN: Code duplicated, block: B:277:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:280:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:282:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:286:0x05da  */
    /* JADX WARN: Code duplicated, block: B:293:0x0602  */
    /* JADX WARN: Code duplicated, block: B:294:0x0604  */
    /* JADX WARN: Code duplicated, block: B:296:0x0610  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:300:0x0623  */
    /* JADX WARN: Code duplicated, block: B:302:0x0635  */
    /* JADX WARN: Code duplicated, block: B:308:0x0663 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:309:0x0665  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:310:0x0675  */
    /* JADX WARN: Code duplicated, block: B:312:0x0679  */
    /* JADX WARN: Code duplicated, block: B:313:0x067e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0685  */
    /* JADX WARN: Code duplicated, block: B:318:0x0692  */
    /* JADX WARN: Code duplicated, block: B:324:0x06b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:326:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:328:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:331:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:333:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:336:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:338:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:341:0x0710  */
    /* JADX WARN: Code duplicated, block: B:343:0x0721  */
    /* JADX WARN: Code duplicated, block: B:346:0x0733  */
    /* JADX WARN: Code duplicated, block: B:348:0x0744  */
    /* JADX WARN: Code duplicated, block: B:351:0x0756  */
    /* JADX WARN: Code duplicated, block: B:353:0x0767  */
    /* JADX WARN: Code duplicated, block: B:356:0x0779  */
    /* JADX WARN: Code duplicated, block: B:358:0x078a  */
    /* JADX WARN: Code duplicated, block: B:365:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:368:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:371:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:373:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:376:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:378:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:381:0x0805  */
    /* JADX WARN: Code duplicated, block: B:383:0x0811  */
    /* JADX WARN: Code duplicated, block: B:386:0x0822  */
    /* JADX WARN: Code duplicated, block: B:388:0x082e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:391:0x083f  */
    /* JADX WARN: Code duplicated, block: B:393:0x084b  */
    /* JADX WARN: Code duplicated, block: B:396:0x0866  */
    /* JADX WARN: Code duplicated, block: B:402:0x0877  */
    /* JADX WARN: Code duplicated, block: B:405:0x0884  */
    /* JADX WARN: Code duplicated, block: B:409:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:412:0x08b9 A[Catch: Exception -> 0x08bd, TRY_LEAVE, TryCatch #0 {Exception -> 0x08bd, blocks: (B:410:0x08b5, B:412:0x08b9, B:422:0x08d1, B:426:0x08d8, B:429:0x08e0, B:431:0x08e6, B:434:0x08ee, B:436:0x08f9, B:438:0x0901, B:440:0x0905, B:443:0x090c, B:421:0x08cb, B:418:0x08c5), top: B:519:0x08b5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:416:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:424:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:425:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:428:0x08de  */
    /* JADX WARN: Code duplicated, block: B:429:0x08e0 A[Catch: Exception -> 0x08bd, PHI: r0
  0x08e0: PHI (r0v69 android.content.Context) = (r0v62 android.content.Context), (r0v67 android.content.Context) binds: [B:417:0x08c3, B:427:0x08dc] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x08bd, blocks: (B:410:0x08b5, B:412:0x08b9, B:422:0x08d1, B:426:0x08d8, B:429:0x08e0, B:431:0x08e6, B:434:0x08ee, B:436:0x08f9, B:438:0x0901, B:440:0x0905, B:443:0x090c, B:421:0x08cb, B:418:0x08c5), top: B:519:0x08b5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:431:0x08e6 A[Catch: Exception -> 0x08bd, TryCatch #0 {Exception -> 0x08bd, blocks: (B:410:0x08b5, B:412:0x08b9, B:422:0x08d1, B:426:0x08d8, B:429:0x08e0, B:431:0x08e6, B:434:0x08ee, B:436:0x08f9, B:438:0x0901, B:440:0x0905, B:443:0x090c, B:421:0x08cb, B:418:0x08c5), top: B:519:0x08b5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:433:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:434:0x08ee A[Catch: Exception -> 0x08bd, TryCatch #0 {Exception -> 0x08bd, blocks: (B:410:0x08b5, B:412:0x08b9, B:422:0x08d1, B:426:0x08d8, B:429:0x08e0, B:431:0x08e6, B:434:0x08ee, B:436:0x08f9, B:438:0x0901, B:440:0x0905, B:443:0x090c, B:421:0x08cb, B:418:0x08c5), top: B:519:0x08b5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:436:0x08f9 A[Catch: Exception -> 0x08bd, TryCatch #0 {Exception -> 0x08bd, blocks: (B:410:0x08b5, B:412:0x08b9, B:422:0x08d1, B:426:0x08d8, B:429:0x08e0, B:431:0x08e6, B:434:0x08ee, B:436:0x08f9, B:438:0x0901, B:440:0x0905, B:443:0x090c, B:421:0x08cb, B:418:0x08c5), top: B:519:0x08b5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:440:0x0905 A[Catch: Exception -> 0x08bd, TryCatch #0 {Exception -> 0x08bd, blocks: (B:410:0x08b5, B:412:0x08b9, B:422:0x08d1, B:426:0x08d8, B:429:0x08e0, B:431:0x08e6, B:434:0x08ee, B:436:0x08f9, B:438:0x0901, B:440:0x0905, B:443:0x090c, B:421:0x08cb, B:418:0x08c5), top: B:519:0x08b5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:446:0x091d A[PHI: r8
  0x091d: PHI (r8v30 int) = (r8v29 int), (r8v31 int), (r8v31 int), (r8v31 int) binds: [B:450:0x092f, B:439:0x0903, B:444:0x091a, B:442:0x090b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:448:0x0921  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:456:0x0946  */
    /* JADX WARN: Code duplicated, block: B:459:0x0956  */
    /* JADX WARN: Code duplicated, block: B:461:0x0962  */
    /* JADX WARN: Code duplicated, block: B:464:0x097b  */
    /* JADX WARN: Code duplicated, block: B:467:0x098b  */
    /* JADX WARN: Code duplicated, block: B:469:0x0997  */
    /* JADX WARN: Code duplicated, block: B:472:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:474:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:477:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:479:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:482:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:484:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:487:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:489:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:492:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:494:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:499:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:509:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:516:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:521:0x08c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:63:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143  */
    /* JADX WARN: Code duplicated, block: B:69:0x0145  */
    /* JADX WARN: Code duplicated, block: B:72:0x0152  */
    /* JADX WARN: Code duplicated, block: B:75:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175  */
    /* JADX WARN: Code duplicated, block: B:81:0x0181  */
    /* JADX WARN: Code duplicated, block: B:83:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0198  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01af  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc  */
    /* JADX WARN: Instruction removed from duplicated block: B:309:0x0665, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:325:0x06b6, please report this as an issue */
    public static final String c(BudsMetrics budsMetrics, List list, int i, Object obj) {
        String str;
        int i2;
        Attributes attributes;
        int i3;
        Integer numValueOf;
        Context context;
        boolean zA;
        Attributes attributes2;
        int iA;
        String str2;
        Attributes attributes3;
        Attributes attributes4;
        String str3;
        String str4;
        Attributes attributes5;
        int i4;
        int i5;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        boolean zEquals;
        Attributes attributes6;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Iterator it;
        long j;
        long j2;
        int i17;
        String strE;
        int i18;
        String strE2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Attributes attributes7;
        Integer numValueOf2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z;
        Attributes attributes8;
        boolean zA2;
        Attributes attributes9;
        int i32;
        Attributes attributes10;
        boolean z2;
        Attributes attributes11;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        String str5;
        Attributes attributes12;
        Attributes attributes13;
        Attributes attributes14;
        Attributes attributes15;
        Attributes attributes16;
        Attributes attributes17;
        Attributes attributes18;
        Attributes attributes19;
        Attributes attributes20;
        Attributes attributes21;
        Attributes attributes22;
        Context context2;
        Object failure;
        int i42;
        String str6;
        String lowerCase;
        int i43;
        Attributes attributes23;
        Attributes attributes24;
        Attributes attributes25;
        Attributes attributes26;
        Attributes attributes27;
        Attributes attributes28;
        Attributes attributes29;
        Integer numValueOf3;
        Attributes attributes30;
        Integer numValueOf4;
        Attributes attributes31;
        Integer numValueOf5;
        Attributes attributes32;
        Integer numValueOf6;
        Attributes attributes33;
        Integer numValueOf7;
        Attributes attributes34;
        int i44;
        Attributes attributes35;
        int i45;
        Attributes attributes36;
        int i46;
        Integer numValueOf8;
        BudsUsageEntity budsUsageEntity;
        long disconnectedAt;
        Attributes attributes37;
        Attributes attributes38;
        Attributes attributes39;
        Attributes attributes40;
        Attributes attributes41;
        Attributes attributes42;
        Attributes attributes43;
        Attributes attributes44;
        Attributes attributes45;
        Attributes attributes46;
        Attributes attributes47;
        Attributes attributes48;
        Attributes attributes49;
        Attributes attributes50;
        int iIntValue;
        Attributes attributes51;
        int iIntValue2;
        Attributes attributes52;
        int iIntValue3;
        Attributes attributes53;
        int iIntValue4;
        Attributes attributes54;
        int iIntValue5;
        Attributes attributes55;
        Attributes attributes56;
        Attributes attributes57;
        int iIntValue6;
        Attributes attributes58;
        int iIntValue7;
        Attributes attributes59;
        int iIntValue8;
        Attributes attributes60;
        int iIntValue9;
        Attributes attributes61;
        int iIntValue10;
        Attributes attributes62;
        int iIntValue11;
        Attributes attributes63;
        Attributes attributes64;
        int iIntValue12;
        Attributes attributes65;
        int iIntValue13;
        Attributes attributes66;
        Attributes attributes67;
        int iIntValue14;
        Attributes attributes68;
        int iIntValue15;
        Attributes attributes69;
        int iIntValue16;
        Attributes attributes70;
        Attributes attributes71;
        Attributes attributes72;
        Attributes attributes73;
        Attributes attributes74;
        Attributes attributes75;
        Attributes attributes76;
        Attributes attributes77;
        Attributes attributes78;
        boolean z3;
        SharedPreferences sharedPreferences;
        budsMetrics.getClass();
        int i47 = budsMetrics.K;
        int i48 = budsMetrics.J;
        int i49 = budsMetrics.R;
        Integer num11 = budsMetrics.k;
        Integer num12 = budsMetrics.j;
        Integer num13 = budsMetrics.i;
        Integer num14 = budsMetrics.h;
        Integer num15 = budsMetrics.g;
        Integer num16 = budsMetrics.f;
        int i50 = budsMetrics.z;
        int i51 = budsMetrics.p;
        int i52 = budsMetrics.q;
        int i53 = budsMetrics.o;
        int i54 = budsMetrics.n;
        int i55 = budsMetrics.m;
        String str7 = budsMetrics.a;
        String str8 = budsMetrics.r;
        int i56 = budsMetrics.I;
        int i57 = budsMetrics.H;
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj2 = null;
        try {
            try {
                Context context3 = obj instanceof Context ? (Context) obj : null;
                if (context3 != null) {
                    z3 = false;
                    sharedPreferences = context3.getSharedPreferences("settings_pref", 0);
                } else {
                    z3 = false;
                    sharedPreferences = null;
                }
                if (sharedPreferences != null) {
                    str = "settings_pref";
                    try {
                        i2 = sharedPreferences.getBoolean("app_used", z3) ? 1 : 0;
                    } catch (Exception e) {
                        e = e;
                        Log.e("AppUsedUtils", "Failed to get app_used preference", e);
                    }
                    Attributes.Companion companion = Attributes.l;
                    attributes = Attributes.m;
                    i3 = i2;
                    numValueOf = Integer.valueOf(i3);
                    companion.getClass();
                    if (Attributes.Companion.a(attributes, numValueOf)) {
                        linkedHashMap.put(attributes.f, Integer.valueOf(i3));
                    }
                    if (obj instanceof Context) {
                        context = (Context) obj;
                    } else {
                        context = null;
                    }
                    zA = new PermissionUtils(context).a(PermissionUtils.b);
                    attributes2 = Attributes.n;
                    if (Attributes.Companion.a(attributes2, Integer.valueOf(zA ? 1 : 0))) {
                        linkedHashMap.put(attributes2.f, Integer.valueOf(zA ? 1 : 0));
                    }
                    iA = DeviceTypeUtilKt.a();
                    if (iA != -1) {
                        attributes78 = Attributes.o;
                        if (Attributes.Companion.a(attributes78, Integer.valueOf(iA))) {
                            linkedHashMap.put(attributes78.f, Integer.valueOf(iA));
                        }
                    }
                    str2 = budsMetrics.b;
                    str2.getClass();
                    attributes3 = Attributes.p;
                    if (Attributes.Companion.b(attributes3, str2)) {
                        linkedHashMap.put(attributes3.f, str2);
                    }
                    attributes4 = Attributes.q;
                    if (Attributes.Companion.b(attributes4, str8)) {
                        linkedHashMap.put(attributes4.f, str8);
                    }
                    str3 = budsMetrics.d;
                    if (str3 != null) {
                        attributes77 = Attributes.V;
                        if (Attributes.Companion.b(attributes77, str3)) {
                            linkedHashMap.put(attributes77.f, str3);
                        }
                    }
                    str4 = budsMetrics.c;
                    if (str4 != null) {
                        attributes76 = Attributes.M;
                        if (Attributes.Companion.b(attributes76, str4)) {
                            linkedHashMap.put(attributes76.f, str4);
                        }
                    }
                    attributes5 = Attributes.N;
                    if (Attributes.Companion.b(attributes5, str7)) {
                        linkedHashMap.put(attributes5.f, str7);
                    }
                    i4 = budsMetrics.e;
                    i5 = -1;
                    if (i4 != -1) {
                        if (i4 != 0) {
                            i4 = 0;
                        } else if (i4 == 1) {
                            i4 = 1;
                        } else if (i4 != 2) {
                            i4 = 2;
                        } else if (i4 == 4) {
                            i4 = 1;
                        }
                        attributes75 = Attributes.r;
                        if (Attributes.Companion.a(attributes75, Integer.valueOf(i4))) {
                            linkedHashMap.put(attributes75.f, Integer.valueOf(i4));
                        }
                        i5 = -1;
                    }
                    if (i55 != i5) {
                        attributes74 = Attributes.H;
                        if (Attributes.Companion.a(attributes74, Integer.valueOf(i55))) {
                            linkedHashMap.put(attributes74.f, Integer.valueOf(i55));
                        }
                    }
                    if (i54 != i5) {
                        attributes73 = Attributes.I;
                        if (Attributes.Companion.a(attributes73, Integer.valueOf(i54))) {
                            linkedHashMap.put(attributes73.f, Integer.valueOf(i54));
                        }
                    }
                    if (i53 != i5) {
                        attributes72 = Attributes.L;
                        if (Attributes.Companion.a(attributes72, Integer.valueOf(i53))) {
                            linkedHashMap.put(attributes72.f, Integer.valueOf(i53));
                        }
                    }
                    if (i52 != i5) {
                        attributes71 = Attributes.F;
                        if (Attributes.Companion.a(attributes71, Integer.valueOf(i52))) {
                            linkedHashMap.put(attributes71.f, Integer.valueOf(i52));
                        }
                    }
                    num = budsMetrics.y;
                    if (num != null) {
                        iIntValue16 = num.intValue();
                        attributes70 = Attributes.J;
                        if (Attributes.Companion.a(attributes70, Integer.valueOf(iIntValue16))) {
                            linkedHashMap.put(attributes70.f, Integer.valueOf(iIntValue16));
                        }
                    }
                    num2 = budsMetrics.x;
                    if (num2 != null && (iIntValue15 = num2.intValue()) != -1) {
                        attributes69 = Attributes.K;
                        if (Attributes.Companion.a(attributes69, Integer.valueOf(iIntValue15))) {
                            linkedHashMap.put(attributes69.f, Integer.valueOf(iIntValue15));
                        }
                    }
                    num3 = budsMetrics.A;
                    if (num3 != null) {
                        iIntValue14 = num3.intValue();
                        attributes68 = Attributes.T;
                        if (Attributes.Companion.a(attributes68, Integer.valueOf(iIntValue14))) {
                            linkedHashMap.put(attributes68.f, Integer.valueOf(iIntValue14));
                        }
                    }
                    if (i51 != -1) {
                        attributes67 = Attributes.U;
                        if (Attributes.Companion.a(attributes67, Integer.valueOf(i51))) {
                            linkedHashMap.put(attributes67.f, Integer.valueOf(i51));
                        }
                    }
                    num4 = budsMetrics.C;
                    if (num4 != null && (iIntValue13 = num4.intValue()) != -1) {
                        attributes66 = Attributes.W;
                        if (Attributes.Companion.a(attributes66, Integer.valueOf(iIntValue13))) {
                            linkedHashMap.put(attributes66.f, Integer.valueOf(iIntValue13));
                        }
                    }
                    num5 = budsMetrics.B;
                    if (num5 != null && (iIntValue12 = num5.intValue()) != -1) {
                        attributes65 = Attributes.X;
                        if (Attributes.Companion.a(attributes65, Integer.valueOf(iIntValue12))) {
                            linkedHashMap.put(attributes65.f, Integer.valueOf(iIntValue12));
                        }
                    }
                    zEquals = str2.equals("XT2443-1");
                    attributes6 = Attributes.P;
                    if (Attributes.Companion.a(attributes6, Integer.valueOf(zEquals ? 1 : 0))) {
                        linkedHashMap.put(attributes6.f, Integer.valueOf(zEquals ? 1 : 0));
                    }
                    if (i50 != -1) {
                        attributes64 = Attributes.Q;
                        if (Attributes.Companion.a(attributes64, Integer.valueOf(i50))) {
                            linkedHashMap.put(attributes64.f, Integer.valueOf(i50));
                        }
                    }
                    b(Attributes.t, num16, linkedHashMap);
                    b(Attributes.s, num15, linkedHashMap);
                    b(Attributes.x, num14, linkedHashMap);
                    b(Attributes.w, num13, linkedHashMap);
                    b(Attributes.B, num12, linkedHashMap);
                    b(Attributes.A, num11, linkedHashMap);
                    b(Attributes.k0, Integer.valueOf(i57), linkedHashMap);
                    b(Attributes.j0, Integer.valueOf(i56), linkedHashMap);
                    if (num16 != null && (iIntValue11 = num16.intValue()) != -1) {
                        attributes63 = Attributes.v;
                        if (Attributes.Companion.a(attributes63, Integer.valueOf(iIntValue11))) {
                            linkedHashMap.put(attributes63.f, Integer.valueOf(iIntValue11));
                        }
                    }
                    if (num15 != null && (iIntValue10 = num15.intValue()) != -1) {
                        attributes62 = Attributes.u;
                        if (Attributes.Companion.a(attributes62, Integer.valueOf(iIntValue10))) {
                            linkedHashMap.put(attributes62.f, Integer.valueOf(iIntValue10));
                        }
                    }
                    if (num14 != null && (iIntValue9 = num14.intValue()) != -1) {
                        attributes61 = Attributes.z;
                        if (Attributes.Companion.a(attributes61, Integer.valueOf(iIntValue9))) {
                            linkedHashMap.put(attributes61.f, Integer.valueOf(iIntValue9));
                        }
                    }
                    if (num13 != null && (iIntValue8 = num13.intValue()) != -1) {
                        attributes60 = Attributes.y;
                        if (Attributes.Companion.a(attributes60, Integer.valueOf(iIntValue8))) {
                            linkedHashMap.put(attributes60.f, Integer.valueOf(iIntValue8));
                        }
                    }
                    if (num12 != null && (iIntValue7 = num12.intValue()) != -1) {
                        attributes59 = Attributes.D;
                        if (Attributes.Companion.a(attributes59, Integer.valueOf(iIntValue7))) {
                            linkedHashMap.put(attributes59.f, Integer.valueOf(iIntValue7));
                        }
                    }
                    if (num11 != null && (iIntValue6 = num11.intValue()) != -1) {
                        attributes58 = Attributes.C;
                        if (Attributes.Companion.a(attributes58, Integer.valueOf(iIntValue6))) {
                            linkedHashMap.put(attributes58.f, Integer.valueOf(iIntValue6));
                        }
                    }
                    if (i57 != -1) {
                        attributes57 = Attributes.m0;
                        if (Attributes.Companion.a(attributes57, Integer.valueOf(i57))) {
                            linkedHashMap.put(attributes57.f, Integer.valueOf(i57));
                        }
                    }
                    if (i56 != -1) {
                        attributes56 = Attributes.l0;
                        if (Attributes.Companion.a(attributes56, Integer.valueOf(i56))) {
                            linkedHashMap.put(attributes56.f, Integer.valueOf(i56));
                        }
                    }
                    num6 = budsMetrics.s;
                    if (num6 != null && (iIntValue5 = num6.intValue()) > 0) {
                        attributes55 = Attributes.G;
                        if (Attributes.Companion.a(attributes55, Integer.valueOf(iIntValue5))) {
                            linkedHashMap.put(attributes55.f, Integer.valueOf(iIntValue5));
                        }
                    }
                    num7 = budsMetrics.t;
                    if (num7 != null && (iIntValue4 = num7.intValue()) > 0) {
                        attributes54 = Attributes.O;
                        if (Attributes.Companion.a(attributes54, Integer.valueOf(iIntValue4))) {
                            linkedHashMap.put(attributes54.f, Integer.valueOf(iIntValue4));
                        }
                    }
                    num8 = budsMetrics.u;
                    if (num8 != null && (iIntValue3 = num8.intValue()) > 0) {
                        attributes53 = Attributes.E;
                        if (Attributes.Companion.a(attributes53, Integer.valueOf(iIntValue3))) {
                            linkedHashMap.put(attributes53.f, Integer.valueOf(iIntValue3));
                        }
                    }
                    num9 = budsMetrics.v;
                    if (num9 != null && (iIntValue2 = num9.intValue()) > 0) {
                        attributes52 = Attributes.R;
                        if (Attributes.Companion.a(attributes52, Integer.valueOf(iIntValue2))) {
                            linkedHashMap.put(attributes52.f, Integer.valueOf(iIntValue2));
                        }
                    }
                    num10 = budsMetrics.w;
                    if (num10 != null && (iIntValue = num10.intValue()) > 0) {
                        attributes51 = Attributes.S;
                        if (Attributes.Companion.a(attributes51, Integer.valueOf(iIntValue))) {
                            linkedHashMap.put(attributes51.f, Integer.valueOf(iIntValue));
                        }
                    }
                    if (i49 > 0) {
                        attributes50 = Attributes.c0;
                        if (Attributes.Companion.a(attributes50, Integer.valueOf(i49))) {
                            linkedHashMap.put(attributes50.f, Integer.valueOf(i49));
                        }
                    }
                    if (i48 > 0) {
                        attributes49 = Attributes.e0;
                        if (Attributes.Companion.a(attributes49, Integer.valueOf(i48))) {
                            linkedHashMap.put(attributes49.f, Integer.valueOf(i48));
                        }
                    }
                    if (i47 > 0) {
                        attributes48 = Attributes.d0;
                        if (Attributes.Companion.a(attributes48, Integer.valueOf(i47))) {
                            linkedHashMap.put(attributes48.f, Integer.valueOf(i47));
                        }
                    }
                    i6 = budsMetrics.L;
                    if (i6 > 0) {
                        attributes47 = Attributes.g0;
                        if (Attributes.Companion.a(attributes47, Integer.valueOf(i6))) {
                            linkedHashMap.put(attributes47.f, Integer.valueOf(budsMetrics.L));
                        }
                    }
                    i7 = budsMetrics.M;
                    if (i7 > 0) {
                        attributes46 = Attributes.f0;
                        if (Attributes.Companion.a(attributes46, Integer.valueOf(i7))) {
                            linkedHashMap.put(attributes46.f, Integer.valueOf(budsMetrics.M));
                        }
                    }
                    i8 = budsMetrics.N;
                    if (i8 > 0) {
                        attributes45 = Attributes.i0;
                        if (Attributes.Companion.a(attributes45, Integer.valueOf(i8))) {
                            linkedHashMap.put(attributes45.f, Integer.valueOf(budsMetrics.N));
                        }
                    }
                    i9 = budsMetrics.O;
                    if (i9 > 0) {
                        attributes44 = Attributes.h0;
                        if (Attributes.Companion.a(attributes44, Integer.valueOf(i9))) {
                            linkedHashMap.put(attributes44.f, Integer.valueOf(budsMetrics.O));
                        }
                    }
                    i10 = budsMetrics.P;
                    if (i10 > 0) {
                        attributes43 = Attributes.o0;
                        if (Attributes.Companion.a(attributes43, Integer.valueOf(i10))) {
                            linkedHashMap.put(attributes43.f, Integer.valueOf(budsMetrics.P));
                        }
                    }
                    i11 = budsMetrics.Q;
                    if (i11 > 0) {
                        attributes42 = Attributes.n0;
                        if (Attributes.Companion.a(attributes42, Integer.valueOf(i11))) {
                            linkedHashMap.put(attributes42.f, Integer.valueOf(budsMetrics.Q));
                        }
                    }
                    i12 = budsMetrics.X;
                    if (i12 > 0) {
                        attributes41 = Attributes.z0;
                        if (Attributes.Companion.a(attributes41, Integer.valueOf(i12))) {
                            linkedHashMap.put(attributes41.f, Integer.valueOf(budsMetrics.X));
                        }
                    }
                    i13 = budsMetrics.Y;
                    if (i13 > 0) {
                        attributes40 = Attributes.A0;
                        if (Attributes.Companion.a(attributes40, Integer.valueOf(i13))) {
                            linkedHashMap.put(a(attributes40), Integer.valueOf(budsMetrics.Y));
                        }
                    }
                    i14 = budsMetrics.U;
                    if (i14 > 0) {
                        attributes39 = Attributes.C0;
                        if (Attributes.Companion.a(attributes39, Integer.valueOf(i14))) {
                            linkedHashMap.put(a(attributes39), Integer.valueOf(budsMetrics.U));
                        }
                    }
                    i15 = budsMetrics.W;
                    if (i15 > 0) {
                        attributes38 = Attributes.E0;
                        if (Attributes.Companion.a(attributes38, Integer.valueOf(i15))) {
                            linkedHashMap.put(a(attributes38), Integer.valueOf(budsMetrics.W));
                        }
                    }
                    i16 = budsMetrics.V;
                    if (i16 > 0) {
                        attributes37 = Attributes.D0;
                        if (Attributes.Companion.a(attributes37, Integer.valueOf(i16))) {
                            linkedHashMap.put(a(attributes37), Integer.valueOf(budsMetrics.V));
                        }
                    }
                    it = list.iterator();
                    j = 0;
                    while (it.hasNext()) {
                        budsUsageEntity = (BudsUsageEntity) it.next();
                        if (budsUsageEntity.getDisconnectedAt() != 0 && budsUsageEntity.getConnectedAt() > 0) {
                            disconnectedAt = Clock.System.a().a() - budsUsageEntity.getConnectedAt();
                            if (disconnectedAt <= 0) {
                                disconnectedAt = 0;
                            }
                        } else if (budsUsageEntity.getDisconnectedAt() > budsUsageEntity.getConnectedAt()) {
                            disconnectedAt = budsUsageEntity.getDisconnectedAt() - budsUsageEntity.getConnectedAt();
                        } else {
                            disconnectedAt = 0;
                        }
                        j += disconnectedAt;
                    }
                    j2 = j / 60000;
                    if (j2 > 0) {
                        Attributes.Companion companion2 = Attributes.l;
                        attributes36 = Attributes.Z;
                        i46 = (int) j2;
                        numValueOf8 = Integer.valueOf(i46);
                        companion2.getClass();
                        if (Attributes.Companion.a(attributes36, numValueOf8)) {
                            linkedHashMap.put(a(attributes36), Integer.valueOf(i46));
                        }
                    }
                    i17 = budsMetrics.Z;
                    strE = "";
                    if (i17 <= 0 && (i45 = budsMetrics.a0) > 0) {
                        strE2 = i17 + "|" + i45;
                    } else if (i17 > 0) {
                        strE2 = i17 + "|0";
                    } else {
                        i18 = budsMetrics.a0;
                        if (i18 > 0) {
                            strE2 = wa.e(i18, "0|");
                        } else {
                            strE2 = "";
                        }
                    }
                    if (strE2.length() > 0) {
                        Attributes.Companion companion3 = Attributes.l;
                        attributes35 = Attributes.p0;
                        companion3.getClass();
                        if (Attributes.Companion.b(attributes35, strE2)) {
                            linkedHashMap.put(a(attributes35), strE2);
                        }
                    }
                    i19 = budsMetrics.b0;
                    if (i19 <= 0 && (i44 = budsMetrics.c0) > 0) {
                        strE = i19 + "|" + i44;
                    } else if (i19 > 0) {
                        strE = i19 + "|0";
                    } else {
                        i20 = budsMetrics.c0;
                        if (i20 > 0) {
                            strE = wa.e(i20, "0|");
                        }
                    }
                    if (strE.length() > 0) {
                        Attributes.Companion companion4 = Attributes.l;
                        attributes34 = Attributes.q0;
                        companion4.getClass();
                        if (Attributes.Companion.b(attributes34, strE)) {
                            linkedHashMap.put(a(attributes34), strE);
                        }
                    }
                    i21 = budsMetrics.D;
                    if (i21 != -1) {
                        Attributes.Companion companion5 = Attributes.l;
                        attributes33 = Attributes.a0;
                        numValueOf7 = Integer.valueOf(i21);
                        companion5.getClass();
                        if (Attributes.Companion.a(attributes33, numValueOf7)) {
                            linkedHashMap.put(a(attributes33), Integer.valueOf(budsMetrics.D));
                        }
                    }
                    i22 = budsMetrics.F;
                    if (i22 != -1) {
                        Attributes.Companion companion6 = Attributes.l;
                        attributes32 = Attributes.b0;
                        numValueOf6 = Integer.valueOf(i22);
                        companion6.getClass();
                        if (Attributes.Companion.a(attributes32, numValueOf6)) {
                            linkedHashMap.put(a(attributes32), Integer.valueOf(budsMetrics.F));
                        }
                    }
                    i23 = budsMetrics.E;
                    if (i23 != -1) {
                        Attributes.Companion companion7 = Attributes.l;
                        attributes31 = Attributes.F0;
                        numValueOf5 = Integer.valueOf(i23);
                        companion7.getClass();
                        if (Attributes.Companion.a(attributes31, numValueOf5)) {
                            linkedHashMap.put(a(attributes31), Integer.valueOf(budsMetrics.E));
                        }
                    }
                    i24 = budsMetrics.S;
                    if (i24 != -1) {
                        Attributes.Companion companion8 = Attributes.l;
                        attributes30 = Attributes.r0;
                        numValueOf4 = Integer.valueOf(i24);
                        companion8.getClass();
                        if (Attributes.Companion.a(attributes30, numValueOf4)) {
                            linkedHashMap.put(a(attributes30), Integer.valueOf(budsMetrics.S));
                        }
                    }
                    i25 = budsMetrics.T;
                    if (i25 != -1) {
                        Attributes.Companion companion9 = Attributes.l;
                        attributes29 = Attributes.s0;
                        numValueOf3 = Integer.valueOf(i25);
                        companion9.getClass();
                        if (Attributes.Companion.a(attributes29, numValueOf3)) {
                            linkedHashMap.put(a(attributes29), Integer.valueOf(budsMetrics.T));
                        }
                    }
                    if (!Intrinsics.a(str2, "XT2545-1") || budsMetrics.d0 == 1) {
                        i26 = 1;
                    } else {
                        i26 = 0;
                    }
                    Attributes.Companion companion10 = Attributes.l;
                    attributes7 = Attributes.v0;
                    numValueOf2 = Integer.valueOf(i26);
                    companion10.getClass();
                    if (Attributes.Companion.a(attributes7, numValueOf2)) {
                        linkedHashMap.put(a(attributes7), Integer.valueOf(i26));
                    }
                    i27 = budsMetrics.G;
                    if (i27 != -1) {
                        attributes28 = Attributes.u0;
                        if (Attributes.Companion.a(attributes28, Integer.valueOf(i27))) {
                            linkedHashMap.put(a(attributes28), Integer.valueOf(budsMetrics.G));
                        }
                    }
                    i28 = budsMetrics.j0;
                    if (i28 != -1) {
                        attributes27 = Attributes.H0;
                        if (Attributes.Companion.a(attributes27, Integer.valueOf(i28))) {
                            linkedHashMap.put(a(attributes27), Integer.valueOf(budsMetrics.j0));
                        }
                    }
                    i29 = budsMetrics.i0;
                    if (i29 != -1) {
                        attributes26 = Attributes.G0;
                        if (Attributes.Companion.a(attributes26, Integer.valueOf(i29))) {
                            linkedHashMap.put(a(attributes26), Integer.valueOf(budsMetrics.i0));
                        }
                    }
                    i30 = budsMetrics.g0;
                    if (i30 > 0) {
                        attributes25 = Attributes.I0;
                        if (Attributes.Companion.a(attributes25, Integer.valueOf(i30))) {
                            linkedHashMap.put(a(attributes25), Integer.valueOf(budsMetrics.g0));
                        }
                    }
                    i31 = budsMetrics.h0;
                    if (i31 > 0) {
                        attributes24 = Attributes.J0;
                        if (Attributes.Companion.a(attributes24, Integer.valueOf(i31))) {
                            linkedHashMap.put(a(attributes24), Integer.valueOf(budsMetrics.h0));
                        }
                    }
                    z = budsMetrics.f0;
                    attributes8 = Attributes.x0;
                    if (Attributes.Companion.a(attributes8, Integer.valueOf(z ? 1 : 0))) {
                        if (!Intrinsics.a(str2, "XT2545-1") || Intrinsics.a(str2, "XT2645-1")) {
                            i43 = 1;
                        } else {
                            i43 = 0;
                        }
                        attributes23 = Attributes.w0;
                        if (Attributes.Companion.a(attributes23, Integer.valueOf(i43))) {
                            linkedHashMap.put(a(attributes23), Integer.valueOf(i43));
                        }
                        linkedHashMap.put(a(attributes8), Integer.valueOf(z ? 1 : 0));
                    }
                    zA2 = Intrinsics.a(str2, "XT2545-1");
                    attributes9 = Attributes.B0;
                    if (Attributes.Companion.a(attributes9, Integer.valueOf(zA2 ? 1 : 0))) {
                        linkedHashMap.put(a(attributes9), Integer.valueOf(zA2 ? 1 : 0));
                    }
                    if (obj instanceof Context) {
                        context2 = (Context) obj;
                    } else {
                        context2 = null;
                    }
                    if (context2 == null) {
                        try {
                            failure = PlatformContextHolder.a();
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            obj2 = failure;
                        }
                        context2 = (Context) obj2;
                        if (context2 == null) {
                            i32 = 0;
                        } else if (MotoAiUtilKt.c(context2)) {
                            i42 = 1;
                            i32 = 0;
                            try {
                                if (context2.getSharedPreferences(str, 0).getBoolean("is_moto_ai_supported_on_device", false)) {
                                    i32 = i42;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                Log.e("MotoAiUtil", "Failed to determine Moto AI support", e);
                            }
                        } else if (MotoAiUtilKt.b(context2)) {
                            i32 = 2;
                        } else {
                            i42 = 1;
                            if (!StringsKt.w(Build.MANUFACTURER, "lenovo", true) && !StringsKt.w(Build.BRAND, "lenovo", true)) {
                                str6 = Build.MODEL;
                                if (str6 != null && str6.length() != 0) {
                                    lowerCase = str6.toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    if (StringsKt.m(lowerCase, "lenovo", false)) {
                                    }
                                }
                                i32 = i42;
                            }
                            i32 = 3;
                        }
                    } else if (MotoAiUtilKt.c(context2)) {
                        i42 = 1;
                        i32 = 0;
                        if (context2.getSharedPreferences(str, 0).getBoolean("is_moto_ai_supported_on_device", false)) {
                            i32 = i42;
                        }
                    } else if (MotoAiUtilKt.b(context2)) {
                        i32 = 2;
                    } else {
                        i42 = 1;
                        if (!StringsKt.w(Build.MANUFACTURER, "lenovo", true)) {
                            str6 = Build.MODEL;
                            if (str6 != null) {
                                lowerCase = str6.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (StringsKt.m(lowerCase, "lenovo", false)) {
                                }
                            }
                            i32 = i42;
                        }
                        i32 = 3;
                    }
                    attributes10 = Attributes.t0;
                    if (Attributes.Companion.a(attributes10, Integer.valueOf(i32))) {
                        linkedHashMap.put(a(attributes10), Integer.valueOf(i32));
                    }
                    if (i != -1) {
                        attributes22 = Attributes.Y;
                        if (Attributes.Companion.a(attributes22, Integer.valueOf(i))) {
                            linkedHashMap.put(a(attributes22), Integer.valueOf(i));
                        }
                    }
                    z2 = budsMetrics.e0;
                    attributes11 = Attributes.y0;
                    if (Attributes.Companion.a(attributes11, Integer.valueOf(z2 ? 1 : 0))) {
                        linkedHashMap.put(a(attributes11), Integer.valueOf(z2 ? 1 : 0));
                    }
                    i33 = budsMetrics.k0;
                    if (i33 != -1) {
                        attributes21 = Attributes.K0;
                        if (Attributes.Companion.a(attributes21, Integer.valueOf(i33))) {
                            linkedHashMap.put(a(attributes21), Integer.valueOf(budsMetrics.k0));
                        }
                    }
                    i34 = budsMetrics.l0;
                    if (i34 != -1) {
                        attributes20 = Attributes.L0;
                        if (Attributes.Companion.a(attributes20, Integer.valueOf(i34))) {
                            linkedHashMap.put(a(attributes20), Integer.valueOf(budsMetrics.l0));
                        }
                    }
                    i35 = budsMetrics.m0;
                    if (i35 != -1) {
                        attributes19 = Attributes.M0;
                        if (Attributes.Companion.a(attributes19, Integer.valueOf(i35))) {
                            linkedHashMap.put(a(attributes19), Integer.valueOf(budsMetrics.m0));
                        }
                    }
                    i36 = budsMetrics.n0;
                    if (i36 != -1) {
                        attributes18 = Attributes.N0;
                        if (Attributes.Companion.a(attributes18, Integer.valueOf(i36))) {
                            linkedHashMap.put(a(attributes18), Integer.valueOf(budsMetrics.n0));
                        }
                    }
                    i37 = budsMetrics.o0;
                    if (i37 != -1) {
                        attributes17 = Attributes.O0;
                        if (Attributes.Companion.a(attributes17, Integer.valueOf(i37))) {
                            linkedHashMap.put(a(attributes17), Integer.valueOf(budsMetrics.o0));
                        }
                    }
                    i38 = budsMetrics.p0;
                    if (i38 != -1) {
                        attributes16 = Attributes.P0;
                        if (Attributes.Companion.a(attributes16, Integer.valueOf(i38))) {
                            linkedHashMap.put(a(attributes16), Integer.valueOf(budsMetrics.p0));
                        }
                    }
                    i39 = budsMetrics.q0;
                    if (i39 != -1) {
                        attributes15 = Attributes.Q0;
                        if (Attributes.Companion.a(attributes15, Integer.valueOf(i39))) {
                            linkedHashMap.put(a(attributes15), Integer.valueOf(budsMetrics.q0));
                        }
                    }
                    i40 = budsMetrics.r0;
                    if (i40 != -1) {
                        attributes14 = Attributes.R0;
                        if (Attributes.Companion.a(attributes14, Integer.valueOf(i40))) {
                            linkedHashMap.put(a(attributes14), Integer.valueOf(budsMetrics.r0));
                        }
                    }
                    i41 = budsMetrics.s0;
                    if (i41 != -1) {
                        attributes13 = Attributes.S0;
                        if (Attributes.Companion.a(attributes13, Integer.valueOf(i41))) {
                            linkedHashMap.put(a(attributes13), Integer.valueOf(budsMetrics.s0));
                        }
                    }
                    str5 = budsMetrics.t0;
                    if (str5 != null && str5.length() > 0) {
                        attributes12 = Attributes.T0;
                        if (Attributes.Companion.b(attributes12, str5)) {
                            linkedHashMap.put(a(attributes12), str5);
                        }
                    }
                    return d(linkedHashMap);
                }
                str = "settings_pref";
            } catch (Exception e3) {
                e = e3;
                str = "settings_pref";
            }
            if (obj instanceof Context) {
                context2 = (Context) obj;
            } else {
                context2 = null;
            }
            if (context2 == null) {
                failure = PlatformContextHolder.a();
                if (failure instanceof Result.Failure) {
                    obj2 = failure;
                }
                context2 = (Context) obj2;
                if (context2 == null) {
                    i32 = 0;
                } else if (MotoAiUtilKt.c(context2)) {
                    i42 = 1;
                    i32 = 0;
                    if (context2.getSharedPreferences(str, 0).getBoolean("is_moto_ai_supported_on_device", false)) {
                        i32 = i42;
                    }
                } else if (MotoAiUtilKt.b(context2)) {
                    i32 = 2;
                } else {
                    i42 = 1;
                    if (!StringsKt.w(Build.MANUFACTURER, "lenovo", true)) {
                        str6 = Build.MODEL;
                        if (str6 != null) {
                            lowerCase = str6.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (StringsKt.m(lowerCase, "lenovo", false)) {
                            }
                        }
                        i32 = i42;
                    }
                    i32 = 3;
                }
            } else if (MotoAiUtilKt.c(context2)) {
                i42 = 1;
                i32 = 0;
                if (context2.getSharedPreferences(str, 0).getBoolean("is_moto_ai_supported_on_device", false)) {
                    i32 = i42;
                }
            } else if (MotoAiUtilKt.b(context2)) {
                i32 = 2;
            } else {
                i42 = 1;
                if (!StringsKt.w(Build.MANUFACTURER, "lenovo", true)) {
                    str6 = Build.MODEL;
                    if (str6 != null) {
                        lowerCase = str6.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (StringsKt.m(lowerCase, "lenovo", false)) {
                        }
                    }
                    i32 = i42;
                }
                i32 = 3;
            }
        } catch (Exception e4) {
            e = e4;
            i32 = 0;
        }
        Attributes.Companion companion11 = Attributes.l;
        attributes = Attributes.m;
        i3 = i2;
        numValueOf = Integer.valueOf(i3);
        companion11.getClass();
        if (Attributes.Companion.a(attributes, numValueOf)) {
            linkedHashMap.put(attributes.f, Integer.valueOf(i3));
        }
        if (obj instanceof Context) {
            context = (Context) obj;
        } else {
            context = null;
        }
        zA = new PermissionUtils(context).a(PermissionUtils.b);
        attributes2 = Attributes.n;
        if (Attributes.Companion.a(attributes2, Integer.valueOf(zA ? 1 : 0))) {
            linkedHashMap.put(attributes2.f, Integer.valueOf(zA ? 1 : 0));
        }
        iA = DeviceTypeUtilKt.a();
        if (iA != -1) {
            attributes78 = Attributes.o;
            if (Attributes.Companion.a(attributes78, Integer.valueOf(iA))) {
                linkedHashMap.put(attributes78.f, Integer.valueOf(iA));
            }
        }
        str2 = budsMetrics.b;
        str2.getClass();
        attributes3 = Attributes.p;
        if (Attributes.Companion.b(attributes3, str2)) {
            linkedHashMap.put(attributes3.f, str2);
        }
        attributes4 = Attributes.q;
        if (Attributes.Companion.b(attributes4, str8)) {
            linkedHashMap.put(attributes4.f, str8);
        }
        str3 = budsMetrics.d;
        if (str3 != null) {
            attributes77 = Attributes.V;
            if (Attributes.Companion.b(attributes77, str3)) {
                linkedHashMap.put(attributes77.f, str3);
            }
        }
        str4 = budsMetrics.c;
        if (str4 != null) {
            attributes76 = Attributes.M;
            if (Attributes.Companion.b(attributes76, str4)) {
                linkedHashMap.put(attributes76.f, str4);
            }
        }
        attributes5 = Attributes.N;
        if (Attributes.Companion.b(attributes5, str7)) {
            linkedHashMap.put(attributes5.f, str7);
        }
        i4 = budsMetrics.e;
        i5 = -1;
        if (i4 != -1) {
            if (i4 != 0) {
                i4 = 0;
            } else if (i4 == 1) {
                i4 = 1;
            } else if (i4 != 2) {
                i4 = 2;
            } else if (i4 == 4) {
                i4 = 1;
            }
            attributes75 = Attributes.r;
            if (Attributes.Companion.a(attributes75, Integer.valueOf(i4))) {
                linkedHashMap.put(attributes75.f, Integer.valueOf(i4));
            }
            i5 = -1;
        }
        if (i55 != i5) {
            attributes74 = Attributes.H;
            if (Attributes.Companion.a(attributes74, Integer.valueOf(i55))) {
                linkedHashMap.put(attributes74.f, Integer.valueOf(i55));
            }
        }
        if (i54 != i5) {
            attributes73 = Attributes.I;
            if (Attributes.Companion.a(attributes73, Integer.valueOf(i54))) {
                linkedHashMap.put(attributes73.f, Integer.valueOf(i54));
            }
        }
        if (i53 != i5) {
            attributes72 = Attributes.L;
            if (Attributes.Companion.a(attributes72, Integer.valueOf(i53))) {
                linkedHashMap.put(attributes72.f, Integer.valueOf(i53));
            }
        }
        if (i52 != i5) {
            attributes71 = Attributes.F;
            if (Attributes.Companion.a(attributes71, Integer.valueOf(i52))) {
                linkedHashMap.put(attributes71.f, Integer.valueOf(i52));
            }
        }
        num = budsMetrics.y;
        if (num != null) {
            iIntValue16 = num.intValue();
            attributes70 = Attributes.J;
            if (Attributes.Companion.a(attributes70, Integer.valueOf(iIntValue16))) {
                linkedHashMap.put(attributes70.f, Integer.valueOf(iIntValue16));
            }
        }
        num2 = budsMetrics.x;
        if (num2 != null) {
            attributes69 = Attributes.K;
            if (Attributes.Companion.a(attributes69, Integer.valueOf(iIntValue15))) {
                linkedHashMap.put(attributes69.f, Integer.valueOf(iIntValue15));
            }
        }
        num3 = budsMetrics.A;
        if (num3 != null) {
            iIntValue14 = num3.intValue();
            attributes68 = Attributes.T;
            if (Attributes.Companion.a(attributes68, Integer.valueOf(iIntValue14))) {
                linkedHashMap.put(attributes68.f, Integer.valueOf(iIntValue14));
            }
        }
        if (i51 != -1) {
            attributes67 = Attributes.U;
            if (Attributes.Companion.a(attributes67, Integer.valueOf(i51))) {
                linkedHashMap.put(attributes67.f, Integer.valueOf(i51));
            }
        }
        num4 = budsMetrics.C;
        if (num4 != null) {
            attributes66 = Attributes.W;
            if (Attributes.Companion.a(attributes66, Integer.valueOf(iIntValue13))) {
                linkedHashMap.put(attributes66.f, Integer.valueOf(iIntValue13));
            }
        }
        num5 = budsMetrics.B;
        if (num5 != null) {
            attributes65 = Attributes.X;
            if (Attributes.Companion.a(attributes65, Integer.valueOf(iIntValue12))) {
                linkedHashMap.put(attributes65.f, Integer.valueOf(iIntValue12));
            }
        }
        zEquals = str2.equals("XT2443-1");
        attributes6 = Attributes.P;
        if (Attributes.Companion.a(attributes6, Integer.valueOf(zEquals ? 1 : 0))) {
            linkedHashMap.put(attributes6.f, Integer.valueOf(zEquals ? 1 : 0));
        }
        if (i50 != -1) {
            attributes64 = Attributes.Q;
            if (Attributes.Companion.a(attributes64, Integer.valueOf(i50))) {
                linkedHashMap.put(attributes64.f, Integer.valueOf(i50));
            }
        }
        b(Attributes.t, num16, linkedHashMap);
        b(Attributes.s, num15, linkedHashMap);
        b(Attributes.x, num14, linkedHashMap);
        b(Attributes.w, num13, linkedHashMap);
        b(Attributes.B, num12, linkedHashMap);
        b(Attributes.A, num11, linkedHashMap);
        b(Attributes.k0, Integer.valueOf(i57), linkedHashMap);
        b(Attributes.j0, Integer.valueOf(i56), linkedHashMap);
        if (num16 != null) {
            attributes63 = Attributes.v;
            if (Attributes.Companion.a(attributes63, Integer.valueOf(iIntValue11))) {
                linkedHashMap.put(attributes63.f, Integer.valueOf(iIntValue11));
            }
        }
        if (num15 != null) {
            attributes62 = Attributes.u;
            if (Attributes.Companion.a(attributes62, Integer.valueOf(iIntValue10))) {
                linkedHashMap.put(attributes62.f, Integer.valueOf(iIntValue10));
            }
        }
        if (num14 != null) {
            attributes61 = Attributes.z;
            if (Attributes.Companion.a(attributes61, Integer.valueOf(iIntValue9))) {
                linkedHashMap.put(attributes61.f, Integer.valueOf(iIntValue9));
            }
        }
        if (num13 != null) {
            attributes60 = Attributes.y;
            if (Attributes.Companion.a(attributes60, Integer.valueOf(iIntValue8))) {
                linkedHashMap.put(attributes60.f, Integer.valueOf(iIntValue8));
            }
        }
        if (num12 != null) {
            attributes59 = Attributes.D;
            if (Attributes.Companion.a(attributes59, Integer.valueOf(iIntValue7))) {
                linkedHashMap.put(attributes59.f, Integer.valueOf(iIntValue7));
            }
        }
        if (num11 != null) {
            attributes58 = Attributes.C;
            if (Attributes.Companion.a(attributes58, Integer.valueOf(iIntValue6))) {
                linkedHashMap.put(attributes58.f, Integer.valueOf(iIntValue6));
            }
        }
        if (i57 != -1) {
            attributes57 = Attributes.m0;
            if (Attributes.Companion.a(attributes57, Integer.valueOf(i57))) {
                linkedHashMap.put(attributes57.f, Integer.valueOf(i57));
            }
        }
        if (i56 != -1) {
            attributes56 = Attributes.l0;
            if (Attributes.Companion.a(attributes56, Integer.valueOf(i56))) {
                linkedHashMap.put(attributes56.f, Integer.valueOf(i56));
            }
        }
        num6 = budsMetrics.s;
        if (num6 != null) {
            attributes55 = Attributes.G;
            if (Attributes.Companion.a(attributes55, Integer.valueOf(iIntValue5))) {
                linkedHashMap.put(attributes55.f, Integer.valueOf(iIntValue5));
            }
        }
        num7 = budsMetrics.t;
        if (num7 != null) {
            attributes54 = Attributes.O;
            if (Attributes.Companion.a(attributes54, Integer.valueOf(iIntValue4))) {
                linkedHashMap.put(attributes54.f, Integer.valueOf(iIntValue4));
            }
        }
        num8 = budsMetrics.u;
        if (num8 != null) {
            attributes53 = Attributes.E;
            if (Attributes.Companion.a(attributes53, Integer.valueOf(iIntValue3))) {
                linkedHashMap.put(attributes53.f, Integer.valueOf(iIntValue3));
            }
        }
        num9 = budsMetrics.v;
        if (num9 != null) {
            attributes52 = Attributes.R;
            if (Attributes.Companion.a(attributes52, Integer.valueOf(iIntValue2))) {
                linkedHashMap.put(attributes52.f, Integer.valueOf(iIntValue2));
            }
        }
        num10 = budsMetrics.w;
        if (num10 != null) {
            attributes51 = Attributes.S;
            if (Attributes.Companion.a(attributes51, Integer.valueOf(iIntValue))) {
                linkedHashMap.put(attributes51.f, Integer.valueOf(iIntValue));
            }
        }
        if (i49 > 0) {
            attributes50 = Attributes.c0;
            if (Attributes.Companion.a(attributes50, Integer.valueOf(i49))) {
                linkedHashMap.put(attributes50.f, Integer.valueOf(i49));
            }
        }
        if (i48 > 0) {
            attributes49 = Attributes.e0;
            if (Attributes.Companion.a(attributes49, Integer.valueOf(i48))) {
                linkedHashMap.put(attributes49.f, Integer.valueOf(i48));
            }
        }
        if (i47 > 0) {
            attributes48 = Attributes.d0;
            if (Attributes.Companion.a(attributes48, Integer.valueOf(i47))) {
                linkedHashMap.put(attributes48.f, Integer.valueOf(i47));
            }
        }
        i6 = budsMetrics.L;
        if (i6 > 0) {
            attributes47 = Attributes.g0;
            if (Attributes.Companion.a(attributes47, Integer.valueOf(i6))) {
                linkedHashMap.put(attributes47.f, Integer.valueOf(budsMetrics.L));
            }
        }
        i7 = budsMetrics.M;
        if (i7 > 0) {
            attributes46 = Attributes.f0;
            if (Attributes.Companion.a(attributes46, Integer.valueOf(i7))) {
                linkedHashMap.put(attributes46.f, Integer.valueOf(budsMetrics.M));
            }
        }
        i8 = budsMetrics.N;
        if (i8 > 0) {
            attributes45 = Attributes.i0;
            if (Attributes.Companion.a(attributes45, Integer.valueOf(i8))) {
                linkedHashMap.put(attributes45.f, Integer.valueOf(budsMetrics.N));
            }
        }
        i9 = budsMetrics.O;
        if (i9 > 0) {
            attributes44 = Attributes.h0;
            if (Attributes.Companion.a(attributes44, Integer.valueOf(i9))) {
                linkedHashMap.put(attributes44.f, Integer.valueOf(budsMetrics.O));
            }
        }
        i10 = budsMetrics.P;
        if (i10 > 0) {
            attributes43 = Attributes.o0;
            if (Attributes.Companion.a(attributes43, Integer.valueOf(i10))) {
                linkedHashMap.put(attributes43.f, Integer.valueOf(budsMetrics.P));
            }
        }
        i11 = budsMetrics.Q;
        if (i11 > 0) {
            attributes42 = Attributes.n0;
            if (Attributes.Companion.a(attributes42, Integer.valueOf(i11))) {
                linkedHashMap.put(attributes42.f, Integer.valueOf(budsMetrics.Q));
            }
        }
        i12 = budsMetrics.X;
        if (i12 > 0) {
            attributes41 = Attributes.z0;
            if (Attributes.Companion.a(attributes41, Integer.valueOf(i12))) {
                linkedHashMap.put(attributes41.f, Integer.valueOf(budsMetrics.X));
            }
        }
        i13 = budsMetrics.Y;
        if (i13 > 0) {
            attributes40 = Attributes.A0;
            if (Attributes.Companion.a(attributes40, Integer.valueOf(i13))) {
                linkedHashMap.put(a(attributes40), Integer.valueOf(budsMetrics.Y));
            }
        }
        i14 = budsMetrics.U;
        if (i14 > 0) {
            attributes39 = Attributes.C0;
            if (Attributes.Companion.a(attributes39, Integer.valueOf(i14))) {
                linkedHashMap.put(a(attributes39), Integer.valueOf(budsMetrics.U));
            }
        }
        i15 = budsMetrics.W;
        if (i15 > 0) {
            attributes38 = Attributes.E0;
            if (Attributes.Companion.a(attributes38, Integer.valueOf(i15))) {
                linkedHashMap.put(a(attributes38), Integer.valueOf(budsMetrics.W));
            }
        }
        i16 = budsMetrics.V;
        if (i16 > 0) {
            attributes37 = Attributes.D0;
            if (Attributes.Companion.a(attributes37, Integer.valueOf(i16))) {
                linkedHashMap.put(a(attributes37), Integer.valueOf(budsMetrics.V));
            }
        }
        it = list.iterator();
        j = 0;
        while (it.hasNext()) {
            budsUsageEntity = (BudsUsageEntity) it.next();
            if (budsUsageEntity.getDisconnectedAt() != 0) {
                if (budsUsageEntity.getDisconnectedAt() > budsUsageEntity.getConnectedAt()) {
                    disconnectedAt = budsUsageEntity.getDisconnectedAt() - budsUsageEntity.getConnectedAt();
                } else {
                    disconnectedAt = 0;
                }
            } else if (budsUsageEntity.getDisconnectedAt() > budsUsageEntity.getConnectedAt()) {
                disconnectedAt = budsUsageEntity.getDisconnectedAt() - budsUsageEntity.getConnectedAt();
            } else {
                disconnectedAt = 0;
            }
            j += disconnectedAt;
        }
        j2 = j / 60000;
        if (j2 > 0) {
            Attributes.Companion companion12 = Attributes.l;
            attributes36 = Attributes.Z;
            i46 = (int) j2;
            numValueOf8 = Integer.valueOf(i46);
            companion12.getClass();
            if (Attributes.Companion.a(attributes36, numValueOf8)) {
                linkedHashMap.put(a(attributes36), Integer.valueOf(i46));
            }
        }
        i17 = budsMetrics.Z;
        strE = "";
        if (i17 <= 0) {
            if (i17 > 0) {
                strE2 = i17 + "|0";
            } else {
                i18 = budsMetrics.a0;
                if (i18 > 0) {
                    strE2 = wa.e(i18, "0|");
                } else {
                    strE2 = "";
                }
            }
        } else if (i17 > 0) {
            strE2 = i17 + "|0";
        } else {
            i18 = budsMetrics.a0;
            if (i18 > 0) {
                strE2 = wa.e(i18, "0|");
            } else {
                strE2 = "";
            }
        }
        if (strE2.length() > 0) {
            Attributes.Companion companion13 = Attributes.l;
            attributes35 = Attributes.p0;
            companion13.getClass();
            if (Attributes.Companion.b(attributes35, strE2)) {
                linkedHashMap.put(a(attributes35), strE2);
            }
        }
        i19 = budsMetrics.b0;
        if (i19 <= 0) {
            if (i19 > 0) {
                strE = i19 + "|0";
            } else {
                i20 = budsMetrics.c0;
                if (i20 > 0) {
                    strE = wa.e(i20, "0|");
                }
            }
        } else if (i19 > 0) {
            strE = i19 + "|0";
        } else {
            i20 = budsMetrics.c0;
            if (i20 > 0) {
                strE = wa.e(i20, "0|");
            }
        }
        if (strE.length() > 0) {
            Attributes.Companion companion14 = Attributes.l;
            attributes34 = Attributes.q0;
            companion14.getClass();
            if (Attributes.Companion.b(attributes34, strE)) {
                linkedHashMap.put(a(attributes34), strE);
            }
        }
        i21 = budsMetrics.D;
        if (i21 != -1) {
            Attributes.Companion companion15 = Attributes.l;
            attributes33 = Attributes.a0;
            numValueOf7 = Integer.valueOf(i21);
            companion15.getClass();
            if (Attributes.Companion.a(attributes33, numValueOf7)) {
                linkedHashMap.put(a(attributes33), Integer.valueOf(budsMetrics.D));
            }
        }
        i22 = budsMetrics.F;
        if (i22 != -1) {
            Attributes.Companion companion16 = Attributes.l;
            attributes32 = Attributes.b0;
            numValueOf6 = Integer.valueOf(i22);
            companion16.getClass();
            if (Attributes.Companion.a(attributes32, numValueOf6)) {
                linkedHashMap.put(a(attributes32), Integer.valueOf(budsMetrics.F));
            }
        }
        i23 = budsMetrics.E;
        if (i23 != -1) {
            Attributes.Companion companion17 = Attributes.l;
            attributes31 = Attributes.F0;
            numValueOf5 = Integer.valueOf(i23);
            companion17.getClass();
            if (Attributes.Companion.a(attributes31, numValueOf5)) {
                linkedHashMap.put(a(attributes31), Integer.valueOf(budsMetrics.E));
            }
        }
        i24 = budsMetrics.S;
        if (i24 != -1) {
            Attributes.Companion companion18 = Attributes.l;
            attributes30 = Attributes.r0;
            numValueOf4 = Integer.valueOf(i24);
            companion18.getClass();
            if (Attributes.Companion.a(attributes30, numValueOf4)) {
                linkedHashMap.put(a(attributes30), Integer.valueOf(budsMetrics.S));
            }
        }
        i25 = budsMetrics.T;
        if (i25 != -1) {
            Attributes.Companion companion19 = Attributes.l;
            attributes29 = Attributes.s0;
            numValueOf3 = Integer.valueOf(i25);
            companion19.getClass();
            if (Attributes.Companion.a(attributes29, numValueOf3)) {
                linkedHashMap.put(a(attributes29), Integer.valueOf(budsMetrics.T));
            }
        }
        if (Intrinsics.a(str2, "XT2545-1")) {
            i26 = 1;
        } else {
            i26 = 1;
        }
        Attributes.Companion companion110 = Attributes.l;
        attributes7 = Attributes.v0;
        numValueOf2 = Integer.valueOf(i26);
        companion110.getClass();
        if (Attributes.Companion.a(attributes7, numValueOf2)) {
            linkedHashMap.put(a(attributes7), Integer.valueOf(i26));
        }
        i27 = budsMetrics.G;
        if (i27 != -1) {
            attributes28 = Attributes.u0;
            if (Attributes.Companion.a(attributes28, Integer.valueOf(i27))) {
                linkedHashMap.put(a(attributes28), Integer.valueOf(budsMetrics.G));
            }
        }
        i28 = budsMetrics.j0;
        if (i28 != -1) {
            attributes27 = Attributes.H0;
            if (Attributes.Companion.a(attributes27, Integer.valueOf(i28))) {
                linkedHashMap.put(a(attributes27), Integer.valueOf(budsMetrics.j0));
            }
        }
        i29 = budsMetrics.i0;
        if (i29 != -1) {
            attributes26 = Attributes.G0;
            if (Attributes.Companion.a(attributes26, Integer.valueOf(i29))) {
                linkedHashMap.put(a(attributes26), Integer.valueOf(budsMetrics.i0));
            }
        }
        i30 = budsMetrics.g0;
        if (i30 > 0) {
            attributes25 = Attributes.I0;
            if (Attributes.Companion.a(attributes25, Integer.valueOf(i30))) {
                linkedHashMap.put(a(attributes25), Integer.valueOf(budsMetrics.g0));
            }
        }
        i31 = budsMetrics.h0;
        if (i31 > 0) {
            attributes24 = Attributes.J0;
            if (Attributes.Companion.a(attributes24, Integer.valueOf(i31))) {
                linkedHashMap.put(a(attributes24), Integer.valueOf(budsMetrics.h0));
            }
        }
        z = budsMetrics.f0;
        attributes8 = Attributes.x0;
        if (Attributes.Companion.a(attributes8, Integer.valueOf(z ? 1 : 0))) {
            if (Intrinsics.a(str2, "XT2545-1")) {
                i43 = 1;
            } else {
                i43 = 1;
            }
            attributes23 = Attributes.w0;
            if (Attributes.Companion.a(attributes23, Integer.valueOf(i43))) {
                linkedHashMap.put(a(attributes23), Integer.valueOf(i43));
            }
            linkedHashMap.put(a(attributes8), Integer.valueOf(z ? 1 : 0));
        }
        zA2 = Intrinsics.a(str2, "XT2545-1");
        attributes9 = Attributes.B0;
        if (Attributes.Companion.a(attributes9, Integer.valueOf(zA2 ? 1 : 0))) {
            linkedHashMap.put(a(attributes9), Integer.valueOf(zA2 ? 1 : 0));
        }
        attributes10 = Attributes.t0;
        if (Attributes.Companion.a(attributes10, Integer.valueOf(i32))) {
            linkedHashMap.put(a(attributes10), Integer.valueOf(i32));
        }
        if (i != -1) {
            attributes22 = Attributes.Y;
            if (Attributes.Companion.a(attributes22, Integer.valueOf(i))) {
                linkedHashMap.put(a(attributes22), Integer.valueOf(i));
            }
        }
        z2 = budsMetrics.e0;
        attributes11 = Attributes.y0;
        if (Attributes.Companion.a(attributes11, Integer.valueOf(z2 ? 1 : 0))) {
            linkedHashMap.put(a(attributes11), Integer.valueOf(z2 ? 1 : 0));
        }
        i33 = budsMetrics.k0;
        if (i33 != -1) {
            attributes21 = Attributes.K0;
            if (Attributes.Companion.a(attributes21, Integer.valueOf(i33))) {
                linkedHashMap.put(a(attributes21), Integer.valueOf(budsMetrics.k0));
            }
        }
        i34 = budsMetrics.l0;
        if (i34 != -1) {
            attributes20 = Attributes.L0;
            if (Attributes.Companion.a(attributes20, Integer.valueOf(i34))) {
                linkedHashMap.put(a(attributes20), Integer.valueOf(budsMetrics.l0));
            }
        }
        i35 = budsMetrics.m0;
        if (i35 != -1) {
            attributes19 = Attributes.M0;
            if (Attributes.Companion.a(attributes19, Integer.valueOf(i35))) {
                linkedHashMap.put(a(attributes19), Integer.valueOf(budsMetrics.m0));
            }
        }
        i36 = budsMetrics.n0;
        if (i36 != -1) {
            attributes18 = Attributes.N0;
            if (Attributes.Companion.a(attributes18, Integer.valueOf(i36))) {
                linkedHashMap.put(a(attributes18), Integer.valueOf(budsMetrics.n0));
            }
        }
        i37 = budsMetrics.o0;
        if (i37 != -1) {
            attributes17 = Attributes.O0;
            if (Attributes.Companion.a(attributes17, Integer.valueOf(i37))) {
                linkedHashMap.put(a(attributes17), Integer.valueOf(budsMetrics.o0));
            }
        }
        i38 = budsMetrics.p0;
        if (i38 != -1) {
            attributes16 = Attributes.P0;
            if (Attributes.Companion.a(attributes16, Integer.valueOf(i38))) {
                linkedHashMap.put(a(attributes16), Integer.valueOf(budsMetrics.p0));
            }
        }
        i39 = budsMetrics.q0;
        if (i39 != -1) {
            attributes15 = Attributes.Q0;
            if (Attributes.Companion.a(attributes15, Integer.valueOf(i39))) {
                linkedHashMap.put(a(attributes15), Integer.valueOf(budsMetrics.q0));
            }
        }
        i40 = budsMetrics.r0;
        if (i40 != -1) {
            attributes14 = Attributes.R0;
            if (Attributes.Companion.a(attributes14, Integer.valueOf(i40))) {
                linkedHashMap.put(a(attributes14), Integer.valueOf(budsMetrics.r0));
            }
        }
        i41 = budsMetrics.s0;
        if (i41 != -1) {
            attributes13 = Attributes.S0;
            if (Attributes.Companion.a(attributes13, Integer.valueOf(i41))) {
                linkedHashMap.put(a(attributes13), Integer.valueOf(budsMetrics.s0));
            }
        }
        str5 = budsMetrics.t0;
        if (str5 != null) {
            attributes12 = Attributes.T0;
            if (Attributes.Companion.b(attributes12, str5)) {
                linkedHashMap.put(a(attributes12), str5);
            }
        }
        return d(linkedHashMap);
    }

    public static final String d(LinkedHashMap linkedHashMap) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                JsonElementBuildersKt.c(jsonObjectBuilder, str, (String) value);
            } else if (value instanceof Number) {
                JsonElementBuildersKt.b(jsonObjectBuilder, str, (Number) value);
            } else if (value instanceof Boolean) {
                JsonElementBuildersKt.a(jsonObjectBuilder, str, (Boolean) value);
            }
        }
        return jsonObjectBuilder.a().toString();
    }
}
