package androidx.lifecycle;

import android.os.Handler;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c0 implements u {

    /* renamed from: l, reason: collision with root package name */
    public static final c0 f175l = new c0();

    /* renamed from: d, reason: collision with root package name */
    public int f176d;

    /* renamed from: e, reason: collision with root package name */
    public int f177e;

    /* renamed from: h, reason: collision with root package name */
    public Handler f180h;

    /* renamed from: f, reason: collision with root package name */
    public boolean f178f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f179g = true;

    /* renamed from: i, reason: collision with root package name */
    public final w f181i = new w(this);

    /* renamed from: j, reason: collision with root package name */
    public final z f182j = new z(0, this);

    /* renamed from: k, reason: collision with root package name */
    public final a1.d f183k = new a1.d(1, this);

    @Override // androidx.lifecycle.u
    public final w a() {
        return this.f181i;
    }

    public final void b() {
        int i4 = this.f177e + 1;
        this.f177e = i4;
        if (i4 == 1) {
            if (this.f178f) {
                this.f181i.d(o.ON_RESUME);
                this.f178f = false;
            } else {
                Handler handler = this.f180h;
                p3.g.b(handler);
                handler.removeCallbacks(this.f182j);
            }
        }
    }
}
