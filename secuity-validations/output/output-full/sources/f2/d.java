package f2;

import android.net.Uri;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f1261a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1262b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1263c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1264d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1265e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1266f;

    public d(Uri uri, int i4, int i5, boolean z4, int i6) {
        uri.getClass();
        this.f1261a = uri;
        this.f1262b = i4;
        this.f1263c = i5;
        this.f1264d = z4;
        this.f1265e = null;
        this.f1266f = i6;
    }

    public d(String str, String str2) {
        this.f1261a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f1262b = 0;
        this.f1263c = 400;
        this.f1264d = false;
        this.f1265e = str2;
        this.f1266f = 0;
    }
}
