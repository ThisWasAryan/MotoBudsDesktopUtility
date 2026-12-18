package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzw extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
    @Override // com.google.android.gms.common.internal.IAccountAccessor
    public final Account i() {
        Parcel parcelC = c(d(), 2);
        Account account = (Account) com.google.android.gms.internal.common.zzc.a(parcelC, Account.CREATOR);
        parcelC.recycle();
        return account;
    }
}
