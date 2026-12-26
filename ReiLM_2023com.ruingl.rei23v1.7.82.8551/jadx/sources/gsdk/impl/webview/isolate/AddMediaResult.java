package gsdk.impl.webview.isolate;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SandboxUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/ttgame/module/webview/util/AddMediaResult;", "", "contentResolver", "Landroid/content/ContentResolver;", "contentValues", "Landroid/content/ContentValues;", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "(Landroid/content/ContentResolver;Landroid/content/ContentValues;Landroid/net/Uri;)V", "getContentResolver", "()Landroid/content/ContentResolver;", "getContentValues", "()Landroid/content/ContentValues;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* renamed from: gsdk.impl.webview.isolate.ah, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class AddMediaResult {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final ContentResolver contentResolver;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final ContentValues contentValues;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final Uri uri;

    public static /* synthetic */ AddMediaResult a(AddMediaResult addMediaResult, ContentResolver contentResolver, ContentValues contentValues, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            contentResolver = addMediaResult.contentResolver;
        }
        if ((i & 2) != 0) {
            contentValues = addMediaResult.contentValues;
        }
        if ((i & 4) != 0) {
            uri = addMediaResult.uri;
        }
        return addMediaResult.a(contentResolver, contentValues, uri);
    }

    public final AddMediaResult a(ContentResolver contentResolver, ContentValues contentValues, Uri uri) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        return new AddMediaResult(contentResolver, contentValues, uri);
    }

    public final ContentResolver d() {
        return this.contentResolver;
    }

    public final ContentValues e() {
        return this.contentValues;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddMediaResult)) {
            return false;
        }
        AddMediaResult addMediaResult = (AddMediaResult) other;
        return Intrinsics.areEqual(this.contentResolver, addMediaResult.contentResolver) && Intrinsics.areEqual(this.contentValues, addMediaResult.contentValues) && Intrinsics.areEqual(this.uri, addMediaResult.uri);
    }

    public final Uri f() {
        return this.uri;
    }

    public int hashCode() {
        ContentResolver contentResolver = this.contentResolver;
        int hashCode = (contentResolver != null ? contentResolver.hashCode() : 0) * 31;
        ContentValues contentValues = this.contentValues;
        int hashCode2 = (hashCode + (contentValues != null ? contentValues.hashCode() : 0)) * 31;
        Uri uri = this.uri;
        return hashCode2 + (uri != null ? uri.hashCode() : 0);
    }

    public String toString() {
        return "AddMediaResult(contentResolver=" + this.contentResolver + ", contentValues=" + this.contentValues + ", uri=" + this.uri + ")";
    }

    public AddMediaResult(ContentResolver contentResolver, ContentValues contentValues, Uri uri) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        this.contentResolver = contentResolver;
        this.contentValues = contentValues;
        this.uri = uri;
    }

    /* renamed from: a, reason: from getter */
    public final ContentResolver getContentResolver() {
        return this.contentResolver;
    }

    /* renamed from: b, reason: from getter */
    public final ContentValues getContentValues() {
        return this.contentValues;
    }

    /* renamed from: c, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }
}
