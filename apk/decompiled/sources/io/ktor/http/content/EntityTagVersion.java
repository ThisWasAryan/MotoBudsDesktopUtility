package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import io.ktor.http.HeaderValueWithParametersKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/content/EntityTagVersion;", "Lio/ktor/http/content/Version;", "Companion", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class EntityTagVersion implements Version {
    public static final EntityTagVersion d = new EntityTagVersion("*", false);
    public final String a;
    public final boolean b;
    public final String c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/EntityTagVersion$Companion;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static EntityTagVersion a(String str) {
            boolean z;
            if (str.equals("*")) {
                return EntityTagVersion.d;
            }
            if (StringsKt.S(str, "W/", false)) {
                str = StringsKt.r(2, str);
                z = true;
            } else {
                z = false;
            }
            if (!StringsKt.S(str, "\"", false)) {
                str = HeaderValueWithParametersKt.a(str);
            }
            return new EntityTagVersion(str, z);
        }
    }

    public EntityTagVersion(String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = (str.equals("*") || StringsKt.S(str, "\"", false)) ? str : HeaderValueWithParametersKt.a(str);
        if (z && str.equals(d.a)) {
            j.x("Entity tag '*' could not be weak.");
            throw null;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = this.a.charAt(i);
            if ((Intrinsics.b(cCharAt, 32) <= 0 || cCharAt == '\"') && i != 0 && i != this.a.length() - 1) {
                throw new IllegalArgumentException(("Character '" + cCharAt + "' is not allowed in entity-tag.").toString());
            }
        }
    }

    public final VersionCheckResult a(List list) {
        EntityTagVersion entityTagVersion = d;
        if (list.contains(entityTagVersion)) {
            return VersionCheckResult.f;
        }
        boolean z = false;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EntityTagVersion entityTagVersion2 = (EntityTagVersion) it.next();
                if ((equals(entityTagVersion) || Intrinsics.a(entityTagVersion2, entityTagVersion)) ? true : Intrinsics.a(this.c, entityTagVersion2.c)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? VersionCheckResult.g : VersionCheckResult.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntityTagVersion)) {
            return false;
        }
        EntityTagVersion entityTagVersion = (EntityTagVersion) obj;
        return this.a.equals(entityTagVersion.a) && this.b == entityTagVersion.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntityTagVersion(etag=");
        sb.append(this.a);
        sb.append(", weak=");
        return l.q(sb, this.b, ')');
    }
}
