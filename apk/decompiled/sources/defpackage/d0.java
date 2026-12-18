package defpackage;

import android.icu.util.TimeUnit;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListScope$items$1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnitKt;
import app.cash.sqldelight.TransactionWithoutReturn;
import com.motorola.motobuds.common.Utils;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.db.OTALibQueries;
import com.motorola.otalib.db.VersionEntity;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d0 implements Function1 {
    public final /* synthetic */ int f = 1;
    public final /* synthetic */ long g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d0(AndroidDB androidDB, String str, long j, String str2, String str3, MetaData metaData) {
        this.h = androidDB;
        this.i = str;
        this.g = j;
        this.j = str2;
        this.k = str3;
        this.l = metaData;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [byte[], java.io.Serializable] */
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        switch (i) {
            case 0:
                final List list = (List) obj6;
                final ContextScope contextScope = (ContextScope) obj5;
                final LazyListState lazyListState = (LazyListState) obj4;
                final State state = (State) obj3;
                final TimeUnit timeUnit = (TimeUnit) obj2;
                LazyListScope lazyListScope = (LazyListScope) obj;
                lazyListScope.getClass();
                int size = list.size();
                final long j = this.g;
                lazyListScope.b(size, LazyListScope$items$1.g, new ComposableLambdaImpl(-11758808, new Function4() { // from class: f0
                    @Override // kotlin.jvm.functions.Function4
                    public final Object k(Object obj7, Object obj8, Object obj9, Object obj10) {
                        long jB;
                        final int iIntValue = ((Integer) obj8).intValue();
                        Composer composer = (Composer) obj9;
                        int iIntValue2 = ((Integer) obj10).intValue();
                        ((LazyItemScope) obj7).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= composer.h(iIntValue) ? 32 : 16;
                        }
                        if ((iIntValue2 & 145) == 144 && composer.r()) {
                            composer.v();
                        } else {
                            int iIntValue3 = ((Number) list.get(iIntValue)).intValue();
                            boolean z = iIntValue == ((Number) state.getF()).intValue();
                            Modifier modifierK = SizeKt.c(Modifier.Companion.f, 40.0f).K(SizeKt.a);
                            composer.e(-1746271574);
                            final ContextScope contextScope2 = contextScope;
                            boolean zK = composer.k(contextScope2);
                            final LazyListState lazyListState2 = lazyListState;
                            boolean zI = ((iIntValue2 & 112) == 32) | zK | composer.I(lazyListState2);
                            Object objF = composer.f();
                            if (zI || objF == Composer.Companion.a) {
                                objF = new Function0() { // from class: com.motorola.motobuds.ui.fragment.b
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        BuildersKt.c(contextScope2, null, null, new AmbientSoundFragmentKt$WheelPicker$2$1$1$1$1$1$1(lazyListState2, iIntValue, null), 3);
                                        return Unit.a;
                                    }
                                };
                                composer.C(objF);
                            }
                            composer.G();
                            Modifier modifierC = ClickableKt.c(7, modifierK, (Function0) objF, false);
                            composer.e(733328855);
                            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer);
                            composer.e(-1323940314);
                            int p = composer.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                            ComposeUiNode.b.getClass();
                            Function0 function0 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierC);
                            if (composer.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer.q();
                            if (composer.getO()) {
                                composer.t(function0);
                            } else {
                                composer.A();
                            }
                            Updater.a(composer, measurePolicyC, ComposeUiNode.Companion.g);
                            Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function2 = ComposeUiNode.Companion.j;
                            if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                                e3.t(p, composer, p, function2);
                            }
                            l.w(0, composableLambdaImplC, new SkippableUpdater(composer), composer, 2058660585);
                            String strC = z ? Utils.c(Integer.valueOf(iIntValue3), timeUnit) : String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue3)}, 1));
                            TextStyle textStyle = MaterialTheme.b(composer).j;
                            long jB2 = z ? TextUnitKt.b(24) : TextUnitKt.b(16);
                            FontWeight fontWeight = z ? FontWeight.m : FontWeight.k;
                            if (z) {
                                composer.e(-1055702279);
                                composer.G();
                                jB = j;
                            } else {
                                composer.e(-1055700352);
                                jB = Color.b(0.5f, MaterialTheme.a(composer).s);
                                composer.G();
                            }
                            TextKt.b(strC, null, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, TextStyle.a(textStyle, jB, jB2, fontWeight, null, 0L, 0L, null, 16777208), composer, 0, 0, 65022);
                            e3.v(composer);
                        }
                        return Unit.a;
                    }
                }, true));
                break;
            default:
                AndroidDB androidDB = (AndroidDB) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                MetaData metaData = (MetaData) obj2;
                ((TransactionWithoutReturn) obj).getClass();
                OTALibQueries oTALibQueries = androidDB.a;
                if (((VersionEntity) oTALibQueries.e(str).c()) == null) {
                    long j2 = this.g;
                    Long lValueOf = Long.valueOf(j2 / 1000);
                    ?? S = StringsKt.s(str2);
                    oTALibQueries.getClass();
                    oTALibQueries.a.a(551987007, "INSERT OR IGNORE INTO VersionEntity (time, version, state, repository, metadata, status, info, dirty, updateVia)\nVALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)", new o3((Object) lValueOf, str, (Serializable) S, str3, 3));
                    oTALibQueries.b(551987007, new aa(13));
                    OTALibQueries oTALibQueries2 = androidDB.a;
                    Long lValueOf2 = Long.valueOf(j2);
                    String str4 = metaData.get_minVersion();
                    String str5 = metaData.get_version();
                    String str6 = metaData.get_reportingTag();
                    String str7 = metaData.get_trackingId();
                    String str8 = metaData.get_sourceSha1();
                    String str9 = str8 == null ? "" : str8;
                    String str10 = metaData.get_targetSha1();
                    oTALibQueries2.f(lValueOf2, str, str4, str5, "Notified", "RS_TEMP_OK", str3, "CDS", str6, str7, str9, str10 == null ? "" : str10);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ d0(List list, ContextScope contextScope, LazyListState lazyListState, State state, TimeUnit timeUnit, long j) {
        this.h = list;
        this.i = contextScope;
        this.j = lazyListState;
        this.k = state;
        this.l = timeUnit;
        this.g = j;
    }
}
