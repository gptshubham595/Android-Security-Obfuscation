package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y extends g4.d {

    /* renamed from: a, reason: collision with root package name */
    public long f2264a = -1;

    /* renamed from: b, reason: collision with root package name */
    public m3.d f2265b;

    @Override // g4.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(w wVar) {
        if (this.f2264a >= 0) {
            return false;
        }
        this.f2264a = wVar.Z();
        return true;
    }

    @Override // g4.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public m3.d[] b(w wVar) {
        long j5 = this.f2264a;
        this.f2264a = -1L;
        this.f2265b = null;
        return wVar.Y(j5);
    }
}
