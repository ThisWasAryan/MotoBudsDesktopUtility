package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zd implements Function2 {
    public final /* synthetic */ int f = 2;
    public final /* synthetic */ Serializable g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Serializable i;
    public final /* synthetic */ Object j;

    public /* synthetic */ zd(QiraOobeFragment qiraOobeFragment, String str, String str2, Modifier modifier, int i) {
        AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BUDS_COMBINED;
        this.h = qiraOobeFragment;
        this.g = str;
        this.i = str2;
        this.j = modifier;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i = this.f;
        Unit unit = Unit.a;
        Object obj3 = this.j;
        Serializable serializable = this.i;
        Serializable serializable2 = this.g;
        Object obj4 = this.h;
        switch (i) {
            case 0:
                RealBufferedSource realBufferedSource = (RealBufferedSource) obj4;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) serializable2;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) serializable;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) obj3;
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 21589) {
                    return unit;
                }
                if (jLongValue >= 1) {
                    byte b = realBufferedSource.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue >= j) {
                        if (z) {
                            objectRef.f = Integer.valueOf(realBufferedSource.c());
                        }
                        if (z2) {
                            objectRef2.f = Integer.valueOf(realBufferedSource.c());
                        }
                        if (!z3) {
                            return unit;
                        }
                        objectRef3.f = Integer.valueOf(realBufferedSource.c());
                        return unit;
                    }
                    y5.j("bad zip: extended timestamp extra too short");
                } else {
                    y5.j("bad zip: extended timestamp extra too short");
                }
                return null;
            case 1:
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) serializable2;
                RealBufferedSource realBufferedSource2 = (RealBufferedSource) obj4;
                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) serializable;
                Ref.ObjectRef objectRef6 = (Ref.ObjectRef) obj3;
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    return unit;
                }
                if (objectRef4.f != null) {
                    y5.j("bad zip: NTFS extra attribute tag 0x0001 repeated");
                } else {
                    if (jLongValue2 == 24) {
                        objectRef4.f = Long.valueOf(realBufferedSource2.d());
                        objectRef5.f = Long.valueOf(realBufferedSource2.d());
                        objectRef6.f = Long.valueOf(realBufferedSource2.d());
                        return unit;
                    }
                    y5.j("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
                return null;
            default:
                AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BUDS_COMBINED;
                ((Integer) obj2).getClass();
                ((QiraOobeFragment) obj4).u0((String) serializable2, (String) serializable, (Modifier) obj3, (Composer) obj, RecomposeScopeImplKt.a(385));
                return unit;
        }
    }

    public /* synthetic */ zd(Ref.ObjectRef objectRef, RealBufferedSource realBufferedSource, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        this.g = objectRef;
        this.h = realBufferedSource;
        this.i = objectRef2;
        this.j = objectRef3;
    }

    public /* synthetic */ zd(RealBufferedSource realBufferedSource, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        this.h = realBufferedSource;
        this.g = objectRef;
        this.i = objectRef2;
        this.j = objectRef3;
    }
}
