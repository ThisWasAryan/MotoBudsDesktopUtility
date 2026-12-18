package com.google.firebase.platforminfo;

import defpackage.h9;
import defpackage.l;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class AutoValue_LibraryVersion extends LibraryVersion {
    public final String a;
    public final String b;

    public AutoValue_LibraryVersion(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            h9.l("Null version");
            throw null;
        }
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    public final String a() {
        return this.a;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LibraryVersion)) {
            return false;
        }
        LibraryVersion libraryVersion = (LibraryVersion) obj;
        return this.a.equals(libraryVersion.a()) && this.b.equals(libraryVersion.b());
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.a);
        sb.append(", version=");
        return l.p(sb, this.b, "}");
    }
}
