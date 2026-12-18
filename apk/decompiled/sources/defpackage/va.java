package defpackage;

import com.motorola.otalib.db.VersionEntity;
import kotlin.jvm.functions.Function9;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class va implements Function9 {
    @Override // kotlin.jvm.functions.Function9
    public final Object q(Object obj, String str, String str2, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Number number) {
        return new VersionEntity((Long) obj, str, str2, (String) obj2, (byte[]) obj3, (String) obj4, (String) obj5, (Boolean) obj6, ((Long) number).longValue());
    }
}
