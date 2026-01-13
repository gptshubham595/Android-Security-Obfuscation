package z0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d0 {

    /* renamed from: d, reason: collision with root package name */
    public int f3853d;

    /* renamed from: e, reason: collision with root package name */
    public int f3854e;

    /* renamed from: f, reason: collision with root package name */
    public long f3855f;

    /* renamed from: g, reason: collision with root package name */
    public long f3856g = f0.f3863a;

    /* renamed from: h, reason: collision with root package name */
    public long f3857h = 0;

    public d0() {
        long j4 = 0;
        this.f3855f = (j4 & 4294967295L) | (j4 << 32);
    }

    public int K() {
        return (int) (this.f3855f & 4294967295L);
    }

    public int L() {
        return (int) (this.f3855f >> 32);
    }

    public final void M() {
        this.f3853d = o.d.j((int) (this.f3855f >> 32), w1.a.h(this.f3856g), w1.a.f(this.f3856g));
        this.f3854e = o.d.j((int) (this.f3855f & 4294967295L), w1.a.g(this.f3856g), w1.a.e(this.f3856g));
        int i4 = this.f3853d;
        long j4 = this.f3855f;
        this.f3857h = (((i4 - ((int) (j4 >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j4 & 4294967295L))) / 2));
    }

    public abstract void O(long j4, float f4, o3.c cVar);

    public final void P(long j4) {
        if (o.d.m(this.f3855f, j4)) {
            return;
        }
        this.f3855f = j4;
        M();
    }

    public final void Q(long j4) {
        if (w1.a.b(this.f3856g, j4)) {
            return;
        }
        this.f3856g = j4;
        M();
    }
}
