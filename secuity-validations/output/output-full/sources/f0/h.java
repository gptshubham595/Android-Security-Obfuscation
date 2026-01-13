package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public m f1176a;

    /* renamed from: b, reason: collision with root package name */
    public long f1177b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1178c;

    /* renamed from: d, reason: collision with root package name */
    public int f1179d;

    public h(long j4, m mVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.f1176a = mVar;
        this.f1177b = j4;
        b.w wVar = p.f1207a;
        if (j4 != 0) {
            m mVarD = d();
            long j5 = mVarD.f1200f;
            long[] jArr = mVarD.f1201g;
            if (jArr != null) {
                j4 = jArr[0];
            } else {
                long j6 = mVarD.f1199e;
                if (j6 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j6);
                } else {
                    long j7 = mVarD.f1198d;
                    if (j7 != 0) {
                        j5 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j7);
                    }
                }
                j4 = iNumberOfTrailingZeros + j5;
            }
            synchronized (p.f1209c) {
                iA = p.f1212f.a(j4);
            }
        } else {
            iA = -1;
        }
        this.f1179d = iA;
    }

    public static void q(h hVar) {
        p.f1208b.v(hVar);
    }

    public final void a() {
        synchronized (p.f1209c) {
            b();
            p();
        }
    }

    public void b() {
        p.f1210d = p.f1210d.b(g());
    }

    public abstract void c();

    public m d() {
        return this.f1176a;
    }

    public abstract o3.c e();

    public abstract boolean f();

    public long g() {
        return this.f1177b;
    }

    public int h() {
        return 0;
    }

    public abstract o3.c i();

    public final h j() {
        b1.m mVar = p.f1208b;
        h hVar = (h) mVar.o();
        mVar.v(this);
        return hVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(c0 c0Var);

    public final void o() {
        int i4 = this.f1179d;
        if (i4 >= 0) {
            p.u(i4);
            this.f1179d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(m mVar) {
        this.f1176a = mVar;
    }

    public void s(long j4) {
        this.f1177b = j4;
    }

    public void t(int i4) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract h u(o3.c cVar);
}
