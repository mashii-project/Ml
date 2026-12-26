package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* loaded from: classes2.dex */
final class ah extends ag<ParcelFileDescriptor> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ah(an anVar, com.google.android.play.core.tasks.i<ParcelFileDescriptor> iVar) {
        super(anVar, iVar);
    }

    @Override // com.google.android.play.core.assetpacks.ag, com.google.android.play.core.internal.v
    public final void e(Bundle bundle, Bundle bundle2) throws RemoteException {
        super.e(bundle, bundle2);
        this.f2957a.e((ParcelFileDescriptor) bundle.getParcelable("chunk_file_descriptor"));
    }
}
