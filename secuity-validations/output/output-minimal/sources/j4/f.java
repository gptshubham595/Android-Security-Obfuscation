package j4;

import c4.d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f extends d1 {

    /* renamed from: p, reason: collision with root package name */
    private final int f2998p;

    /* renamed from: q, reason: collision with root package name */
    private final int f2999q;

    /* renamed from: r, reason: collision with root package name */
    private final long f3000r;

    /* renamed from: s, reason: collision with root package name */
    private final String f3001s;

    /* renamed from: t, reason: collision with root package name */
    private a f3002t = C();

    public f(int i5, int i6, long j5, String str) {
        this.f2998p = i5;
        this.f2999q = i6;
        this.f3000r = j5;
        this.f3001s = str;
    }

    private final a C() {
        return new a(this.f2998p, this.f2999q, this.f3000r, this.f3001s);
    }

    public final void D(Runnable runnable, boolean z4, boolean z5) {
        this.f3002t.h(runnable, z4, z5);
    }

    @Override // c4.d0
    public void l(m3.g gVar, Runnable runnable) {
        a.i(this.f3002t, runnable, false, false, 6, null);
    }
}
