package n1;

import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class z implements d.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f3727a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3728b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3729c;

    /* renamed from: d, reason: collision with root package name */
    private final x1.q f3730d;

    /* renamed from: e, reason: collision with root package name */
    private final c0 f3731e;

    /* renamed from: f, reason: collision with root package name */
    private final x1.g f3732f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3733g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3734h;

    /* renamed from: i, reason: collision with root package name */
    private final x1.r f3735i;

    public /* synthetic */ z(int i5, int i6, long j5, x1.q qVar, c0 c0Var, x1.g gVar, int i7, int i8, x1.r rVar, v3.h hVar) {
        this(i5, i6, j5, qVar, c0Var, gVar, i7, i8, rVar);
    }

    public static /* synthetic */ z b(z zVar, int i5, int i6, long j5, x1.q qVar, c0 c0Var, x1.g gVar, int i7, int i8, x1.r rVar, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i5 = zVar.f3727a;
        }
        if ((i9 & 2) != 0) {
            i6 = zVar.f3728b;
        }
        if ((i9 & 4) != 0) {
            j5 = zVar.f3729c;
        }
        if ((i9 & 8) != 0) {
            qVar = zVar.f3730d;
        }
        if ((i9 & 16) != 0) {
            c0Var = zVar.f3731e;
        }
        if ((i9 & 32) != 0) {
            gVar = zVar.f3732f;
        }
        if ((i9 & 64) != 0) {
            i7 = zVar.f3733g;
        }
        if ((i9 & 128) != 0) {
            i8 = zVar.f3734h;
        }
        if ((i9 & 256) != 0) {
            rVar = zVar.f3735i;
        }
        int i10 = i8;
        x1.r rVar2 = rVar;
        long j6 = j5;
        return zVar.a(i5, i6, j6, qVar, c0Var, gVar, i7, i10, rVar2);
    }

    public final z a(int i5, int i6, long j5, x1.q qVar, c0 c0Var, x1.g gVar, int i7, int i8, x1.r rVar) {
        return new z(i5, i6, j5, qVar, c0Var, gVar, i7, i8, rVar, null);
    }

    public final int c() {
        return this.f3734h;
    }

    public final int d() {
        return this.f3733g;
    }

    public final long e() {
        return this.f3729c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return x1.i.k(this.f3727a, zVar.f3727a) && x1.k.j(this.f3728b, zVar.f3728b) && y1.u.e(this.f3729c, zVar.f3729c) && v3.n.a(this.f3730d, zVar.f3730d) && v3.n.a(this.f3731e, zVar.f3731e) && v3.n.a(this.f3732f, zVar.f3732f) && x1.e.f(this.f3733g, zVar.f3733g) && x1.d.g(this.f3734h, zVar.f3734h) && v3.n.a(this.f3735i, zVar.f3735i);
    }

    public final x1.g f() {
        return this.f3732f;
    }

    public final c0 g() {
        return this.f3731e;
    }

    public final int h() {
        return this.f3727a;
    }

    public int hashCode() {
        int iL = ((((x1.i.l(this.f3727a) * 31) + x1.k.k(this.f3728b)) * 31) + y1.u.i(this.f3729c)) * 31;
        x1.q qVar = this.f3730d;
        int iHashCode = (iL + (qVar != null ? qVar.hashCode() : 0)) * 31;
        c0 c0Var = this.f3731e;
        int iHashCode2 = (iHashCode + (c0Var != null ? c0Var.hashCode() : 0)) * 31;
        x1.g gVar = this.f3732f;
        int iHashCode3 = (((((iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31) + x1.e.j(this.f3733g)) * 31) + x1.d.h(this.f3734h)) * 31;
        x1.r rVar = this.f3735i;
        return iHashCode3 + (rVar != null ? rVar.hashCode() : 0);
    }

    public final int i() {
        return this.f3728b;
    }

    public final x1.q j() {
        return this.f3730d;
    }

    public final x1.r k() {
        return this.f3735i;
    }

    public final z l(z zVar) {
        return zVar == null ? this : a0.a(this, zVar.f3727a, zVar.f3728b, zVar.f3729c, zVar.f3730d, zVar.f3731e, zVar.f3732f, zVar.f3733g, zVar.f3734h, zVar.f3735i);
    }

    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) x1.i.m(this.f3727a)) + ", textDirection=" + ((Object) x1.k.l(this.f3728b)) + ", lineHeight=" + ((Object) y1.u.j(this.f3729c)) + ", textIndent=" + this.f3730d + ", platformStyle=" + this.f3731e + ", lineHeightStyle=" + this.f3732f + ", lineBreak=" + ((Object) x1.e.k(this.f3733g)) + ", hyphens=" + ((Object) x1.d.i(this.f3734h)) + ", textMotion=" + this.f3735i + ')';
    }

    private z(int i5, int i6, long j5, x1.q qVar, c0 c0Var, x1.g gVar, int i7, int i8, x1.r rVar) {
        this.f3727a = i5;
        this.f3728b = i6;
        this.f3729c = j5;
        this.f3730d = qVar;
        this.f3731e = c0Var;
        this.f3732f = gVar;
        this.f3733g = i7;
        this.f3734h = i8;
        this.f3735i = rVar;
        if (y1.u.e(j5, y1.u.f6149b.a())) {
            return;
        }
        if (y1.u.h(j5) >= 0.0f) {
            return;
        }
        s1.a.c("lineHeight can't be negative (" + y1.u.h(j5) + ')');
    }
}
