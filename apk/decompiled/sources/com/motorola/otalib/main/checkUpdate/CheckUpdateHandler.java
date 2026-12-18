package com.motorola.otalib.main.checkUpdate;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.cdsservice.CdsEndpoints;
import com.motorola.otalib.cdsservice.WebResponse;
import com.motorola.otalib.cdsservice.WebService;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.Environment.AndroidDB$getDescription$1;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.common.metaData.builder.MetaDataBuilder;
import com.motorola.otalib.common.utils.MetaDataOverrideUtils;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.checkUpdate.builders.CheckRequestBuilder;
import com.motorola.otalib.main.checkUpdate.builders.CheckResponse;
import com.motorola.otalib.main.checkUpdate.builders.CheckResponseBuilder;
import com.motorola.otalib.main.checkUpdate.builders.CheckResponseBuilderKt;
import com.motorola.otalib.main.checkUpdate.builders.ContentResource;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import com.motorola.otalib.platform.AndroidNetworkClient;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.d0;
import defpackage.e3;
import defpackage.j;
import defpackage.k;
import defpackage.l;
import defpackage.n3;
import defpackage.o3;
import defpackage.wa;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.datetime.Clock;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/CheckUpdateHandler;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CheckUpdateHandler {
    public final AndroidKeyValueStorage a;
    public final LibCussm b;
    public final AndroidDB c;
    public final WebService d;
    public final Json e = JsonKt.a(new k(25));
    public final MutexImpl f = new MutexImpl();
    public final LinkedHashSet g = new LinkedHashSet();
    public final int h = 3;
    public final long i = 1500;
    public final long j = 1500;

    public CheckUpdateHandler(AndroidNetworkClient androidNetworkClient, AndroidKeyValueStorage androidKeyValueStorage, LibCussm libCussm, AndroidDB androidDB) {
        this.a = androidKeyValueStorage;
        this.b = libCussm;
        this.c = androidDB;
        this.d = new WebService(androidNetworkClient);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x025b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0269  */
    /* JADX WARN: Code duplicated, block: B:89:0x026f  */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x04a5, code lost:
    
        if (r2 == r4) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.motorola.otalib.main.checkUpdate.CheckUpdateHandler] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r29, com.motorola.otalib.main.checkUpdate.CheckRequestObj r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.main.checkUpdate.CheckUpdateHandler.a(java.lang.String, com.motorola.otalib.main.checkUpdate.CheckRequestObj, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:162:0x051b A[PHI: r0
  0x051b: PHI (r0v172 java.lang.String) = (r0v113 java.lang.String), (r0v117 java.lang.String), (r0v173 java.lang.String) binds: [B:167:0x052f, B:170:0x053b, B:160:0x0518] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:195:0x0588  */
    /* JADX WARN: Code duplicated, block: B:198:0x0591  */
    /* JADX WARN: Code duplicated, block: B:218:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:221:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:229:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:241:0x060b  */
    /* JADX WARN: Code duplicated, block: B:266:0x0674 A[Catch: Exception -> 0x04e6, TryCatch #7 {Exception -> 0x04e6, blocks: (B:133:0x04af, B:138:0x04d3, B:141:0x04d9, B:143:0x04dd, B:145:0x04e1, B:151:0x04f1, B:153:0x04fb, B:155:0x0501, B:157:0x050a, B:159:0x0514, B:172:0x0542, B:174:0x054c, B:176:0x0555, B:178:0x055d, B:180:0x0561, B:185:0x0569, B:189:0x0576, B:194:0x0583, B:192:0x057d, B:197:0x058c, B:199:0x0593, B:201:0x059d, B:203:0x05a1, B:208:0x05a9, B:212:0x05b6, B:217:0x05c3, B:215:0x05bd, B:220:0x05cc, B:222:0x05d3, B:224:0x05dd, B:226:0x05e1, B:239:0x0604, B:242:0x060d, B:244:0x0617, B:246:0x061d, B:248:0x0626, B:254:0x0649, B:257:0x064f, B:259:0x0656, B:261:0x0660, B:263:0x0667, B:253:0x0643, B:230:0x05eb, B:232:0x05f1, B:237:0x05fe, B:235:0x05f8, B:163:0x051e, B:165:0x0528, B:168:0x0531, B:170:0x053b, B:264:0x066e, B:266:0x0674, B:268:0x0678, B:271:0x067f, B:274:0x0687, B:276:0x068d, B:278:0x069a, B:279:0x069d, B:281:0x06a5, B:282:0x06a8, B:284:0x06b0, B:285:0x06b3, B:287:0x06bd, B:288:0x06c2, B:137:0x04cd, B:250:0x0630, B:134:0x04b7), top: B:438:0x04af, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0678 A[Catch: Exception -> 0x04e6, TryCatch #7 {Exception -> 0x04e6, blocks: (B:133:0x04af, B:138:0x04d3, B:141:0x04d9, B:143:0x04dd, B:145:0x04e1, B:151:0x04f1, B:153:0x04fb, B:155:0x0501, B:157:0x050a, B:159:0x0514, B:172:0x0542, B:174:0x054c, B:176:0x0555, B:178:0x055d, B:180:0x0561, B:185:0x0569, B:189:0x0576, B:194:0x0583, B:192:0x057d, B:197:0x058c, B:199:0x0593, B:201:0x059d, B:203:0x05a1, B:208:0x05a9, B:212:0x05b6, B:217:0x05c3, B:215:0x05bd, B:220:0x05cc, B:222:0x05d3, B:224:0x05dd, B:226:0x05e1, B:239:0x0604, B:242:0x060d, B:244:0x0617, B:246:0x061d, B:248:0x0626, B:254:0x0649, B:257:0x064f, B:259:0x0656, B:261:0x0660, B:263:0x0667, B:253:0x0643, B:230:0x05eb, B:232:0x05f1, B:237:0x05fe, B:235:0x05f8, B:163:0x051e, B:165:0x0528, B:168:0x0531, B:170:0x053b, B:264:0x066e, B:266:0x0674, B:268:0x0678, B:271:0x067f, B:274:0x0687, B:276:0x068d, B:278:0x069a, B:279:0x069d, B:281:0x06a5, B:282:0x06a8, B:284:0x06b0, B:285:0x06b3, B:287:0x06bd, B:288:0x06c2, B:137:0x04cd, B:250:0x0630, B:134:0x04b7), top: B:438:0x04af, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x067b  */
    /* JADX WARN: Code duplicated, block: B:278:0x069a A[Catch: Exception -> 0x04e6, TryCatch #7 {Exception -> 0x04e6, blocks: (B:133:0x04af, B:138:0x04d3, B:141:0x04d9, B:143:0x04dd, B:145:0x04e1, B:151:0x04f1, B:153:0x04fb, B:155:0x0501, B:157:0x050a, B:159:0x0514, B:172:0x0542, B:174:0x054c, B:176:0x0555, B:178:0x055d, B:180:0x0561, B:185:0x0569, B:189:0x0576, B:194:0x0583, B:192:0x057d, B:197:0x058c, B:199:0x0593, B:201:0x059d, B:203:0x05a1, B:208:0x05a9, B:212:0x05b6, B:217:0x05c3, B:215:0x05bd, B:220:0x05cc, B:222:0x05d3, B:224:0x05dd, B:226:0x05e1, B:239:0x0604, B:242:0x060d, B:244:0x0617, B:246:0x061d, B:248:0x0626, B:254:0x0649, B:257:0x064f, B:259:0x0656, B:261:0x0660, B:263:0x0667, B:253:0x0643, B:230:0x05eb, B:232:0x05f1, B:237:0x05fe, B:235:0x05f8, B:163:0x051e, B:165:0x0528, B:168:0x0531, B:170:0x053b, B:264:0x066e, B:266:0x0674, B:268:0x0678, B:271:0x067f, B:274:0x0687, B:276:0x068d, B:278:0x069a, B:279:0x069d, B:281:0x06a5, B:282:0x06a8, B:284:0x06b0, B:285:0x06b3, B:287:0x06bd, B:288:0x06c2, B:137:0x04cd, B:250:0x0630, B:134:0x04b7), top: B:438:0x04af, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x06a5 A[Catch: Exception -> 0x04e6, TryCatch #7 {Exception -> 0x04e6, blocks: (B:133:0x04af, B:138:0x04d3, B:141:0x04d9, B:143:0x04dd, B:145:0x04e1, B:151:0x04f1, B:153:0x04fb, B:155:0x0501, B:157:0x050a, B:159:0x0514, B:172:0x0542, B:174:0x054c, B:176:0x0555, B:178:0x055d, B:180:0x0561, B:185:0x0569, B:189:0x0576, B:194:0x0583, B:192:0x057d, B:197:0x058c, B:199:0x0593, B:201:0x059d, B:203:0x05a1, B:208:0x05a9, B:212:0x05b6, B:217:0x05c3, B:215:0x05bd, B:220:0x05cc, B:222:0x05d3, B:224:0x05dd, B:226:0x05e1, B:239:0x0604, B:242:0x060d, B:244:0x0617, B:246:0x061d, B:248:0x0626, B:254:0x0649, B:257:0x064f, B:259:0x0656, B:261:0x0660, B:263:0x0667, B:253:0x0643, B:230:0x05eb, B:232:0x05f1, B:237:0x05fe, B:235:0x05f8, B:163:0x051e, B:165:0x0528, B:168:0x0531, B:170:0x053b, B:264:0x066e, B:266:0x0674, B:268:0x0678, B:271:0x067f, B:274:0x0687, B:276:0x068d, B:278:0x069a, B:279:0x069d, B:281:0x06a5, B:282:0x06a8, B:284:0x06b0, B:285:0x06b3, B:287:0x06bd, B:288:0x06c2, B:137:0x04cd, B:250:0x0630, B:134:0x04b7), top: B:438:0x04af, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x06b0 A[Catch: Exception -> 0x04e6, TryCatch #7 {Exception -> 0x04e6, blocks: (B:133:0x04af, B:138:0x04d3, B:141:0x04d9, B:143:0x04dd, B:145:0x04e1, B:151:0x04f1, B:153:0x04fb, B:155:0x0501, B:157:0x050a, B:159:0x0514, B:172:0x0542, B:174:0x054c, B:176:0x0555, B:178:0x055d, B:180:0x0561, B:185:0x0569, B:189:0x0576, B:194:0x0583, B:192:0x057d, B:197:0x058c, B:199:0x0593, B:201:0x059d, B:203:0x05a1, B:208:0x05a9, B:212:0x05b6, B:217:0x05c3, B:215:0x05bd, B:220:0x05cc, B:222:0x05d3, B:224:0x05dd, B:226:0x05e1, B:239:0x0604, B:242:0x060d, B:244:0x0617, B:246:0x061d, B:248:0x0626, B:254:0x0649, B:257:0x064f, B:259:0x0656, B:261:0x0660, B:263:0x0667, B:253:0x0643, B:230:0x05eb, B:232:0x05f1, B:237:0x05fe, B:235:0x05f8, B:163:0x051e, B:165:0x0528, B:168:0x0531, B:170:0x053b, B:264:0x066e, B:266:0x0674, B:268:0x0678, B:271:0x067f, B:274:0x0687, B:276:0x068d, B:278:0x069a, B:279:0x069d, B:281:0x06a5, B:282:0x06a8, B:284:0x06b0, B:285:0x06b3, B:287:0x06bd, B:288:0x06c2, B:137:0x04cd, B:250:0x0630, B:134:0x04b7), top: B:438:0x04af, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x06bd A[Catch: Exception -> 0x04e6, TryCatch #7 {Exception -> 0x04e6, blocks: (B:133:0x04af, B:138:0x04d3, B:141:0x04d9, B:143:0x04dd, B:145:0x04e1, B:151:0x04f1, B:153:0x04fb, B:155:0x0501, B:157:0x050a, B:159:0x0514, B:172:0x0542, B:174:0x054c, B:176:0x0555, B:178:0x055d, B:180:0x0561, B:185:0x0569, B:189:0x0576, B:194:0x0583, B:192:0x057d, B:197:0x058c, B:199:0x0593, B:201:0x059d, B:203:0x05a1, B:208:0x05a9, B:212:0x05b6, B:217:0x05c3, B:215:0x05bd, B:220:0x05cc, B:222:0x05d3, B:224:0x05dd, B:226:0x05e1, B:239:0x0604, B:242:0x060d, B:244:0x0617, B:246:0x061d, B:248:0x0626, B:254:0x0649, B:257:0x064f, B:259:0x0656, B:261:0x0660, B:263:0x0667, B:253:0x0643, B:230:0x05eb, B:232:0x05f1, B:237:0x05fe, B:235:0x05f8, B:163:0x051e, B:165:0x0528, B:168:0x0531, B:170:0x053b, B:264:0x066e, B:266:0x0674, B:268:0x0678, B:271:0x067f, B:274:0x0687, B:276:0x068d, B:278:0x069a, B:279:0x069d, B:281:0x06a5, B:282:0x06a8, B:284:0x06b0, B:285:0x06b3, B:287:0x06bd, B:288:0x06c2, B:137:0x04cd, B:250:0x0630, B:134:0x04b7), top: B:438:0x04af, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:333:0x0817  */
    /* JADX WARN: Code duplicated, block: B:336:0x0822  */
    /* JADX WARN: Code duplicated, block: B:385:0x091b  */
    /* JADX WARN: Code duplicated, block: B:387:0x0921  */
    /* JADX WARN: Code duplicated, block: B:389:0x0929  */
    /* JADX WARN: Code duplicated, block: B:392:0x092e  */
    /* JADX WARN: Code duplicated, block: B:393:0x0931  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(CheckRequestObj checkRequestObj, ContinuationImpl continuationImpl) throws Throwable {
        CheckUpdateHandler$checkForUpdate$1 checkUpdateHandler$checkForUpdate$1;
        String strA;
        String str;
        long jLongValue;
        String strB;
        long jA;
        UpdateSessionInfo updateSessionInfo;
        String str2;
        AndroidKeyValueStorage androidKeyValueStorage;
        LibCussm libCussm;
        char c;
        CheckRequestObj checkRequestObj2;
        Object obj;
        UpdateSessionInfo updateSessionInfo2;
        String str3;
        String str4;
        int i;
        AndroidKeyValueStorage androidKeyValueStorage2;
        CheckResponse checkResponseB;
        String strG;
        String strG0;
        ApplicationEnv.PackageState state;
        String str5;
        String trackingId;
        String str6;
        String str7;
        JsonObject jsonObjectC;
        JsonElement jsonElement;
        String string;
        Object failure;
        JsonObject jsonObject;
        JsonObjectBuilder jsonObjectBuilder;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        String strB2;
        String str8;
        long jLongValue2;
        long jLongValue3;
        int iIntValue;
        Object failure2;
        List list;
        Boolean boolA;
        Integer numE;
        Long lE0;
        Long lE1;
        Boolean boolA2;
        CheckUpdateHandler checkUpdateHandler = this;
        if (continuationImpl instanceof CheckUpdateHandler$checkForUpdate$1) {
            checkUpdateHandler$checkForUpdate$1 = (CheckUpdateHandler$checkForUpdate$1) continuationImpl;
            int i2 = checkUpdateHandler$checkForUpdate$1.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                checkUpdateHandler$checkForUpdate$1.o = i2 - Integer.MIN_VALUE;
            } else {
                checkUpdateHandler$checkForUpdate$1 = new CheckUpdateHandler$checkForUpdate$1(checkUpdateHandler, continuationImpl);
            }
        } else {
            checkUpdateHandler$checkForUpdate$1 = new CheckUpdateHandler$checkForUpdate$1(checkUpdateHandler, continuationImpl);
        }
        CheckUpdateHandler$checkForUpdate$1 checkUpdateHandler$checkForUpdate$2 = checkUpdateHandler$checkForUpdate$1;
        Object objC = checkUpdateHandler$checkForUpdate$2.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = checkUpdateHandler$checkForUpdate$2.o;
        Unit unit = Unit.a;
        LibCussm libCussm2 = checkUpdateHandler.b;
        AndroidKeyValueStorage androidKeyValueStorage3 = checkUpdateHandler.a;
        if (i3 == 0) {
            ResultKt.b(objC);
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), l.j("Initiating Check Update for Product: ", checkRequestObj.getProduct()));
            strA = CdsEndpoints.a(checkRequestObj.getContextKey());
            checkRequestObj.O(strA);
            String strX = checkRequestObj.x();
            UpdateSessionInfo updateSessionInfo3 = new UpdateSessionInfo();
            updateSessionInfo3.m(checkRequestObj);
            updateSessionInfo3.v("unknown");
            str = "unknown";
            updateSessionInfo3.n(0L);
            UpdateSessionInfo.INSTANCE.getClass();
            UpdateSessionInfo.Companion.c(androidKeyValueStorage3, strX, updateSessionInfo3, true);
            try {
                jLongValue = androidKeyValueStorage3.e();
            } catch (Exception unused) {
                jLongValue = 0;
            }
            if (jLongValue == 0) {
                try {
                    strB = androidKeyValueStorage3.b("otalib.service.update.provisionTime");
                } catch (Exception unused2) {
                    strB = "";
                }
                Long lE2 = StringsKt.e0(strB);
                if (lE2 != null) {
                    jLongValue = lE2.longValue();
                    jA = jLongValue;
                } else {
                    jA = 0;
                }
            } else {
                jA = jLongValue;
            }
            if (jA == 0) {
                jA = Clock.System.a().a();
                try {
                    androidKeyValueStorage3.g(jA);
                } catch (Exception unused3) {
                }
                updateSessionInfo = updateSessionInfo3;
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), e3.f(jA, "Provision time recorded: "));
            } else {
                updateSessionInfo = updateSessionInfo3;
                try {
                    androidKeyValueStorage3.g(jA);
                } catch (Exception unused4) {
                }
            }
            if (StringsKt.B(checkRequestObj.getProvisionedTime()) && jA > 0) {
                checkRequestObj.Y(String.valueOf(jA));
            }
            if (StringsKt.B(checkRequestObj.getApkPackageName())) {
                Context context = PlatformActualsKt.a;
                String packageName = context != null ? context.getPackageName() : null;
                if (packageName == null) {
                    packageName = "unknown.package";
                }
                checkRequestObj.J(packageName);
            }
            if (StringsKt.B(checkRequestObj.getApkVersion())) {
                Context context2 = PlatformActualsKt.a;
                if (context2 == null) {
                    str4 = null;
                } else {
                    try {
                        str4 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                    } catch (Exception unused5) {
                        str4 = null;
                    }
                }
                if (str4 == null) {
                    str4 = "0";
                }
                checkRequestObj.K(str4);
            }
            if (StringsKt.B(checkRequestObj.getMobileModel())) {
                String str9 = Build.MODEL;
                if (str9 == null) {
                    str9 = "unknown-device";
                }
                checkRequestObj.T(str9);
            }
            if (StringsKt.B(checkRequestObj.getUserLanguage())) {
                String languageTag = Locale.getDefault().toLanguageTag();
                if (languageTag == null) {
                    languageTag = "en-IN";
                }
                checkRequestObj.c0(languageTag);
            }
            if (checkRequestObj.D().equalsIgnoreCase("polling") && checkRequestObj.getIsProductionDevice()) {
                if (checkRequestObj.getIsProductionDevice()) {
                    String accsSerialNumber = checkRequestObj.getAccsSerialNumber();
                    String contextKey = checkRequestObj.getContextKey();
                    long jA2 = Clock.System.a().a();
                    DevicePollingInfo.INSTANCE.getClass();
                    long mLastPollingInfo = DevicePollingInfo.Companion.a(androidKeyValueStorage3, accsSerialNumber, contextKey).getMLastPollingInfo();
                    if (mLastPollingInfo > 0 && jA2 - mLastPollingInfo < 86400000) {
                        OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Polling request rejected: 24-hour interval constraint violated");
                        libCussm2.l(strX, 311, "Early polling attempt");
                        return unit;
                    }
                } else {
                    OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "validatePollingConstraints: bypassing 24-hour check for non-production/staging device");
                }
            }
            String accsSerialNumber2 = checkRequestObj.getAccsSerialNumber();
            String modelId = checkRequestObj.getModelId();
            String product = checkRequestObj.getProduct();
            String internalName = checkRequestObj.getInternalName();
            String strG2 = checkRequestObj.g();
            String strR = checkRequestObj.r();
            long sourceVersion = checkRequestObj.getSourceVersion();
            boolean isProductionDevice = checkRequestObj.getIsProductionDevice();
            boolean isPRCDevice = checkRequestObj.getIsPRCDevice();
            StringBuilder sbT = l.t("Request fields: serial=", accsSerialNumber2, ", model=", modelId, ", product=");
            wa.o(sbT, product, ", internal=", internalName, ", carrier=");
            wa.o(sbT, strG2, ", manufacturer=", strR, ", sourceVersion=");
            sbT.append(sourceVersion);
            sbT.append(", isProd=");
            sbT.append(isProductionDevice);
            sbT.append(", isPRC=");
            sbT.append(isPRCDevice);
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), sbT.toString());
            if (StringsKt.B(checkRequestObj.getAccsSerialNumber()) || StringsKt.B(checkRequestObj.getModelId()) || StringsKt.B(checkRequestObj.getProduct())) {
                OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Required identity fields are blank. serial/model/product must be present.");
            }
            if (StringsKt.B(checkRequestObj.r())) {
                OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Manufacturer is blank. This may cause server-side rejection for some profiles.");
            }
            if (checkRequestObj.getIsPRCDevice()) {
                str2 = checkRequestObj.getIsProductionDevice() ? "moto-cds.svcmot.cn" : "ota-cn-sdc.blurdev.com";
            } else {
                str2 = checkRequestObj.getIsProductionDevice() ? "moto-cds.appspot.com" : "moto-cds-staging.appspot.com";
            }
            String strConcat = "/cds/upgrade/1/check/ctx/ota/key/".concat(strA);
            String strK = l.k("https://", str2, strConcat);
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), ">>> INITIATING CHECK UPDATE >>>");
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "URI: ".concat(strConcat));
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Full URL: ".concat(strK));
            String strName = libCussm2.o(strX).name();
            String mccmnc = checkRequestObj.getMccmnc();
            if (StringsKt.B(mccmnc)) {
                mccmnc = null;
            }
            String str10 = mccmnc != null ? "cellular" : str;
            Json json = CheckRequestBuilder.a;
            strName.getClass();
            String string2 = StringsKt.f0(checkRequestObj.g()).toString();
            if (string2.length() == 0) {
                string2 = "0";
            }
            String string3 = StringsKt.f0(checkRequestObj.r()).toString();
            if (string3.length() == 0) {
                string3 = "Motorola";
            }
            String strA2 = checkRequestObj.A();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.c(jsonObjectBuilder2, "id", checkRequestObj.getAccsSerialNumber());
            JsonElementBuildersKt.c(jsonObjectBuilder2, "idType", "serialNumber");
            JsonElementBuildersKt.b(jsonObjectBuilder2, "contentTimestamp", 0);
            JsonNull jsonNull = JsonNull.INSTANCE;
            jsonObjectBuilder2.b("deviceToken", jsonNull);
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.c(jsonObjectBuilder3, "serialNumber", checkRequestObj.getAccsSerialNumber());
            jsonObjectBuilder2.b("identityInfo", jsonObjectBuilder3.a());
            n3 n3Var = new n3(2, string3, checkRequestObj, string2);
            JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
            n3Var.i(jsonObjectBuilder4);
            jsonObjectBuilder2.b("deviceInfo", jsonObjectBuilder4.a());
            UpdateSessionInfo updateSessionInfo4 = updateSessionInfo;
            androidKeyValueStorage = androidKeyValueStorage3;
            libCussm = libCussm2;
            c = 0;
            o3 o3Var = new o3(checkRequestObj, strA2, str10, strName, 1);
            checkRequestObj2 = checkRequestObj;
            JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
            o3Var.i(jsonObjectBuilder5);
            jsonObjectBuilder2.b("extraInfo", jsonObjectBuilder5.a());
            jsonObjectBuilder2.b("reason", jsonNull);
            jsonObjectBuilder2.b("status", jsonNull);
            JsonElementBuildersKt.c(jsonObjectBuilder2, "triggeredBy", checkRequestObj2.D());
            String strB3 = CheckRequestBuilder.a.b(JsonObject.INSTANCE.serializer(), jsonObjectBuilder2.a());
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Payload: ".concat(strB3));
            Map mapG = MapsKt.g(new Pair("User-Agent", "motorola-ota-client"), new Pair("Content-Type", "application/json"), new Pair("Accept", "application/json"));
            String strD = checkRequestObj2.D();
            checkUpdateHandler$checkForUpdate$2.i = checkRequestObj2;
            checkUpdateHandler$checkForUpdate$2.j = strA;
            checkUpdateHandler$checkForUpdate$2.k = strX;
            checkUpdateHandler$checkForUpdate$2.l = updateSessionInfo4;
            checkUpdateHandler$checkForUpdate$2.o = 1;
            obj = "contentTimestamp";
            checkUpdateHandler = this;
            objC = checkUpdateHandler.c(strK, strB3, mapG, strD, checkUpdateHandler$checkForUpdate$2);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            updateSessionInfo2 = updateSessionInfo4;
            str3 = strX;
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UpdateSessionInfo updateSessionInfo5 = checkUpdateHandler$checkForUpdate$2.l;
            str3 = checkUpdateHandler$checkForUpdate$2.k;
            String str11 = checkUpdateHandler$checkForUpdate$2.j;
            CheckRequestObj checkRequestObj3 = checkUpdateHandler$checkForUpdate$2.i;
            ResultKt.b(objC);
            str = "unknown";
            androidKeyValueStorage = androidKeyValueStorage3;
            strA = str11;
            obj = "contentTimestamp";
            c = 0;
            checkRequestObj2 = checkRequestObj3;
            libCussm = libCussm2;
            updateSessionInfo2 = updateSessionInfo5;
        }
        WebResponse webResponse = (WebResponse) objC;
        int i4 = webResponse.a;
        String str12 = webResponse.b;
        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), wa.e(i4, "CHECK UPDATE RESPONSE [FINAL_BUILD_V5]: "));
        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "RAW_RESPONSE_FULL: " + str12);
        if (i4 != 200 || str12 == null) {
            String str13 = str3;
            OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), wa.e(i4, "Check Failed with code: "));
            OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Server Message: " + str12);
            if (i4 == 401) {
                i = 302;
            } else if (i4 == 403) {
                i = 304;
            } else if (i4 != 404) {
                i = 309;
            } else {
                i = 302;
            }
            OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), e3.e(webResponse.a, i, "Mapped transport code ", " to OTALib code "));
            libCussm.l(str13, i, "Check Fail");
        } else {
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Check Successful - 200 OK");
            if (checkRequestObj2.D().equalsIgnoreCase("polling")) {
                String accsSerialNumber3 = checkRequestObj2.getAccsSerialNumber();
                String contextKey2 = checkRequestObj2.getContextKey();
                long jA3 = Clock.System.a().a();
                DevicePollingInfo.INSTANCE.getClass();
                androidKeyValueStorage2 = androidKeyValueStorage;
                DevicePollingInfo devicePollingInfoA = DevicePollingInfo.Companion.a(androidKeyValueStorage2, accsSerialNumber3, contextKey2);
                devicePollingInfoA.c(jA3);
                androidKeyValueStorage2.a("otalib.device.polling." + accsSerialNumber3 + contextKey2, devicePollingInfoA.toString());
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Updated last polling timestamp for " + accsSerialNumber3 + "/" + contextKey2 + " to " + jA3);
            } else {
                androidKeyValueStorage2 = androidKeyValueStorage;
            }
            Json json2 = CheckResponseBuilder.a;
            try {
                JsonElement jsonElementC = CheckResponseBuilder.c(json2.c(str12));
                try {
                    KSerializer<CheckResponse> kSerializerSerializer = CheckResponse.INSTANCE.serializer();
                    kSerializerSerializer.getClass();
                    jsonElementC.getClass();
                    failure = (CheckResponse) TreeJsonDecoderKt.a(json2, jsonElementC, kSerializerSerializer);
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                checkResponseB = (CheckResponse) failure;
                if (checkResponseB == null) {
                    JsonObject jsonObject2 = jsonElementC instanceof JsonObject ? (JsonObject) jsonElementC : null;
                    if (jsonObject2 == null) {
                        checkResponseB = null;
                    } else {
                        JsonElement jsonElement6 = (JsonElement) jsonObject2.get("proceed");
                        boolean zBooleanValue = (jsonElement6 == null || (boolA2 = CheckResponseBuilder.a(jsonElement6)) == null) ? c : boolA2.booleanValue();
                        JsonElement jsonElement7 = (JsonElement) jsonObject2.get("trackingId");
                        if (jsonElement7 == null || (strB2 = CheckResponseBuilder.b(jsonElement7)) == null) {
                            JsonElement jsonElement8 = (JsonElement) jsonObject2.get("trackingID");
                            strB2 = jsonElement8 != null ? CheckResponseBuilder.b(jsonElement8) : null;
                            if (strB2 != null) {
                                str8 = strB2;
                            } else {
                                JsonElement jsonElement9 = (JsonElement) jsonObject2.get("tracking");
                                if (jsonElement9 != null) {
                                    strB2 = CheckResponseBuilder.b(jsonElement9);
                                    str8 = strB2;
                                } else {
                                    str8 = null;
                                }
                            }
                        } else {
                            str8 = strB2;
                        }
                        JsonElement jsonElement10 = (JsonElement) jsonObject2.get("contextKey");
                        String strB4 = jsonElement10 != null ? CheckResponseBuilder.b(jsonElement10) : null;
                        JsonElement jsonElement11 = (JsonElement) jsonObject2.get(obj);
                        if (jsonElement11 == null) {
                            jLongValue2 = 0;
                        } else {
                            JsonPrimitive jsonPrimitive = jsonElement11 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement11 : null;
                            if (jsonPrimitive == null) {
                                lE1 = null;
                            } else {
                                try {
                                    lE1 = Long.valueOf(JsonElementKt.h(jsonPrimitive));
                                } catch (JsonDecodingException unused6) {
                                    lE1 = null;
                                }
                                if (lE1 == null) {
                                    String h = jsonPrimitive instanceof JsonNull ? null : jsonPrimitive.getH();
                                    if (h != null) {
                                        lE1 = StringsKt.e0(h);
                                    } else {
                                        lE1 = null;
                                    }
                                }
                            }
                            if (lE1 != null) {
                                jLongValue2 = lE1.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                        }
                        JsonElement jsonElement12 = (JsonElement) jsonObject2.get("pollAfterSeconds");
                        if (jsonElement12 == null) {
                            jLongValue3 = 0;
                        } else {
                            JsonPrimitive jsonPrimitive2 = jsonElement12 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement12 : null;
                            if (jsonPrimitive2 == null) {
                                lE0 = null;
                            } else {
                                try {
                                    lE0 = Long.valueOf(JsonElementKt.h(jsonPrimitive2));
                                } catch (JsonDecodingException unused7) {
                                    lE0 = null;
                                }
                                if (lE0 == null) {
                                    String h2 = jsonPrimitive2 instanceof JsonNull ? null : jsonPrimitive2.getH();
                                    if (h2 != null) {
                                        lE0 = StringsKt.e0(h2);
                                    } else {
                                        lE0 = null;
                                    }
                                }
                            }
                            if (lE0 != null) {
                                jLongValue3 = lE0.longValue();
                            } else {
                                jLongValue3 = 0;
                            }
                        }
                        JsonElement jsonElement13 = (JsonElement) jsonObject2.get("smartUpdateBitmap");
                        if (jsonElement13 == null) {
                            iIntValue = -1;
                        } else {
                            JsonPrimitive jsonPrimitive3 = jsonElement13 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement13 : null;
                            if (jsonPrimitive3 != null) {
                                numE = JsonElementKt.e(jsonPrimitive3);
                                if (numE == null) {
                                    String h3 = jsonPrimitive3 instanceof JsonNull ? null : jsonPrimitive3.getH();
                                    if (h3 != null) {
                                        numE = StringsKt.d0(h3);
                                    } else {
                                        numE = null;
                                    }
                                }
                            } else {
                                numE = null;
                            }
                            if (numE != null) {
                                iIntValue = numE.intValue();
                            } else {
                                iIntValue = -1;
                            }
                        }
                        int i5 = iIntValue;
                        JsonElement jsonElement14 = (JsonElement) jsonObject2.get("uploadFailureLogs");
                        boolean zBooleanValue2 = (jsonElement14 == null || (boolA = CheckResponseBuilder.a(jsonElement14)) == null) ? c : boolA.booleanValue();
                        JsonElement jsonElement15 = (JsonElement) jsonObject2.get("contentResources");
                        if (jsonElement15 != null) {
                            try {
                                failure2 = (List) TreeJsonDecoderKt.a(json2, jsonElement15, new ArrayListSerializer(ContentResource.INSTANCE.serializer()));
                            } catch (Throwable th2) {
                                failure2 = new Result.Failure(th2);
                            }
                            if (failure2 instanceof Result.Failure) {
                                failure2 = null;
                            }
                            list = (List) failure2;
                        } else {
                            list = null;
                        }
                        Object obj2 = jsonObject2.get("content");
                        checkResponseB = new CheckResponse(zBooleanValue, str8, strB4, jLongValue2, jLongValue3, i5, list, obj2 instanceof JsonObject ? (JsonObject) obj2 : null, zBooleanValue2);
                        if (checkResponseB.getContent() == null) {
                            if (jsonElementC instanceof JsonObject) {
                                jsonObject = (JsonObject) jsonElementC;
                            } else {
                                jsonObject = null;
                            }
                            if (jsonObject != null) {
                                jsonObjectBuilder = new JsonObjectBuilder();
                                jsonElement2 = (JsonElement) jsonObject.get("version");
                                if (jsonElement2 != null) {
                                    jsonObjectBuilder.b("version", jsonElement2);
                                }
                                jsonElement3 = (JsonElement) jsonObject.get("url");
                                if (jsonElement3 != null) {
                                    jsonObjectBuilder.b("url", jsonElement3);
                                }
                                jsonElement4 = (JsonElement) jsonObject.get("size");
                                if (jsonElement4 != null) {
                                    jsonObjectBuilder.b("size", jsonElement4);
                                }
                                jsonElement5 = (JsonElement) jsonObject.get("md5");
                                if (jsonElement5 != null) {
                                    jsonObjectBuilder.b("md5_checksum", jsonElement5);
                                }
                                checkResponseB = CheckResponse.b(checkResponseB, jsonObjectBuilder.a());
                            }
                        }
                    }
                } else if (checkResponseB.getContent() == null) {
                    if (jsonElementC instanceof JsonObject) {
                        jsonObject = (JsonObject) jsonElementC;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null && (jsonObject.get("version") != null || jsonObject.get("url") != null)) {
                        jsonObjectBuilder = new JsonObjectBuilder();
                        jsonElement2 = (JsonElement) jsonObject.get("version");
                        if (jsonElement2 != null) {
                            jsonObjectBuilder.b("version", jsonElement2);
                        }
                        jsonElement3 = (JsonElement) jsonObject.get("url");
                        if (jsonElement3 != null) {
                            jsonObjectBuilder.b("url", jsonElement3);
                        }
                        jsonElement4 = (JsonElement) jsonObject.get("size");
                        if (jsonElement4 != null) {
                            jsonObjectBuilder.b("size", jsonElement4);
                        }
                        jsonElement5 = (JsonElement) jsonObject.get("md5");
                        if (jsonElement5 != null) {
                            jsonObjectBuilder.b("md5_checksum", jsonElement5);
                        }
                        checkResponseB = CheckResponse.b(checkResponseB, jsonObjectBuilder.a());
                    }
                }
            } catch (Exception e) {
                OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckResponseBuilder"), l.j("Parsing Failed: ", e.getMessage()));
                checkResponseB = null;
            }
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Server Check Response " + checkResponseB);
            if (checkResponseB == null || (strG = checkResponseB.getTrackingId()) == null) {
                strG = str;
            }
            updateSessionInfo2.v(strG);
            updateSessionInfo2.n(checkResponseB != null ? checkResponseB.getContentTimestamp() : 0L);
            if (checkResponseB == null || (jsonObjectC = checkResponseB.getContent()) == null || (jsonElement = (JsonElement) jsonObjectC.get("reportingTag")) == null || (string = jsonElement.toString()) == null) {
                strG0 = null;
            } else {
                char[] cArr = new char[1];
                cArr[c] = '\"';
                strG0 = StringsKt.g0(string, cArr);
            }
            updateSessionInfo2.r(strG0);
            updateSessionInfo2.w(checkResponseB != null ? checkResponseB.getUploadFailureLogs() : c);
            if (updateSessionInfo2.getLastHealthCheck() == 0) {
                updateSessionInfo2.p(Clock.System.a().a());
            }
            UpdateSessionInfo.INSTANCE.getClass();
            UpdateSessionInfo.Companion.c(androidKeyValueStorage2, str3, updateSessionInfo2, true);
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), l.l("Session Persisted for primaryKey: ", str3, " with TrackingID: ", updateSessionInfo2.getTrackingId()));
            AndroidDB androidDB = checkUpdateHandler.c;
            if (checkResponseB == null || !checkResponseB.getProceed()) {
                String str14 = str3;
                String accsSerialNumber4 = checkRequestObj2.getAccsSerialNumber();
                String modelId2 = checkRequestObj2.getModelId();
                String product2 = checkRequestObj2.getProduct();
                String internalName2 = checkRequestObj2.getInternalName();
                String strA3 = checkRequestObj2.A();
                StringBuilder sbT2 = l.t("Server says NO Update or HOLD (proceed=false) for serial=", accsSerialNumber4, ", model=", modelId2, ", product=");
                wa.o(sbT2, product2, ", internal=", internalName2, ", source=");
                sbT2.append(strA3);
                sbT2.append(", contextKey=");
                sbT2.append(strA);
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), sbT2.toString());
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "proceed=false usually means this exact identity/build tuple is not currently eligible in CDS (targeting list, campaign hold, or metadata mismatch).");
                AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(str14);
                if (androidDB$getDescription$1A == null || (state = androidDB$getDescription$1A.getState()) == null) {
                    state = ApplicationEnv.PackageState.f;
                }
                if (androidDB$getDescription$1A == null || state == ApplicationEnv.PackageState.f || state == ApplicationEnv.PackageState.o || state == ApplicationEnv.PackageState.g) {
                    libCussm.l(str14, 310, "No update available");
                    UpdateSessionInfo.Companion.a(androidKeyValueStorage2, str14);
                    OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Session cleaned up for primaryKey: " + str14 + " (no update)");
                } else {
                    OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), e3.m("Active update in progress for primaryKey=", str14, " (state=", state.name(), ") but server returned proceed=false. Gracefully aborting via failProgress to notify server of cancellation."));
                    libCussm.m(304, str14, "Campaign stopped or canceled by server", "CANCELED_BY_SERVER.");
                }
            } else {
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), l.j("Server says PROCEED with update. TrackingID: ", checkResponseB.getTrackingId()));
                MetaData metaDataC = CheckResponseBuilderKt.c(checkResponseB);
                String strD2 = checkRequestObj2.D();
                try {
                    MetaDataOverrideUtils.a(metaDataC, strD2);
                } catch (Exception e2) {
                    OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), l.l("Error applying metadata override for trigger=", strD2, ": ", e2.getMessage()));
                }
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Parsed policy from response: wifiOnly=" + metaDataC.v() + ", forceCell=" + metaDataC.s() + ", size=" + metaDataC.i() + ", wifiUrl=" + metaDataC.get_wifiUrl() + ", cellUrl=" + metaDataC.get_cellularUrl() + ", selectedUrl=" + metaDataC.o());
                String str15 = metaDataC.get_displayVersion();
                if (str15 == null) {
                    str15 = metaDataC.get_version();
                    if (StringsKt.B(str15)) {
                        str15 = null;
                    }
                } else {
                    if (StringsKt.B(str15)) {
                        str15 = null;
                    }
                    if (str15 == null) {
                        str15 = metaDataC.get_version();
                        if (StringsKt.B(str15)) {
                            str15 = null;
                        }
                    }
                }
                String strD3 = checkRequestObj2.D();
                if (strD3.equalsIgnoreCase("user")) {
                    str5 = "user initiated upgrade";
                } else if (strD3.equalsIgnoreCase("setup")) {
                    str5 = "setup initiated upgrade";
                } else {
                    str5 = strD3.equalsIgnoreCase("pairing") ? "pairing initiated upgrade" : "An Upgrade";
                }
                if (metaDataC.i() <= 0) {
                    libCussm.l(str3, 303, str5.concat(" : size of package not proper"));
                } else {
                    String sourceSha1 = checkRequestObj2.getSourceSha1();
                    String string4 = sourceSha1 != null ? StringsKt.f0(sourceSha1).toString() : null;
                    if (string4 == null) {
                        string4 = "";
                    }
                    String str16 = metaDataC.get_targetSha1();
                    String string5 = str16 != null ? StringsKt.f0(str16).toString() : null;
                    String str17 = string5 == null ? "" : string5;
                    if (string4.length() <= 0 || str17.length() <= 0) {
                        if (str15 == null || StringsKt.B(str15)) {
                            libCussm.l(str3, 303, str5.concat(":target version and Sha1 both are empty failing the update"));
                        } else {
                            Long lE3 = StringsKt.e0(str15);
                            if (lE3 == null) {
                                libCussm.l(str3, 303, str5.concat(" : target version exception display version is not integer, looks like sha1 based campaign"));
                            } else if (lE3.longValue() <= checkRequestObj2.getSourceVersion()) {
                                libCussm.l(str3, 310, str5.concat(" : target version is less than source"));
                            } else if (checkRequestObj2.getAssetVersion() <= 0 || lE3.longValue() > checkRequestObj2.getAssetVersion()) {
                                trackingId = updateSessionInfo2.getTrackingId();
                                if (trackingId == null) {
                                    str6 = str3;
                                } else {
                                    str7 = trackingId.length() > 20 ? trackingId : null;
                                    if (str7 == null) {
                                        str6 = str3;
                                    } else {
                                        str6 = str7;
                                    }
                                }
                                String str18 = str3;
                                androidDB.a.d(new d0(androidDB, str18, Clock.System.a().a(), MetaDataBuilder.b(metaDataC), str6, metaDataC));
                                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Database Entry Inserted: " + str18 + " using info=" + str6);
                                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Triggering State Machine Heartbeat...");
                                libCussm.u();
                            } else {
                                libCussm.l(str3, 308, str5 + ": Target version " + str15 + " is less than or equal to asset version " + checkRequestObj2.getAssetVersion());
                            }
                        }
                    } else if (str17.equalsIgnoreCase(string4)) {
                        libCussm.l(str3, 310, str5.concat(" : target sha1 is same as source sha1"));
                    } else {
                        trackingId = updateSessionInfo2.getTrackingId();
                        if (trackingId == null) {
                            str6 = str3;
                        } else {
                            if (trackingId.length() > 20) {
                            }
                            if (str7 == null) {
                                str6 = str3;
                            } else {
                                str6 = str7;
                            }
                        }
                        String str19 = str3;
                        androidDB.a.d(new d0(androidDB, str19, Clock.System.a().a(), MetaDataBuilder.b(metaDataC), str6, metaDataC));
                        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Database Entry Inserted: " + str19 + " using info=" + str6);
                        OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), "Triggering State Machine Heartbeat...");
                        libCussm.u();
                    }
                }
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e8 -> B:39:0x00ee). Please report as a decompilation issue!!! */
    public final Object c(String str, String str2, Map map, String str3, ContinuationImpl continuationImpl) {
        CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$1;
        int i;
        Object objC;
        String str4;
        int i2;
        WebResponse webResponse;
        int i3;
        String str5;
        int i4;
        int i5;
        CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$2;
        int i6;
        String str6 = str2;
        Map map2 = map;
        if (continuationImpl instanceof CheckUpdateHandler$performCheckRequestWithRetry$1) {
            checkUpdateHandler$performCheckRequestWithRetry$1 = (CheckUpdateHandler$performCheckRequestWithRetry$1) continuationImpl;
            int i7 = checkUpdateHandler$performCheckRequestWithRetry$1.p;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                checkUpdateHandler$performCheckRequestWithRetry$1.p = i7 - Integer.MIN_VALUE;
            } else {
                checkUpdateHandler$performCheckRequestWithRetry$1 = new CheckUpdateHandler$performCheckRequestWithRetry$1(this, continuationImpl);
            }
        } else {
            checkUpdateHandler$performCheckRequestWithRetry$1 = new CheckUpdateHandler$performCheckRequestWithRetry$1(this, continuationImpl);
        }
        Object objC2 = checkUpdateHandler$performCheckRequestWithRetry$1.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i8 = checkUpdateHandler$performCheckRequestWithRetry$1.p;
        WebService webService = this.d;
        int i9 = 1;
        if (i8 == 0) {
            ResultKt.b(objC2);
            i = StringsKt.w(str3, "user", true) ? 1 : 3;
            checkUpdateHandler$performCheckRequestWithRetry$1.i = str;
            checkUpdateHandler$performCheckRequestWithRetry$1.j = str6;
            checkUpdateHandler$performCheckRequestWithRetry$1.k = map2;
            checkUpdateHandler$performCheckRequestWithRetry$1.l = i;
            checkUpdateHandler$performCheckRequestWithRetry$1.m = 1;
            checkUpdateHandler$performCheckRequestWithRetry$1.p = 1;
            objC = webService.c(str, str6, map2, checkUpdateHandler$performCheckRequestWithRetry$1);
            if (objC != coroutineSingletons) {
                str4 = str;
                i2 = 1;
            }
            return coroutineSingletons;
        }
        if (i8 == 1) {
            i2 = checkUpdateHandler$performCheckRequestWithRetry$1.m;
            int i10 = checkUpdateHandler$performCheckRequestWithRetry$1.l;
            map2 = checkUpdateHandler$performCheckRequestWithRetry$1.k;
            String str7 = checkUpdateHandler$performCheckRequestWithRetry$1.j;
            str4 = checkUpdateHandler$performCheckRequestWithRetry$1.i;
            ResultKt.b(objC2);
            i = i10;
            str6 = str7;
            objC = objC2;
        } else {
            if (i8 == 2) {
                i2 = checkUpdateHandler$performCheckRequestWithRetry$1.m;
                i4 = checkUpdateHandler$performCheckRequestWithRetry$1.l;
                map2 = checkUpdateHandler$performCheckRequestWithRetry$1.k;
                str5 = checkUpdateHandler$performCheckRequestWithRetry$1.j;
                str4 = checkUpdateHandler$performCheckRequestWithRetry$1.i;
                ResultKt.b(objC2);
                i3 = 1;
                i2++;
                checkUpdateHandler$performCheckRequestWithRetry$1.i = str4;
                checkUpdateHandler$performCheckRequestWithRetry$1.j = str5;
                checkUpdateHandler$performCheckRequestWithRetry$1.k = map2;
                checkUpdateHandler$performCheckRequestWithRetry$1.l = i4;
                checkUpdateHandler$performCheckRequestWithRetry$1.m = i2;
                checkUpdateHandler$performCheckRequestWithRetry$1.p = 3;
                objC2 = webService.c(str4, str5, map2, checkUpdateHandler$performCheckRequestWithRetry$1);
                if (objC2 != coroutineSingletons) {
                    CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$3 = checkUpdateHandler$performCheckRequestWithRetry$1;
                    i5 = i4;
                    str6 = str5;
                    checkUpdateHandler$performCheckRequestWithRetry$2 = checkUpdateHandler$performCheckRequestWithRetry$3;
                }
                return coroutineSingletons;
            }
            if (i8 != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = checkUpdateHandler$performCheckRequestWithRetry$1.m;
            int i11 = checkUpdateHandler$performCheckRequestWithRetry$1.l;
            map2 = checkUpdateHandler$performCheckRequestWithRetry$1.k;
            String str8 = checkUpdateHandler$performCheckRequestWithRetry$1.j;
            str4 = checkUpdateHandler$performCheckRequestWithRetry$1.i;
            ResultKt.b(objC2);
            CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$4 = checkUpdateHandler$performCheckRequestWithRetry$1;
            i5 = i11;
            str6 = str8;
            checkUpdateHandler$performCheckRequestWithRetry$2 = checkUpdateHandler$performCheckRequestWithRetry$4;
            i3 = 1;
        }
        CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$5 = checkUpdateHandler$performCheckRequestWithRetry$2;
        webResponse = (WebResponse) objC2;
        i = i5;
        checkUpdateHandler$performCheckRequestWithRetry$1 = checkUpdateHandler$performCheckRequestWithRetry$5;
        i9 = i3;
        if (i2 < i || (i6 = webResponse.a) != 401) {
            if (i2 > i9) {
                OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), e3.e(i2, webResponse.a, "checkForUpdate completed in ", " attempt(s) with code="));
            }
            return webResponse;
        }
        i3 = i9;
        OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), wa.d(i2, i6, "checkForUpdate attempt ", " failed with code=", "; retrying"));
        checkUpdateHandler$performCheckRequestWithRetry$1.i = str4;
        checkUpdateHandler$performCheckRequestWithRetry$1.j = str6;
        checkUpdateHandler$performCheckRequestWithRetry$1.k = map2;
        checkUpdateHandler$performCheckRequestWithRetry$1.l = i;
        checkUpdateHandler$performCheckRequestWithRetry$1.m = i2;
        checkUpdateHandler$performCheckRequestWithRetry$1.p = 2;
        if (DelayKt.b(this.j, checkUpdateHandler$performCheckRequestWithRetry$1) != coroutineSingletons) {
            str5 = str6;
            i4 = i;
            i2++;
            checkUpdateHandler$performCheckRequestWithRetry$1.i = str4;
            checkUpdateHandler$performCheckRequestWithRetry$1.j = str5;
            checkUpdateHandler$performCheckRequestWithRetry$1.k = map2;
            checkUpdateHandler$performCheckRequestWithRetry$1.l = i4;
            checkUpdateHandler$performCheckRequestWithRetry$1.m = i2;
            checkUpdateHandler$performCheckRequestWithRetry$1.p = 3;
            objC2 = webService.c(str4, str5, map2, checkUpdateHandler$performCheckRequestWithRetry$1);
            if (objC2 != coroutineSingletons) {
                CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$6 = checkUpdateHandler$performCheckRequestWithRetry$1;
                i5 = i4;
                str6 = str5;
                checkUpdateHandler$performCheckRequestWithRetry$2 = checkUpdateHandler$performCheckRequestWithRetry$6;
                CheckUpdateHandler$performCheckRequestWithRetry$1 checkUpdateHandler$performCheckRequestWithRetry$7 = checkUpdateHandler$performCheckRequestWithRetry$2;
                webResponse = (WebResponse) objC2;
                i = i5;
                checkUpdateHandler$performCheckRequestWithRetry$1 = checkUpdateHandler$performCheckRequestWithRetry$7;
                i9 = i3;
                if (i2 < i) {
                }
                if (i2 > i9) {
                    OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), e3.e(i2, webResponse.a, "checkForUpdate completed in ", " attempt(s) with code="));
                }
                return webResponse;
            }
        }
        return coroutineSingletons;
        webResponse = (WebResponse) objC;
        if (i2 < i) {
        }
        if (i2 > i9) {
            OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b("CheckUpdateHandler"), e3.e(i2, webResponse.a, "checkForUpdate completed in ", " attempt(s) with code="));
        }
        return webResponse;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        if (r4 == r6) goto L42;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e1 -> B:14:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r18, java.lang.String r19, java.util.Map r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.main.checkUpdate.CheckUpdateHandler.d(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
