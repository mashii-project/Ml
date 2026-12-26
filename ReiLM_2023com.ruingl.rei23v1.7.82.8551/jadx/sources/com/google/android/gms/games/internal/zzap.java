package com.google.android.gms.games.internal;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity;
import com.moba.unityplugin.MobaGameActivityTags;
import io.agora.rtc.internal.RtcEngineEvent;

/* compiled from: com.google.android.gms:play-services-games-v2@@17.0.0 */
/* loaded from: classes2.dex */
public final class zzap extends com.google.android.gms.internal.games_v2.zza implements IInterface {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzap(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.IGamesService");
    }

    public final void zzA(zzam zzamVar, String str, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(6504, zza);
    }

    public final void zzB(zzam zzamVar, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(6503, zza);
    }

    public final void zzC(zzam zzamVar, Bundle bundle, int i, int i2) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, bundle);
        zza.writeInt(i);
        zza.writeInt(i2);
        zzc(5021, zza);
    }

    public final void zzD(zzam zzamVar, String str, int i, int i2, int i3, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeInt(i);
        zza.writeInt(i2);
        zza.writeInt(i3);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(5020, zza);
    }

    public final void zzE(zzam zzamVar, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(17001, zza);
    }

    public final void zzF(zzam zzamVar, String str, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(RtcEngineEvent.EvtType.EVT_LEAVE_CHANNEL, zza);
    }

    public final void zzG(zzam zzamVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeInt(i);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z2);
        zzc(9020, zza);
    }

    public final void zzH(zzam zzamVar, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(12002, zza);
    }

    public final void zzI(zzam zzamVar, String str, int i, int i2, int i3, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeInt(i);
        zza.writeInt(i2);
        zza.writeInt(i3);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(5019, zza);
    }

    public final void zzJ(zzam zzamVar, String str, boolean z, int i) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zza.writeInt(i);
        zzc(15001, zza);
    }

    public final void zzK(zzao zzaoVar, long j) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzaoVar);
        zza.writeLong(j);
        zzc(15501, zza);
    }

    public final void zzL(zzam zzamVar, String str, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(27003, zza);
    }

    public final void zzM(zzam zzamVar, String str, String str2, SnapshotMetadataChangeEntity snapshotMetadataChangeEntity, Contents contents) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeString(str2);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, snapshotMetadataChangeEntity);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, contents);
        zzc(12033, zza);
    }

    public final void zzN(zzam zzamVar, String str, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, bundle);
        zzc(5023, zza);
    }

    public final void zzO(zzam zzamVar, String str, int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeInt(i);
        zza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, bundle);
        zzc(7003, zza);
    }

    public final void zzP(IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        zza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, bundle);
        zzc(5005, zza);
    }

    public final void zzQ(zzam zzamVar) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zzc(5002, zza);
    }

    public final void zzR(zzam zzamVar, String str, long j, String str2) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeLong(j);
        zza.writeString(str2);
        zzc(7002, zza);
    }

    public final void zzS(zzam zzamVar, String str, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, bundle);
        zzc(5024, zza);
    }

    public final int zzd() throws RemoteException {
        Parcel zzb = zzb(12036, zza());
        int readInt = zzb.readInt();
        zzb.recycle();
        return readInt;
    }

    public final int zze() throws RemoteException {
        Parcel zzb = zzb(12035, zza());
        int readInt = zzb.readInt();
        zzb.recycle();
        return readInt;
    }

    public final PendingIntent zzf() throws RemoteException {
        Parcel zzb = zzb(25015, zza());
        PendingIntent pendingIntent = (PendingIntent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, PendingIntent.CREATOR);
        zzb.recycle();
        return pendingIntent;
    }

    public final Intent zzg() throws RemoteException {
        Parcel zzb = zzb(9005, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final Intent zzh() throws RemoteException {
        Parcel zzb = zzb(9003, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final Intent zzi(PlayerEntity playerEntity) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, playerEntity);
        Parcel zzb = zzb(15503, zza);
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final Intent zzj(String str, String str2, String str3) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zza.writeString(str3);
        Parcel zzb = zzb(25016, zza);
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final Intent zzk(String str, int i, int i2) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeInt(i);
        zza.writeInt(i2);
        Parcel zzb = zzb(18001, zza);
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final Intent zzl() throws RemoteException {
        Parcel zzb = zzb(9010, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final Intent zzm(String str, boolean z, boolean z2, int i) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z2);
        zza.writeInt(i);
        Parcel zzb = zzb(12001, zza);
        Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(zzb, Intent.CREATOR);
        zzb.recycle();
        return intent;
    }

    public final DataHolder zzn() throws RemoteException {
        Parcel zzb = zzb(5013, zza());
        DataHolder dataHolder = (DataHolder) com.google.android.gms.internal.games_v2.zzc.zza(zzb, DataHolder.CREATOR);
        zzb.recycle();
        return dataHolder;
    }

    public final String zzo() throws RemoteException {
        Parcel zzb = zzb(5012, zza());
        String readString = zzb.readString();
        zzb.recycle();
        return readString;
    }

    public final void zzp() throws RemoteException {
        zzc(5006, zza());
    }

    public final void zzq(long j) throws RemoteException {
        Parcel zza = zza();
        zza.writeLong(j);
        zzc(5001, zza);
    }

    public final void zzr(zzam zzamVar, String str, SnapshotMetadataChangeEntity snapshotMetadataChangeEntity, Contents contents) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, snapshotMetadataChangeEntity);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, contents);
        zzc(12007, zza);
    }

    public final void zzs(zzam zzamVar, String str) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zzc(12020, zza);
    }

    public final void zzt(Contents contents) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, contents);
        zzc(12019, zza);
    }

    public final void zzu(zzam zzamVar, String str, String str2, int i, int i2) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(null);
        zza.writeString(str2);
        zza.writeInt(i);
        zza.writeInt(i2);
        zzc(MobaGameActivityTags.REQUEST_CATAPPULTPAY_BUY, zza);
    }

    public final void zzv(zzam zzamVar, String str, int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        zza.writeString(str);
        zza.writeInt(i);
        zza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games_v2.zzc.zzd(zza, bundle);
        zzc(5025, zza);
    }

    public final void zzw(String str, int i) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeInt(i);
        zzc(12017, zza);
    }

    public final void zzx(zzam zzamVar, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(6001, zza);
    }

    public final void zzy(zzam zzamVar, boolean z) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zzc(12016, zza);
    }

    public final void zzz(zzam zzamVar, boolean z, String[] strArr) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzf(zza, zzamVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(zza, z);
        zza.writeStringArray(strArr);
        zzc(12031, zza);
    }
}
