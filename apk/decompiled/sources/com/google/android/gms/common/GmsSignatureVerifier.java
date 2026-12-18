package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.common.zzag;
import com.google.errorprone.annotations.RestrictedInheritance;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ShowFirstParty
@KeepForSdk
@RestrictedInheritance(allowedOnPath = ".*javatests/com/google/android/gmscore/integ/client/common/robolectric/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GmsSignatureVerifier {
    static {
        zzz zzzVar = new zzz();
        zzzVar.a = "com.google.android.gms";
        zzzVar.b = 204200000L;
        zzi zziVar = zzn.d;
        zzzVar.c = zzag.m(zzag.p(zziVar.g(), zzn.b.g()));
        zzh zzhVar = zzn.c;
        zzzVar.d = zzag.m(zzag.p(zzhVar.g(), zzn.a.g()));
        zzzVar.a();
        zzz zzzVar2 = new zzz();
        zzzVar2.a = "com.android.vending";
        zzzVar2.b = 82240000L;
        zzzVar2.c = zzag.m(zzag.o(zziVar.g()));
        zzzVar2.d = zzag.m(zzag.o(zzhVar.g()));
        zzzVar2.a();
        new HashMap();
    }
}
