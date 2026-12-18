package com.google.android.play.core.review;

import android.app.PendingIntent;
import defpackage.h9;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zza extends ReviewInfo {
    public final PendingIntent f;
    public final boolean g;

    public zza(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            h9.l("Null pendingIntent");
            throw null;
        }
        this.f = pendingIntent;
        this.g = z;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    public final PendingIntent a() {
        return this.f;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    public final boolean b() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReviewInfo)) {
            return false;
        }
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        return this.f.equals(reviewInfo.a()) && this.g == reviewInfo.b();
    }

    public final int hashCode() {
        return (true != this.g ? 1237 : 1231) ^ ((this.f.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f.toString() + ", isNoOp=" + this.g + "}";
    }
}
