package x0;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    private final long f5978a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5979b;

    /* renamed from: c, reason: collision with root package name */
    private final long f5980c;

    /* renamed from: d, reason: collision with root package name */
    private final long f5981d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f5982e;

    /* renamed from: f, reason: collision with root package name */
    private final float f5983f;

    /* renamed from: g, reason: collision with root package name */
    private final int f5984g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f5985h;

    /* renamed from: i, reason: collision with root package name */
    private final List f5986i;

    /* renamed from: j, reason: collision with root package name */
    private final long f5987j;

    /* renamed from: k, reason: collision with root package name */
    private final long f5988k;

    public /* synthetic */ z(long j5, long j6, long j7, long j8, boolean z4, float f5, int i5, boolean z5, List list, long j9, long j10, v3.h hVar) {
        this(j5, j6, j7, j8, z4, f5, i5, z5, list, j9, j10);
    }

    public final boolean a() {
        return this.f5985h;
    }

    public final boolean b() {
        return this.f5982e;
    }

    public final List c() {
        return this.f5986i;
    }

    public final long d() {
        return this.f5978a;
    }

    public final long e() {
        return this.f5988k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return v.b(this.f5978a, zVar.f5978a) && this.f5979b == zVar.f5979b && o0.f.i(this.f5980c, zVar.f5980c) && o0.f.i(this.f5981d, zVar.f5981d) && this.f5982e == zVar.f5982e && Float.compare(this.f5983f, zVar.f5983f) == 0 && f0.g(this.f5984g, zVar.f5984g) && this.f5985h == zVar.f5985h && v3.n.a(this.f5986i, zVar.f5986i) && o0.f.i(this.f5987j, zVar.f5987j) && o0.f.i(this.f5988k, zVar.f5988k);
    }

    public final long f() {
        return this.f5981d;
    }

    public final long g() {
        return this.f5980c;
    }

    public final float h() {
        return this.f5983f;
    }

    public int hashCode() {
        return (((((((((((((((((((v.c(this.f5978a) * 31) + Long.hashCode(this.f5979b)) * 31) + o0.f.k(this.f5980c)) * 31) + o0.f.k(this.f5981d)) * 31) + Boolean.hashCode(this.f5982e)) * 31) + Float.hashCode(this.f5983f)) * 31) + f0.h(this.f5984g)) * 31) + Boolean.hashCode(this.f5985h)) * 31) + this.f5986i.hashCode()) * 31) + o0.f.k(this.f5987j)) * 31) + o0.f.k(this.f5988k);
    }

    public final long i() {
        return this.f5987j;
    }

    public final int j() {
        return this.f5984g;
    }

    public final long k() {
        return this.f5979b;
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) v.d(this.f5978a)) + ", uptime=" + this.f5979b + ", positionOnScreen=" + ((Object) o0.f.n(this.f5980c)) + ", position=" + ((Object) o0.f.n(this.f5981d)) + ", down=" + this.f5982e + ", pressure=" + this.f5983f + ", type=" + ((Object) f0.i(this.f5984g)) + ", activeHover=" + this.f5985h + ", historical=" + this.f5986i + ", scrollDelta=" + ((Object) o0.f.n(this.f5987j)) + ", originalEventPosition=" + ((Object) o0.f.n(this.f5988k)) + ')';
    }

    private z(long j5, long j6, long j7, long j8, boolean z4, float f5, int i5, boolean z5, List list, long j9, long j10) {
        this.f5978a = j5;
        this.f5979b = j6;
        this.f5980c = j7;
        this.f5981d = j8;
        this.f5982e = z4;
        this.f5983f = f5;
        this.f5984g = i5;
        this.f5985h = z5;
        this.f5986i = list;
        this.f5987j = j9;
        this.f5988k = j10;
    }
}
