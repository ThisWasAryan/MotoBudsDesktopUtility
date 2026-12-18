package com.motorola.otalib.common.Environment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.TransactionWithoutReturn;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.common.metaData.builder.MetaDataBuilder;
import com.motorola.otalib.db.OTALibDatabase;
import com.motorola.otalib.db.OTALibQueries;
import com.motorola.otalib.db.StatusEntity;
import com.motorola.otalib.db.VersionEntity;
import defpackage.aa;
import defpackage.d8;
import defpackage.q1;
import defpackage.s6;
import defpackage.ua;
import defpackage.v2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.Clock;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/AndroidDB;", "Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class AndroidDB implements ApplicationEnv.Database {
    public final OTALibQueries a;

    public AndroidDB(OTALibDatabase oTALibDatabase) {
        this.a = oTALibDatabase.getB();
    }

    public final AndroidDB$getDescription$1 a(String str) {
        str.getClass();
        VersionEntity versionEntity = (VersionEntity) this.a.e(str).c();
        if (versionEntity == null) {
            return null;
        }
        return new AndroidDB$getDescription$1(versionEntity);
    }

    public final List b() {
        List listB = QueryKt.a(-693003407, new String[]{"VersionEntity"}, this.a.a, "getVersions", "SELECT version FROM VersionEntity", new aa(19)).b();
        if (listB.isEmpty()) {
            return null;
        }
        return listB;
    }

    public final AndroidDB$entityToStatus$1 c() {
        StatusEntity statusEntity = (StatusEntity) QueryKt.a(-1167455185, new String[]{"StatusEntity"}, this.a.a, "getLatestStatus", "SELECT * FROM StatusEntity ORDER BY id ASC LIMIT 1", new d8(12, new ua())).c();
        if (statusEntity == null) {
            return null;
        }
        return new AndroidDB$entityToStatus$1(statusEntity);
    }

    public final void d(String str) {
        OTALibQueries oTALibQueries = this.a;
        oTALibQueries.getClass();
        oTALibQueries.a.a(-2035980524, "DELETE FROM VersionEntity WHERE version = ?", new v2(str, 16));
        oTALibQueries.b(-2035980524, new aa(16));
    }

    public final void e(int i) {
        OTALibQueries oTALibQueries = this.a;
        oTALibQueries.a.a(554520118, "DELETE FROM StatusEntity WHERE id = ?", new s6(i, 1));
        oTALibQueries.b(554520118, new aa(12));
    }

    public final boolean f(final String str, final ApplicationEnv.PackageState packageState, boolean z, final String str2, final String str3, final String str4) throws Throwable {
        String str5;
        str.getClass();
        packageState.getClass();
        str3.getClass();
        str4.getClass();
        if (packageState == ApplicationEnv.PackageState.o) {
            str5 = z ? "RS_OK" : "RS_FAIL";
        } else {
            str5 = "RS_TEMP_OK";
        }
        final String str6 = str5;
        OTALibQueries oTALibQueries = this.a;
        final VersionEntity versionEntity = (VersionEntity) oTALibQueries.e(str).c();
        if (versionEntity != null) {
            final long jA = Clock.System.a().a();
            Json json = MetaDataBuilder.a;
            byte[] bArr = versionEntity.e;
            final MetaData metaDataA = MetaDataBuilder.a(bArr != null ? StringsKt.p(bArr) : "");
            if (metaDataA == null) {
                return false;
            }
            final boolean z2 = !StringsKt.m(str3, "PreInstallHealthCheck", true) && (str2 == null || !StringsKt.m(str2, "PreInstallHealthCheck", true)) && versionEntity.c.equals(packageState.name()) && Intrinsics.a(versionEntity.f, str6);
            oTALibQueries.d(new Function1() { // from class: s0
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    ((TransactionWithoutReturn) obj).getClass();
                    AndroidDB androidDB = this.f;
                    OTALibQueries oTALibQueries2 = androidDB.a;
                    long j = jA;
                    Long lValueOf = Long.valueOf(j / 1000);
                    ApplicationEnv.PackageState packageState2 = packageState;
                    String strName = packageState2.name();
                    Boolean bool = versionEntity.h;
                    String str7 = str6;
                    String strL = str2;
                    String str8 = str;
                    oTALibQueries2.g(lValueOf, strName, str7, strL, bool, str8);
                    if (!z2) {
                        String str9 = str3;
                        if (!StringsKt.B(str9)) {
                            if (strL == null) {
                                strL = "";
                            }
                            strL = e3.l(str9, " : ", strL);
                        }
                        String str10 = strL;
                        OTALibQueries oTALibQueries3 = androidDB.a;
                        Long lValueOf2 = Long.valueOf(j);
                        MetaData metaData = metaDataA;
                        String str11 = metaData.get_minVersion();
                        String str12 = metaData.get_version();
                        String strName2 = packageState2.name();
                        String str13 = metaData.get_reportingTag();
                        String str14 = metaData.get_trackingId();
                        String str15 = metaData.get_sourceSha1();
                        String str16 = str15 == null ? "" : str15;
                        String str17 = metaData.get_targetSha1();
                        oTALibQueries3.f(lValueOf2, str8, str11, str12, strName2, str7, str10, str4, str13, str14, str16, str17 == null ? "" : str17);
                    }
                    return Unit.a;
                }
            });
        }
        return true;
    }

    public final boolean g(final String str, final ApplicationEnv.PackageState packageState, final String str2) throws Throwable {
        str.getClass();
        packageState.getClass();
        OTALibQueries oTALibQueries = this.a;
        final VersionEntity versionEntity = (VersionEntity) oTALibQueries.e(str).c();
        if (versionEntity != null) {
            final long jA = Clock.System.a().a();
            Json json = MetaDataBuilder.a;
            byte[] bArr = versionEntity.e;
            final MetaData metaDataA = MetaDataBuilder.a(bArr != null ? StringsKt.p(bArr) : "");
            if (metaDataA == null) {
                return false;
            }
            final boolean zEquals = versionEntity.c.equals(packageState.name());
            oTALibQueries.d(new Function1() { // from class: t0
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    ((TransactionWithoutReturn) obj).getClass();
                    AndroidDB androidDB = this.f;
                    OTALibQueries oTALibQueries2 = androidDB.a;
                    long j = jA;
                    Long lValueOf = Long.valueOf(j / 1000);
                    ApplicationEnv.PackageState packageState2 = packageState;
                    String strName = packageState2.name();
                    VersionEntity versionEntity2 = versionEntity;
                    Boolean bool = versionEntity2.h;
                    String str3 = str2;
                    String str4 = str;
                    oTALibQueries2.g(lValueOf, strName, "RS_TEMP_OK", str3, bool, str4);
                    if (!zEquals) {
                        OTALibQueries oTALibQueries3 = androidDB.a;
                        Long lValueOf2 = Long.valueOf(j);
                        MetaData metaData = metaDataA;
                        String str5 = metaData.get_minVersion();
                        String str6 = metaData.get_version();
                        String strName2 = packageState2.name();
                        String str7 = versionEntity2.d;
                        String str8 = metaData.get_reportingTag();
                        String str9 = metaData.get_trackingId();
                        String str10 = metaData.get_sourceSha1();
                        String str11 = str10 == null ? "" : str10;
                        String str12 = metaData.get_targetSha1();
                        oTALibQueries3.f(lValueOf2, str4, str5, str6, strName2, "RS_TEMP_OK", str3, str7, str8, str9, str11, str12 == null ? "" : str12);
                    }
                    return Unit.a;
                }
            });
        }
        return true;
    }

    public final boolean h(String str, String str2) {
        str2.getClass();
        byte[] bArrS = StringsKt.s(str);
        OTALibQueries oTALibQueries = this.a;
        oTALibQueries.getClass();
        oTALibQueries.a.a(840403229, "UPDATE VersionEntity SET metadata = ? WHERE version = ?", new q1(bArrS, 27, str2));
        oTALibQueries.b(840403229, new aa(17));
        return true;
    }
}
